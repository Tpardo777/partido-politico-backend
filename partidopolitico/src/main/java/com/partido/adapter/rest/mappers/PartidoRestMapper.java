package com.partido.adapter.rest.mappers;


import com.partido.adapter.rest.dto.request.CreatePartidoRequest;
import com.partido.adapter.rest.dto.request.UpdatePartidoRequest;
import com.partido.adapter.rest.dto.response.PartidoResponse;
import com.partido.core.domain.PartidoPolitico;
import org.springframework.stereotype.Component;

@Component
public class PartidoRestMapper {

    /**
     * Convierte CreatePartidoRequest a PartidoPolitico (Domain)
     */
    public PartidoPolitico toDomain(CreatePartidoRequest request) {
        if (request == null) {
            return null;
        }

        return PartidoPolitico.builder()
                .nombre(request.getNombre())
                .eslogan(request.getEslogan())
                .presidente(request.getPresidente())
                .secretario(request.getSecretario())
                .tesorero(request.getTesorero())
                .pais(request.getPais())
                .numPresidentes(request.getNumPresidentes())
                .numGobernadores(request.getNumGobernadores())
                .numAlcaldes(request.getNumAlcaldes())
                .numConcejales(request.getNumConcejales())
                .numCongresistas(request.getNumCongresistas())
                .build();
    }

    /**
     * Convierte UpdatePartidoRequest a PartidoPolitico (Domain) con ID
     */
    public PartidoPolitico toDomain(UpdatePartidoRequest request, Long id) {
        if (request == null) {
            return null;
        }

        return PartidoPolitico.builder()
                .id(id)
                .nombre(request.getNombre())
                .eslogan(request.getEslogan())
                .presidente(request.getPresidente())
                .secretario(request.getSecretario())
                .tesorero(request.getTesorero())
                .pais(request.getPais())
                .numPresidentes(request.getNumPresidentes())
                .numGobernadores(request.getNumGobernadores())
                .numAlcaldes(request.getNumAlcaldes())
                .numConcejales(request.getNumConcejales())
                .numCongresistas(request.getNumCongresistas())
                .build();
    }

    /**
     * Convierte PartidoPolitico (Domain) a PartidoResponse
     */
    public PartidoResponse toResponse(PartidoPolitico domain) {
        if (domain == null) {
            return null;
        }

        return PartidoResponse.builder()
                .id(domain.getId())
                .nombre(domain.getNombre())
                .eslogan(domain.getEslogan())
                .presidente(domain.getPresidente())
                .secretario(domain.getSecretario())
                .tesorero(domain.getTesorero())
                .pais(domain.getPais())
                .numPresidentes(domain.getNumPresidentes())
                .numGobernadores(domain.getNumGobernadores())
                .numAlcaldes(domain.getNumAlcaldes())
                .numConcejales(domain.getNumConcejales())
                .numCongresistas(domain.getNumCongresistas())
                .build();
    }
}