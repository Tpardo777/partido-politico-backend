package com.partido.adapter.database.sql.mappers;


import com.partido.core.domain.Usuario;
import com.partido.adapter.database.sql.entity.UsuarioEntity;
import org.springframework.stereotype.Component;

@Component // Lo marcamos como Componente para poder inyectarlo si se necesita
public class UsuarioJpaMapper {

    public UsuarioEntity toEntity(Usuario domain) {
        if (domain == null) return null;
        UsuarioEntity entity = new UsuarioEntity();
        entity.setId(domain.getId());
        entity.setNombre(domain.getNombre());
        entity.setEmail(domain.getEmail());
        entity.setPassword(domain.getPassword());
        return entity;
    }

    public Usuario toDomain(UsuarioEntity entity) {
        if (entity == null) return null;
        return new Usuario(
            entity.getId(),
            entity.getNombre(),
            entity.getEmail(),
            entity.getPassword()
        );
    }
}