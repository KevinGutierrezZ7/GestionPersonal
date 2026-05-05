package com.centroequinoterapias.api.model.dto;

public class CarreraDTO {
    
    private Long id;
    private String nombre;
    private Long idUniversidad;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Long getIdUniversidad() { return idUniversidad; }
    public void setIdUniversidad(Long idUniversidad) { this.idUniversidad = idUniversidad; }
}
