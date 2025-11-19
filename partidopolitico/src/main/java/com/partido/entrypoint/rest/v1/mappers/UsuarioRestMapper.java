package com.partido.entrypoint.rest.v1.mappers;
import com.partido.core.domain.Usuario;
import com.partido.entrypoint.rest.v1.dto.UsuarioDto;

public class UsuarioRestMapper {

    public static Usuario toDomain(UsuarioDto dto) {
        if (dto == null) return null;
        Usuario domain = new Usuario();
        domain.setId(dto.getId());
        domain.setNombre(dto.getNombre());
        domain.setEmail(dto.getEmail());
        domain.setPassword(dto.getPassword());
        return domain;
    }

    public static UsuarioDto toDto(Usuario domain) {
        if (domain == null) return null;
        UsuarioDto dto = new UsuarioDto();
        dto.setId(domain.getId());
        dto.setNombre(domain.getNombre());
        dto.setEmail(domain.getEmail());
        // ¡NUNCA devolvemos el password en la respuesta!
        dto.setPassword(null); 
        return dto;
    }
}