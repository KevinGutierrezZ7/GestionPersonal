package com.centroequinoterapias.api.model.dto;

public class DatosAcademicosDTO {
    private Long idCarrera;
    private String nombreCarrera;
    private String nombreUniversidad;
    private Long idUniversidad;

    // Getters y Setters
    public Long getIdCarrera() { return idCarrera; }
    public void setIdCarrera(Long idCarrera) { this.idCarrera = idCarrera; }
    public String getNombreCarrera() { return nombreCarrera; }
    public void setNombreCarrera(String nombreCarrera) { this.nombreCarrera = nombreCarrera; }
    public String getNombreUniversidad() { return nombreUniversidad; }
    public void setNombreUniversidad(String nombreUniversidad) { this.nombreUniversidad = nombreUniversidad; }
    public Long getIdUniversidad() { return idUniversidad; }
    public void setIdUniversidad(Long idUniversidad) { this.idUniversidad = idUniversidad; }

}
