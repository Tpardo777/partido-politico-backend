package com.partido.entrypoint.web.mappers;

import com.partido.core.domain.PartidoPolitico;
import com.partido.entrypoint.web.dto.PartidoPoliticoWebDto;

public class PartidoPoliticoWebMapper {

    public static PartidoPoliticoWebDto toDto(PartidoPolitico domain) {
        PartidoPoliticoWebDto dto = new PartidoPoliticoWebDto();

        dto.setId(domain.getId());
        dto.setNombre(domain.getNombre());
        dto.setEslogan(domain.getEslogan());
        dto.setPresidente(domain.getPresidente());
        dto.setSecretario(domain.getSecretario());
        dto.setTesorero(domain.getTesorero());
        dto.setPais(domain.getPais());
        dto.setNumPresidentes(domain.getNumPresidentes());
        dto.setNumGobernadores(domain.getNumGobernadores());
        dto.setNumAlcaldes(domain.getNumAlcaldes());
        dto.setNumConcejales(domain.getNumConcejales());
        dto.setNumCongresistas(domain.getNumCongresistas());

        return dto;
    }

    public static PartidoPolitico toDomain(PartidoPoliticoWebDto dto) {
        PartidoPolitico domain = new PartidoPolitico();

        domain.setId(dto.getId());
        domain.setNombre(dto.getNombre());
        domain.setEslogan(dto.getEslogan());
        domain.setPresidente(dto.getPresidente());
        domain.setSecretario(dto.getSecretario());
        domain.setTesorero(dto.getTesorero());
        domain.setPais(dto.getPais());
        domain.setNumPresidentes(dto.getNumPresidentes());
        domain.setNumGobernadores(dto.getNumGobernadores());
        domain.setNumAlcaldes(dto.getNumAlcaldes());
        domain.setNumConcejales(dto.getNumConcejales());
        domain.setNumCongresistas(dto.getNumCongresistas());

        return domain;
    }
}

