package com.centroequinoterapias.api.service;

import java.util.List;

import com.centroequinoterapias.api.model.dto.PersonaDTO;

public interface PersonaService {
    
    PersonaDTO guardar(PersonaDTO dto);
    List<PersonaDTO> listarTodos();
    PersonaDTO buscarPorId(Long id);
    PersonaDTO editar(Long id, PersonaDTO dto);
    void eliminar(Long id);
}
