package com.centroequinoterapias.api.service;

import java.util.List;

import com.centroequinoterapias.api.model.dto.CarreraDTO;

public interface CarreraService {
    List<CarreraDTO> listarPorUniversidad(Long universidadId);
}