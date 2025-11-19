package com.partido.core.port.in;


import com.partido.core.domain.PartidoPolitico;

public interface GetPartidoPoliticoUseCase {
    PartidoPolitico execute(Long id);
}