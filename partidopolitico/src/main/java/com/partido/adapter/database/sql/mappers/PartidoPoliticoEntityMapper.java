package com.partido.adapter.database.sql.mappers;

import com.partido.adapter.database.sql.entity.PartidoPoliticoEntity;
import com.partido.core.domain.PartidoPolitico;

public class PartidoPoliticoEntityMapper {

    // Convertir de dominio a entidad JPA
    public static PartidoPoliticoEntity toEntity(PartidoPolitico domain) {
        if (domain == null) return null;

        PartidoPoliticoEntity entity = new PartidoPoliticoEntity();

        entity.setId(domain.getId());
        entity.setNombre(domain.getNombre());
        entity.setEslogan(domain.getEslogan());
        entity.setPresidente(domain.getPresidente());
        entity.setSecretario(domain.getSecretario());
        entity.setTesorero(domain.getTesorero());
        entity.setPais(domain.getPais());
        entity.setNumPresidentes(domain.getNumPresidentes());
        entity.setNumGobernadores(domain.getNumGobernadores());
        entity.setNumAlcaldes(domain.getNumAlcaldes());
        entity.setNumConcejales(domain.getNumConcejales());
        entity.setNumCongresistas(domain.getNumCongresistas());

        return entity;
    }

    // Convertir de entidad JPA a dominio
    public static PartidoPolitico toDomain(PartidoPoliticoEntity entity) {
        if (entity == null) return null;

        return new PartidoPolitico(
            entity.getId(),
            entity.getNombre(),
            entity.getPresidente(),
            entity.getSecretario(),
            entity.getTesorero(),
            entity.getPais(),
            entity.getEslogan(),
            entity.getNumPresidentes(),
            entity.getNumGobernadores(),
            entity.getNumAlcaldes(),
            entity.getNumConcejales(),
            entity.getNumCongresistas()
        );
    }
}