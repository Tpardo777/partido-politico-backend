package com.partido.core.services;

import com.partido.core.domain.Usuario;
import com.partido.core.port.in.UsuarioUseCase;
import com.partido.core.port.out.UsuarioRepositoryPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.springframework.transaction.annotation.Transactional;
@Service 
@Transactional
public class UsuarioService implements UsuarioUseCase { 

    private final UsuarioRepositoryPort repository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public UsuarioService(UsuarioRepositoryPort repository, 
                          PasswordEncoder passwordEncoder,
                          EmailService emailService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.emailService = emailService;
    }

    // --- Métodos CRUD ---
    @Override
    public Usuario crear(Usuario usuario) {
        String passwordEncriptado = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(passwordEncriptado);
        return repository.save(usuario);
    }

    @Override
    public Usuario actualizar(Long id, Usuario usuario) {
        Usuario existente = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
        existente.setNombre(usuario.getNombre());
        existente.setEmail(usuario.getEmail());
        if (usuario.getPassword() != null && !usuario.getPassword().isEmpty()) {
            existente.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }
        return repository.save(existente);
    }

    @Override
    public List<Usuario> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Usuario buscarPorId(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    // --- MÉTODOS DE AUTH ---
    @Override
    public void generarResetToken(String email) {
        Usuario usuario = repository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        String token = UUID.randomUUID().toString();
        usuario.setResetToken(token);
        usuario.setResetTokenExpiry(LocalDateTime.now().plusMinutes(15));
        repository.save(usuario);

        emailService.enviarEmailDeReseteo(usuario.getEmail(), token);
    }

    @Override
    public void resetearPassword(String token, String nuevaPassword) {
        Usuario usuario = repository.findByResetToken(token)
            .orElseThrow(() -> new RuntimeException("Token inválido o no encontrado"));

        if (usuario.getResetTokenExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("El token ha expirado");
        }

        usuario.setPassword(passwordEncoder.encode(nuevaPassword));
        usuario.setResetToken(null);
        usuario.setResetTokenExpiry(null);
        repository.save(usuario);
    }
    
    // --- MÉTODO CAMBIO DE CONTRASEÑA (Recordar Contraseña) ---
    @Override 
    public void changePassword(String email, String oldPassword, String newPassword) {
        // 1. Buscar al usuario logueado
        Usuario usuario = repository.findByEmail(email) 
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado.")); 

        // 2. Verificar la contraseña antigua
        if (!passwordEncoder.matches(oldPassword, usuario.getPassword())) {
            throw new RuntimeException("La contraseña antigua es incorrecta.");
        }

        // 3. Hashear y guardar la nueva contraseña
        String hashedNewPassword = passwordEncoder.encode(newPassword);
        usuario.setPassword(hashedNewPassword);
        
        repository.save(usuario); 
    }
}