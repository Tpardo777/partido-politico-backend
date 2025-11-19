package com.partido.core.port.out;



import com.partido.core.domain.PartidoPolitico;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida - Define qué necesita el core del mundo exterior
 * Es implementado por el adapter (PartidoPoliticoRepositoryAdapter)
 */
public interface PartidoPoliticoRepositoryPort {

    PartidoPolitico save(PartidoPolitico partidoPolitico);

    Optional<PartidoPolitico> findById(Long id);

    Optional<PartidoPolitico> findByNombre(String nombre);

    List<PartidoPolitico> findAll();

    void deleteById(Long id);

    boolean existsById(Long id);

    boolean existsByNombre(String nombre);
}