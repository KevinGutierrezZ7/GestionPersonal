package com.centroequinoterapias.api.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.centroequinoterapias.api.model.entity.Rol;
import com.centroequinoterapias.api.model.entity.Usuario;
import com.centroequinoterapias.api.model.entity.UsuarioRol;
import com.centroequinoterapias.api.model.projections.ConteoUsuariosRolProjection;
import com.centroequinoterapias.api.model.projections.UsuarioDetalleProjection;
import com.centroequinoterapias.api.repository.GestionRepository;
import com.centroequinoterapias.api.repository.RolRepository;
import com.centroequinoterapias.api.repository.UsuarioRepository;
import com.centroequinoterapias.api.repository.UsuarioRolRepository;
import com.centroequinoterapias.api.service.GestionService;

import jakarta.transaction.Transactional;

@Service
public class GestionServiceImpl implements GestionService {
    @Autowired
    private GestionRepository gestionRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private UsuarioRolRepository usuarioRolRepository;

    @Override
    public List<UsuarioDetalleProjection> obtenerUsuarios() {
        // JPA ya devuelve la lista mapeada correctamente a la interfaz
        return gestionRepository.listarUsuariosNativo();
    }

    @Override
    public void cambiarEstado(Long id, String estado) {
        Usuario usuario = usuarioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
        // Normalizamos el estado a MAYÚSCULAS para evitar errores de comparación
        usuario.setEstado(estado.toUpperCase()); 
        usuarioRepository.save(usuario);
    }

    @Override
    public List<Rol> listarRolesDisponibles() {
        return rolRepository.findAllExceptAdmin();
    }

    @Override
    @Transactional
    public void asignarNuevoRol(Long idUsuario, Long idRol) {
        // 1. Solo una consulta: ¿Existe ya este usuario en la tabla intermedia?
        UsuarioRol usuarioRol = usuarioRolRepository.findByUsuarioId(idUsuario)
            .orElseGet(UsuarioRol::new); 

        // 2. No hacen SELECT, solo asignan el ID para la FK
        usuarioRol.setUsuario(usuarioRepository.getReferenceById(idUsuario));
        usuarioRol.setRol(rolRepository.getReferenceById(idRol));
        usuarioRol.setFechaAsignacion(LocalDateTime.now());

        // 3. Ejecuta el UPDATE o INSERT directo
        usuarioRolRepository.save(usuarioRol);
    }
    @Override
    public List<ConteoUsuariosRolProjection> obtenerResumenUsuariosPorRol() {
        return gestionRepository.obtenerConteoPorRoles();
    }

}
