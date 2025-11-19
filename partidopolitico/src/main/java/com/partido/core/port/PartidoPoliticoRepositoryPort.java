package com.partido.core.port;

import com.partido.core.domain.PartidoPolitico;


import java.util.List;
import java.util.Optional;

public interface PartidoPoliticoRepositoryPort {

    PartidoPolitico save(PartidoPolitico partido);

    Optional<PartidoPolitico> findById(Long id);

    List<PartidoPolitico> findAll();

    void deleteById(Long id);
}
