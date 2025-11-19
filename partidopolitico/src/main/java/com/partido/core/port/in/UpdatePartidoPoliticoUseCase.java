package com.partido.core.port.in;


import com.partido.core.domain.PartidoPolitico;

public interface UpdatePartidoPoliticoUseCase {
    PartidoPolitico execute(Long id, PartidoPolitico partidoPolitico);
}