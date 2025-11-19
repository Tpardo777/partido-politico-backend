package com.partido.entrypoint.rest.v1;

import com.partido.core.domain.Usuario;
import com.partido.core.port.in.UsuarioUseCase;
import com.partido.entrypoint.rest.v1.dto.UsuarioDto;
import com.partido.entrypoint.rest.v1.mappers.UsuarioRestMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/usuarios") // <-- ¡Nueva ruta!
public class UsuarioRestController {

    private final UsuarioUseCase service;

    public UsuarioRestController(UsuarioUseCase service) {
        this.service = service;
    }

    @GetMapping
    public List<UsuarioDto> listar() {
        return service.listarTodos()
                .stream()
                .map(UsuarioRestMapper::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDto> buscar(@PathVariable Long id) {
        Usuario usuario = service.buscarPorId(id);
        return ResponseEntity.ok(UsuarioRestMapper.toDto(usuario));
    }

    @PostMapping
    public ResponseEntity<UsuarioDto> crear(@RequestBody UsuarioDto dto) {
        Usuario usuario = service.crear(UsuarioRestMapper.toDomain(dto));
        return new ResponseEntity<>(UsuarioRestMapper.toDto(usuario), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDto> actualizar(@PathVariable Long id, @RequestBody UsuarioDto dto) {
        Usuario usuario = service.actualizar(id, UsuarioRestMapper.toDomain(dto));
        return ResponseEntity.ok(UsuarioRestMapper.toDto(usuario));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}