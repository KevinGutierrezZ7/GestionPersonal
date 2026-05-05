package com.centroequinoterapias.api.model.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
@Table(name = "roles")
public class Rol {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreRol; // Ejemplo: "ADMIN", "USUARIO"
    private String descripcion;

    @JsonIgnore
    @OneToMany(mappedBy = "rol")
    private List<UsuarioRol> usuariosConEsteRol;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombreRol() { return nombreRol; }
    public void setNombreRol(String nombreRol) { this.nombreRol = nombreRol; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public List<UsuarioRol> getUsuariosConEsteRol() { return usuariosConEsteRol; }
    public void setUsuariosConEsteRol(List<UsuarioRol> usuariosConEsteRol) { this.usuariosConEsteRol = usuariosConEsteRol; }
}
