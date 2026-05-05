package com.centroequinoterapias.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.centroequinoterapias.api.model.dto.CarreraDTO;
import com.centroequinoterapias.api.service.CarreraService;

@RestController
@RequestMapping("/api/carreras")
public class CarreraController {
    @Autowired
    private CarreraService carreraService;

    // Ejemplo: GET /api/carreras/universidad/1
    @GetMapping("/universidad/{id}")
    public List<CarreraDTO> listarPorUniversidad(@PathVariable Long id) {
        return carreraService.listarPorUniversidad(id);
    }
}
