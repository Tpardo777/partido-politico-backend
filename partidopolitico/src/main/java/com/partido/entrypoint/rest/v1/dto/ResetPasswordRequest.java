package com.partido.entrypoint.rest.v1.dto;


import jakarta.validation.constraints.NotEmpty;

public class ResetPasswordRequest {

    @NotEmpty
    private String token;

    @NotEmpty
    private String nuevaPassword;

    // Getters y Setters
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getNuevaPassword() { return nuevaPassword; }
    public void setNuevaPassword(String nuevaPassword) { this.nuevaPassword = nuevaPassword; }
}