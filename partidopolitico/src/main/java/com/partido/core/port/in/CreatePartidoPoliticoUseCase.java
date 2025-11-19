package com.partido.core.port.in;


import com.partido.core.domain.PartidoPolitico;

public interface CreatePartidoPoliticoUseCase {
    PartidoPolitico execute(PartidoPolitico partidoPolitico);
}