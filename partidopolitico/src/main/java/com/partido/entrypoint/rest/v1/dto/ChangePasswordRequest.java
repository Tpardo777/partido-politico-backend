package com.partido.entrypoint.rest.v1.dto;



import jakarta.validation.constraints.NotBlank;

public record ChangePasswordRequest(
    @NotBlank(message = "La contraseña antigua no puede estar vacía") 
    String antiguaPassword,
    
    @NotBlank(message = "La nueva contraseña no puede estar vacía") 
    String nuevaPassword
) {}