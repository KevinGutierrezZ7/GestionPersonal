package com.centroequinoterapias.api.service.impl;

import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.centroequinoterapias.api.model.dto.CarreraDTO;
import com.centroequinoterapias.api.model.entity.Carrera;
import com.centroequinoterapias.api.repository.CarreraRepository;
import com.centroequinoterapias.api.service.CarreraService;

@Service
public class CarreraServiceImpl implements CarreraService {
    @Autowired
    private CarreraRepository carreraRepository;

    @Override

    public List<CarreraDTO> listarPorUniversidad(Long universidadId) {
        List<Carrera> carreras = carreraRepository.findByUniversidadId(universidadId);
        List<CarreraDTO> dtos = new ArrayList<>();

        for (Carrera c : carreras) {
            CarreraDTO dto = new CarreraDTO();
            dto.setId(c.getId());
            dto.setNombre(c.getNombre());
            if (c.getUniversidad() != null) {
                dto.setIdUniversidad(c.getUniversidad().getId());
            }
            dtos.add(dto);
        }
        return dtos;
    }
}
