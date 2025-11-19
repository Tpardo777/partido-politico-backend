package com.partido.adapter.database.sql.repository;

import com.partido.adapter.database.sql.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioSpringDataJpaRepository extends JpaRepository<UsuarioEntity, Long> {
    
    // Spring Data crea la consulta automáticamente por el nombre del método
    Optional<UsuarioEntity> findByEmail(String email);

Optional<UsuarioEntity> findByResetToken(String resetToken);
}