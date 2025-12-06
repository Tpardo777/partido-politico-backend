package com.partido.core.services;

import com.partido.core.domain.PartidoPolitico;
import com.partido.core.port.PartidoPoliticoRepositoryPort;
import com.partido.core.port.in.PartidoPoliticoUseCase; // <-- IMPORTA LA INTERFAZ
import org.springframework.stereotype.Service;

import java.util.List;

@Service

// ¡AQUÍ ESTÁ EL ARREGLO PRINCIPAL!
public class PartidoPoliticoService implements PartidoPoliticoUseCase {

    private final PartidoPoliticoRepositoryPort repository;

    public PartidoPoliticoService(PartidoPoliticoRepositoryPort repository) {
        this.repository = repository;
    }

    @Override // <-- Añade @Override
    public PartidoPolitico crear(PartidoPolitico p) {
        return repository.save(p);
    }

    @Override // <-- Añade @Override
    public PartidoPolitico actualizar(Long id, PartidoPolitico p) {
        // Verificar que existe
        repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el partido con id: " + id));

        // (Tu lógica de actualización está bien)
        PartidoPolitico actualizado = new PartidoPolitico(
                id, p.getNombre(), p.getPresidente(), p.getSecretario(),
                p.getTesorero(), p.getPais(), p.getEslogan(),
                p.getNumPresidentes(), p.getNumGobernadores(),
                p.getNumAlcaldes(), p.getNumConcejales(), p.getNumCongresistas()
        );
        return repository.save(actualizado);
    }

    @Override // <-- Añade @Override
    public List<PartidoPolitico> listarTodos() { // <-- NOMBRE CORREGIDO
        return repository.findAll();
    }

    @Override // <-- Añade @Override
    public PartidoPolitico buscarPorId(Long id) { // <-- NOMBRE CORREGIDO
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el partido con id: " + id));
    }

    @Override // <-- Añade @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}