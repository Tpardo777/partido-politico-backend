package com.partido.adapter.database.sql.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.partido.adapter.database.sql.entity.PartidoPoliticoEntity;

public interface PartidoPoliticoJpaRepository extends JpaRepository<PartidoPoliticoEntity, Long> {
}
