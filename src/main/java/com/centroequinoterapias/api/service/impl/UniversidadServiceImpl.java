package com.centroequinoterapias.api.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.centroequinoterapias.api.model.entity.Universidad;
import com.centroequinoterapias.api.repository.UniversidadRepository;
import com.centroequinoterapias.api.service.UniversidadService;


@Service
public class UniversidadServiceImpl implements UniversidadService {

    @Autowired
    private UniversidadRepository universidadRepository;

    @Override
  
    public List<Universidad> listarTodo() {
        return universidadRepository.findAll();
    }
}
