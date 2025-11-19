package com.partido.adapter.database.sql.mappers;

import com.partido.adapter.database.sql.entity.PartidoPoliticoEntity;
import com.partido.core.domain.PartidoPolitico;

public class PartidoMapper {

    public static PartidoPoliticoEntity toEntity(PartidoPolitico domain) {
        PartidoPoliticoEntity e = new PartidoPoliticoEntity();
        e.setId(domain.getId());
        e.setNombre(domain.getNombre());
        e.setPresidente(domain.getPresidente());
        e.setSecretario(domain.getSecretario());
        e.setTesorero(domain.getTesorero());
        e.setPais(domain.getPais());
        e.setEslogan(domain.getEslogan());
        e.setNumPresidentes(domain.getNumPresidentes());
        e.setNumGobernadores(domain.getNumGobernadores());
        e.setNumAlcaldes(domain.getNumAlcaldes());
        e.setNumConcejales(domain.getNumConcejales());
        e.setNumCongresistas(domain.getNumCongresistas());
        return e;
    }

    public static PartidoPolitico toDomain(PartidoPoliticoEntity e) {
        return new PartidoPolitico(
                e.getId(),
                e.getNombre(),
                e.getPresidente(),
                e.getSecretario(),
                e.getTesorero(),
                e.getPais(),
                e.getEslogan(),
                e.getNumPresidentes(),
                e.getNumGobernadores(),
                e.getNumAlcaldes(),
                e.getNumConcejales(),
                e.getNumCongresistas()
        );
    }
}