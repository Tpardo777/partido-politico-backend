package com.partido.core.services;

import com.partido.core.domain.PartidoPolitico;
import com.partido.core.port.PartidoPoliticoRepositoryPort;

public class CrearPartidoService {

    private final PartidoPoliticoRepositoryPort repository;

    public CrearPartidoService(PartidoPoliticoRepositoryPort repository) {
        this.repository = repository;
    }

    public PartidoPolitico crear(PartidoPolitico partido) {
        return repository.save(partido);
    }
}
