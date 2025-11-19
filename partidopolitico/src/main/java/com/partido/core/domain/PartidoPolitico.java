package com.partido.core.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PartidoPolitico {

    private Long id;
    private String nombre;
    private String eslogan;
    private String presidente;
    private String secretario;
    private String tesorero;
    private String pais;
    private Integer numPresidentes;
    private Integer numGobernadores;
    private Integer numAlcaldes;
    private Integer numConcejales;
    private Integer numCongresistas;

    public boolean isValid() {
        return nombre != null && !nombre.trim().isEmpty() 
               && pais != null && !pais.trim().isEmpty();
    }

    public int getTotalCargosElectos() {
        return (numPresidentes != null ? numPresidentes : 0) +
               (numGobernadores != null ? numGobernadores : 0) +
               (numAlcaldes != null ? numAlcaldes : 0) +
               (numConcejales != null ? numConcejales : 0) +
               (numCongresistas != null ? numCongresistas : 0);
    }
}