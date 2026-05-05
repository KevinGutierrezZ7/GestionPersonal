package com.centroequinoterapias.api.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String contrasena;
    private String estado; // Ejemplo: "ACTIVO", "INACTIVO"
    //private Long idPersona; // Relación simple por ID para no complicar con @OneToOne todavía
    private boolean verificado;
    @Column(unique = true)
    private String tokenVerificacion;

    // RELACIÓN SIMPLE CON PERSONA
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_persona") 
    private Persona persona;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_carrera", nullable = true) 
    private Carrera carrera;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private java.util.List<UsuarioRol> rolesAsignados = new java.util.ArrayList<>();

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    //public Long getIdPersona() { return idPersona; }
    //public void setIdPersona(Long idPersona) { this.idPersona = idPersona; }
    public boolean isVerificado() { return verificado; }
    public void setVerificado(boolean verificado) { this.verificado = verificado; }
    public String getTokenVerificacion() { return tokenVerificacion; }
    public void setTokenVerificacion(String tokenVerificacion) { this.tokenVerificacion = tokenVerificacion; }

    public Persona getPersona() { return persona; }
    public void setPersona(Persona persona) { this.persona = persona; }

    public Carrera getCarrera() { return carrera; }
    public void setCarrera(Carrera carrera) { this.carrera = carrera; }

    public void agregarRol(Rol rol) {
        UsuarioRol usuarioRol = new UsuarioRol();
        usuarioRol.setRol(rol);
        //ASIGNAR IR DEL USUARIO ACTUAL
        usuarioRol.setUsuario(this);
        usuarioRol.setFechaAsignacion(java.time.LocalDateTime.now());
        this.rolesAsignados.add(usuarioRol);
    }
}
