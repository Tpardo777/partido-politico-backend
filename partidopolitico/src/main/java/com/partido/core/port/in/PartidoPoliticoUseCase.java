package com.partido.core.port.in;

import com.partido.core.domain.PartidoPolitico;
import java.util.List;

public interface PartidoPoliticoUseCase {

    List<PartidoPolitico> listarTodos();

    PartidoPolitico buscarPorId(Long id);

    PartidoPolitico crear(PartidoPolitico partido);

    PartidoPolitico actualizar(Long id, PartidoPolitico partido);

    void eliminar(Long id);
}
