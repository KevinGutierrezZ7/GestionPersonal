package com.centroequinoterapias.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.centroequinoterapias.api.model.entity.Universidad;
import com.centroequinoterapias.api.service.UniversidadService;

@RestController
@RequestMapping("/api/universidades")
public class UniversidadController {

    @Autowired
    private UniversidadService universidadService;

    @GetMapping
    public List<Universidad> listar() {
        return universidadService.listarTodo();
    }
}
