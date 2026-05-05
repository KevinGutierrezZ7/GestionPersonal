package com.centroequinoterapias.api.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.centroequinoterapias.api.model.dto.PersonaDTO;
import com.centroequinoterapias.api.model.entity.Persona;
import com.centroequinoterapias.api.repository.PersonaRepository;
import com.centroequinoterapias.api.service.PersonaService;

@Service
public class PersonaServiceImpl implements PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public PersonaDTO guardar(PersonaDTO dto) {
        Persona persona = new Persona();
        
        // Aplicamos la normalización (Mayúsculas + Trim) a todos los campos de texto
        persona.setNombre(normalizarDato(dto.getNombre()));
        persona.setApellidoPaterno(normalizarDato(dto.getApellidoPaterno()));
        persona.setApellidoMaterno(normalizarDato(dto.getApellidoMaterno()));
        
        persona.setCelular(dto.getCelular());
        persona.setFechaNacimiento(dto.getFechaNacimiento());
        persona.setCedula(dto.getCedula());
        
        persona = personaRepository.save(persona);
        dto.setId(persona.getId());
        return dto;
    }

    private String normalizarDato(String dato) {
        if (dato == null || dato.trim().isEmpty()) {
            return null; 
        }
        // Agregamos .toUpperCase() para que siempre guarde en mayúsculas
        return dato.trim().toUpperCase(); 
    }
    
    @Override
    public List<PersonaDTO> listarTodos() {
        List<Persona> personas = personaRepository.findAll();
        List<PersonaDTO> dtos = new ArrayList<>();
        for (Persona p : personas) {
            PersonaDTO dto = new PersonaDTO();
            dto.setId(p.getId());
            dto.setNombre(p.getNombre());
            dto.setApellidoPaterno(p.getApellidoPaterno());
            dto.setApellidoMaterno(p.getApellidoMaterno());
            //dto.setApellido(p.getApellido());
            dto.setCelular(p.getCelular());
            dto.setFechaNacimiento(p.getFechaNacimiento());
            dto.setCedula(p.getCedula());
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public PersonaDTO buscarPorId(Long id) {
        Persona p = personaRepository.findById(id).orElse(null);
        if (p == null) return null;
        PersonaDTO dto = new PersonaDTO();
        dto.setId(p.getId());
        dto.setNombre(p.getNombre());
        dto.setApellidoPaterno(p.getApellidoPaterno());
        dto.setApellidoMaterno(p.getApellidoMaterno());
        //dto.setApellido(p.getApellido());
        dto.setCelular(p.getCelular());
        dto.setFechaNacimiento(p.getFechaNacimiento());
        dto.setCedula(p.getCedula());
        return dto;
    }

    @Override
    public PersonaDTO editar(Long id, PersonaDTO dto) {
        Persona p = personaRepository.findById(id).orElse(null);
        if (p != null) {
            p.setNombre(dto.getNombre());
            p.setApellidoPaterno(dto.getApellidoPaterno());
            p.setApellidoMaterno(dto.getApellidoMaterno());
            //p.setApellido(dto.getApellido());
            p.setCelular(dto.getCelular());
            p.setFechaNacimiento(dto.getFechaNacimiento());
            p.setCedula(dto.getCedula());
            personaRepository.save(p);
            dto.setId(id);
            return dto;
        }
        return null;
    }

    @Override
    public void eliminar(Long id) {
        personaRepository.deleteById(id);
    }
}
