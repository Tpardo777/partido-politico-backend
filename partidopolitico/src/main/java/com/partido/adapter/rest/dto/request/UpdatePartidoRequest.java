package com.partido.adapter.rest.dto.request;


import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePartidoRequest {

    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    @Size(max = 255, message = "El eslogan no puede exceder 255 caracteres")
    private String eslogan;

    @Size(max = 100, message = "El nombre del presidente no puede exceder 100 caracteres")
    private String presidente;

    @Size(max = 100, message = "El nombre del secretario no puede exceder 100 caracteres")
    private String secretario;

    @Size(max = 100, message = "El nombre del tesorero no puede exceder 100 caracteres")
    private String tesorero;

    @Size(max = 100, message = "El nombre del país no puede exceder 100 caracteres")
    private String pais;

    @PositiveOrZero(message = "El número de presidentes debe ser cero o positivo")
    private Integer numPresidentes;

    @PositiveOrZero(message = "El número de gobernadores debe ser cero o positivo")
    private Integer numGobernadores;

    @PositiveOrZero(message = "El número de alcaldes debe ser cero o positivo")
    private Integer numAlcaldes;

    @PositiveOrZero(message = "El número de concejales debe ser cero o positivo")
    private Integer numConcejales;

    @PositiveOrZero(message = "El número de congresistas debe ser cero o positivo")
    private Integer numCongresistas;
}