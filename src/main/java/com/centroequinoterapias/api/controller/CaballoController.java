package com.centroequinoterapias.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.centroequinoterapias.api.model.entity.Caballo;
import com.centroequinoterapias.api.repository.CaballoRepository;

@RestController
@RequestMapping("/api/caballos")
public class CaballoController {
    
    @Autowired
    private CaballoRepository repository;

    @GetMapping
    public List<Caballo> listarTodos() {
        return repository.findAll();
    }
}
