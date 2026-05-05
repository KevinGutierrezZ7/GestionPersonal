package com.centroequinoterapias.api.model.projections;

public interface UsuarioDetalleProjection {
    String getNombre();
    String getApellidoPaterno();
    String getApellidoMaterno();
    String getEmail();
    String getEstado();
    String getNombreRol();
    Long getIdRol();
    Long getIdUsuario();
    Long getIdCarrera();
    String getNombreCarrera();
    Long getIdUniversidad();
    String getNombreUniversidad();

}