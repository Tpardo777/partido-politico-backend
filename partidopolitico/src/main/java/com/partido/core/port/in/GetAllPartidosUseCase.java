package com.partido.core.port.in;


import com.partido.core.domain.PartidoPolitico;

import java.util.List;

public interface GetAllPartidosUseCase {
    List<PartidoPolitico> execute();
}