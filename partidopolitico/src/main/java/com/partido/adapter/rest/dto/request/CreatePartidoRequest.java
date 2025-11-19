package com.partido.adapter.rest.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePartidoRequest {

    @NotBlank(message = "El nombre es obligatorio")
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

    @NotBlank(message = "El país es obligatorio")
    @Size(max = 100, message = "El nombre del país no puede exceder 100 caracteres")
    private String pais;

    @NotNull(message = "El número de presidentes es obligatorio")
    @PositiveOrZero(message = "El número de presidentes debe ser cero o positivo")
    private Integer numPresidentes;

    @NotNull(message = "El número de gobernadores es obligatorio")
    @PositiveOrZero(message = "El número de gobernadores debe ser cero o positivo")
    private Integer numGobernadores;

    @NotNull(message = "El número de alcaldes es obligatorio")
    @PositiveOrZero(message = "El número de alcaldes debe ser cero o positivo")
    private Integer numAlcaldes;

    @NotNull(message = "El número de concejales es obligatorio")
    @PositiveOrZero(message = "El número de concejales debe ser cero o positivo")
    private Integer numConcejales;

    @NotNull(message = "El número de congresistas es obligatorio")
    @PositiveOrZero(message = "El número de congresistas debe ser cero o positivo")
    private Integer numCongresistas;
}