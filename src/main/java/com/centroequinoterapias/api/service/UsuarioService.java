package com.centroequinoterapias.api.service;

import java.util.List;

import com.centroequinoterapias.api.model.dto.DatosAcademicosDTO;
import com.centroequinoterapias.api.model.dto.PersonaDTO;
import com.centroequinoterapias.api.model.dto.UsuarioDTO;

public interface UsuarioService {
    
    UsuarioDTO guardar(UsuarioDTO dto);
    List<UsuarioDTO> listarTodos();
    UsuarioDTO buscarPorId(Long id);
    UsuarioDTO editar(Long id, UsuarioDTO dto);
    void eliminar(Long id);
    
    UsuarioDTO login(String email, String contrasena);
    UsuarioDTO loginConGoogle(String token);
    PersonaDTO obtenerPersonaPorUsuarioId(Long id);
    PersonaDTO actualizarPersonaPorUsuarioId(Long id, PersonaDTO personaDto);
    String obtenerNombreRol(Long idUsuario);
    DatosAcademicosDTO obtenerDatosAcademicosPorUsuarioId(Long id);
}
