package com.centroequinoterapias.api.model.dto;

import java.time.LocalDate;

import java.time.LocalTime;


public class AsistenciaDTO {
    private Long id;
    private Long idUsuario; // Para recibir solo el ID del usuario
    private LocalDate fecha;
    private LocalTime horaEntrada;
    private LocalTime horaSalida;
   

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Long idUsuario) { this.idUsuario = idUsuario; }
    public LocalTime getHoraEntrada() { return horaEntrada; }
    public void setHoraEntrada(LocalTime horaEntrada) { this.horaEntrada = horaEntrada; }
    public LocalTime getHoraSalida() { return horaSalida; }
    public void setHoraSalida(LocalTime horaSalida) { this.horaSalida = horaSalida; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
}
