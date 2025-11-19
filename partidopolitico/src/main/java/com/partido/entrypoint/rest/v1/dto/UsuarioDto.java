package com.partido.entrypoint.rest.v1.dto;


public class UsuarioDto {
    private Long id;
    private String nombre;
    private String email;
    private String password; // Se necesita para crear/actualizar, pero no se debe devolver

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}