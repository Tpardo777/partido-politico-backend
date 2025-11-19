package com.partido.adapter.database.sql.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.partido.adapter.database.sql.entity.PartidoPoliticoEntity;
import com.partido.adapter.database.sql.mappers.PartidoPoliticoEntityMapper;
import com.partido.core.domain.PartidoPolitico;
import com.partido.core.port.PartidoPoliticoRepositoryPort;

@Component
public class PartidoPoliticoRepositoryAdapter implements PartidoPoliticoRepositoryPort {

    private final PartidoPoliticoJpaRepository jpa;

    public PartidoPoliticoRepositoryAdapter(PartidoPoliticoJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public PartidoPolitico save(PartidoPolitico partido) {
        PartidoPoliticoEntity saved = jpa.save(PartidoPoliticoEntityMapper.toEntity(partido));
        return PartidoPoliticoEntityMapper.toDomain(saved);
    }

    @Override
    public Optional<PartidoPolitico> findById(Long id) {
        return jpa.findById(id).map(PartidoPoliticoEntityMapper::toDomain);
    }

    @Override
    public List<PartidoPolitico> findAll() {
        return jpa.findAll().stream()
                .map(PartidoPoliticoEntityMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }
}