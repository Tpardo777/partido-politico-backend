package com.partido.entrypoint.rest.v1;

import com.partido.Config.JwtService; 
import com.partido.core.port.in.UsuarioUseCase;
import com.partido.entrypoint.rest.v1.dto.AuthResponse;
import com.partido.entrypoint.rest.v1.dto.ForgotPasswordRequest;
import com.partido.entrypoint.rest.v1.dto.LoginRequest;
import com.partido.entrypoint.rest.v1.dto.ResetPasswordRequest;
import com.partido.entrypoint.rest.v1.dto.ChangePasswordRequest; // <-- DTO necesario
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.Principal; // Importa esto

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;
    private final UsuarioUseCase usuarioUseCase; // <-- Variable inyectada

    public AuthController(AuthenticationManager authenticationManager, 
                          UserDetailsService userDetailsService, 
                          JwtService jwtService,
                          UsuarioUseCase usuarioUseCase) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
        this.usuarioUseCase = usuarioUseCase;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        UserDetails user = userDetailsService.loadUserByUsername(request.getEmail());
        String token = jwtService.generateToken(user);
        return new AuthResponse(token);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        try {
            usuarioUseCase.generarResetToken(request.getEmail());
            return ResponseEntity.ok("Si existe una cuenta con ese email, se ha enviado un correo de reseteo.");
        } catch (Exception e) {
            System.err.println("--- ¡ERROR AL ENVIAR CORREO! ---");
            e.printStackTrace(); 
            System.err.println("-----------------------------------");
            return ResponseEntity.status(500).body("Error interno al enviar el correo: " + e.getMessage());
        }
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        try {
            usuarioUseCase.resetearPassword(request.getToken(), request.getNuevaPassword());
            return ResponseEntity.ok("Contraseña actualizada exitosamente.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // --- MÉTODO CAMBIO DE CONTRASEÑA (Recordar Contraseña) ---
    // Nota: La ruta completa será /auth/change-password
    @PostMapping("/change-password")
    public ResponseEntity<String> changePassword(
        @RequestBody @Valid ChangePasswordRequest request, 
        Principal principal
    ) {
        // 'Principal' obtiene el email del usuario logueado desde el JWT
        String emailUsuarioLogueado = principal.getName(); 
        
        // CORREGIDO: Usar 'usuarioUseCase' en lugar de 'usuarioService'
        try {
            usuarioUseCase.changePassword(
                emailUsuarioLogueado, 
                request.antiguaPassword(), 
                request.nuevaPassword()
            );
            return ResponseEntity.ok("Contraseña cambiada exitosamente.");
        } catch (RuntimeException e) {
            // Manejar errores como "Contraseña antigua incorrecta"
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}