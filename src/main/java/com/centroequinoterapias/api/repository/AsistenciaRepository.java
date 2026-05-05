package com.centroequinoterapias.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.centroequinoterapias.api.model.dto.TotalHorasDTO;
import com.centroequinoterapias.api.model.entity.Asistencia;


public interface AsistenciaRepository extends JpaRepository<Asistencia, Long>{
    List<Asistencia> findByUsuarioId(Long idUsuario);
    Optional<Asistencia> findFirstByUsuarioIdOrderByIdDesc(Long usuarioId);

    @Query(value = "SELECT id_usuario as idUsuario, " +
               "TRUNC(EXTRACT(EPOCH FROM SUM(hora_salida - hora_entrada)) / 3600) || ':' || " +
               "to_char(EXTRACT(MINUTE FROM SUM(hora_salida - hora_entrada)), 'FM00') || ':' || " +
               "to_char(EXTRACT(SECOND FROM SUM(hora_salida - hora_entrada)), 'FM00') AS totalAcumulado " +
               "FROM asistencia " +
               "WHERE hora_salida IS NOT NULL AND id_usuario = :idUsuario " +
               "GROUP BY id_usuario", nativeQuery = true)
    TotalHorasDTO obtenerTotalHorasPorUsuario(@Param("idUsuario") Long idUsuario);
    
} 
