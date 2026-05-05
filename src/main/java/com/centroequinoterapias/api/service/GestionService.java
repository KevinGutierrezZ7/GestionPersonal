package com.centroequinoterapias.api.service;

import java.util.List;

import com.centroequinoterapias.api.model.entity.Rol;
import com.centroequinoterapias.api.model.projections.ConteoUsuariosRolProjection;
import com.centroequinoterapias.api.model.projections.UsuarioDetalleProjection;

public interface GestionService {
    List<UsuarioDetalleProjection> obtenerUsuarios();
    void cambiarEstado(Long id, String estado);
    List<Rol> listarRolesDisponibles();
    void asignarNuevoRol(Long idUsuario, Long idRol);
    List<ConteoUsuariosRolProjection> obtenerResumenUsuariosPorRol();
}
