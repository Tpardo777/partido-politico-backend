package com.partido.adapter.database.sql;

import com.partido.core.domain.Usuario;
import com.partido.core.port.out.UsuarioRepositoryPort;
import com.partido.adapter.database.sql.entity.UsuarioEntity;
import com.partido.adapter.database.sql.mappers.UsuarioJpaMapper; 
import com.partido.adapter.database.sql.repository.UsuarioSpringDataJpaRepository; 
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository 
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {

    private final UsuarioSpringDataJpaRepository jpaRepository;
    private final UsuarioJpaMapper mapper;

    public UsuarioRepositoryAdapter(UsuarioSpringDataJpaRepository jpaRepository, UsuarioJpaMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Usuario> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Usuario> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Usuario> findByEmail(String email) {
        return jpaRepository.findByEmail(email).map(mapper::toDomain);
    }

    @Override
    public Usuario save(Usuario usuario) {
        // Tu método 'toEntity' (en mi ejemplo era 'toDb')
        UsuarioEntity entity = mapper.toEntity(usuario); 
        UsuarioEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public Optional<Usuario> findByResetToken(String token) {
        
        return jpaRepository.findByResetToken(token)
                .map(mapper::toDomain);
    }
}