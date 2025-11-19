package com.partido.entrypoint.rest.v1;

import com.partido.entrypoint.rest.v1.dto.PartidoPoliticoDto;
import com.partido.entrypoint.rest.v1.mappers.PartidoPoliticoRestMapper;
import com.partido.core.port.in.PartidoPoliticoUseCase;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/partidos")
public class PartidoPoliticoRestController {

    private final PartidoPoliticoUseCase service;

    public PartidoPoliticoRestController(PartidoPoliticoUseCase service) {
        this.service = service;
    }

    @GetMapping
    public List<PartidoPoliticoDto> listar() {
        return service.listarTodos()
                .stream()
                .map(PartidoPoliticoRestMapper::toDto)
                .toList();
    }

    @PostMapping
    public PartidoPoliticoDto crear(@RequestBody PartidoPoliticoDto dto) {
        return PartidoPoliticoRestMapper.toDto(
                service.crear(PartidoPoliticoRestMapper.toDomain(dto))
        );
    }

    @GetMapping("/{id}")
    public PartidoPoliticoDto buscar(@PathVariable Long id) {
        return PartidoPoliticoRestMapper.toDto(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public PartidoPoliticoDto actualizar(@PathVariable Long id, @RequestBody PartidoPoliticoDto dto) {
        return PartidoPoliticoRestMapper.toDto(
                service.actualizar(id, PartidoPoliticoRestMapper.toDomain(dto))
        );
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}

