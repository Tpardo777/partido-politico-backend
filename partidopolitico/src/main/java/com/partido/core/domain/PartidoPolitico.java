package com.partido.core.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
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

    @JsonProperty("num_presidentes")
    private Integer numPresidentes;

    @JsonProperty("num_gobernadores")
    private Integer numGobernadores;

    @JsonProperty("num_alcaldes")
    private Integer numAlcaldes;

    @JsonProperty("num_concejales")
    private Integer numConcejales;

    @JsonProperty("num_congresistas")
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
