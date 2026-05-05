package com.centroequinoterapias.api.model.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pacientes")
@Data
@NoArgsConstructor
public class Paciente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Seguimos el mismo patrón que en tu clase Usuario
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_persona", nullable = false) 
    private Persona persona;

    @Column(length = 255)
    private String diagnostico;

    @Column(name = "metodo_calma", columnDefinition = "TEXT")
    private String metodoCalma; // "Como lograr mantenerlo en calma"
    private String hobbies;
    private String ocupacion;

    @Column(name = "nivel_academico")
    private String nivelAcademico;


    @Column(name = "sesiones_totales")
    private Integer sesionesTotales = 0;

    @Column(name = "sesiones_completadas")
    private Integer sesionesCompletadas = 0;
}