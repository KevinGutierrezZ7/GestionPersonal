package com.centroequinoterapias.api.service;

import java.util.List;

import com.centroequinoterapias.api.model.dto.AsistenciaDTO;
import com.centroequinoterapias.api.model.dto.TotalHorasDTO;


public interface AsistenciaService {
    AsistenciaDTO guardar(AsistenciaDTO dto);
    List<AsistenciaDTO> listarTodos();
    List<AsistenciaDTO> listarPorUsuario(Long idUsuario);
    AsistenciaDTO obtenerUltima(Long idUsuario);
    AsistenciaDTO editar(Long id, AsistenciaDTO dto);
    TotalHorasDTO obtenerTotalHoras(Long idUsuario);
} 
   


