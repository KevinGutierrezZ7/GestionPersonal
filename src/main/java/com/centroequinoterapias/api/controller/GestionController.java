package com.centroequinoterapias.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.centroequinoterapias.api.model.entity.Rol;
import com.centroequinoterapias.api.model.projections.ConteoUsuariosRolProjection;
import com.centroequinoterapias.api.model.projections.UsuarioDetalleProjection;
import com.centroequinoterapias.api.service.GestionService;


@RestController
@RequestMapping("/api/gestion")
public class GestionController {
    @Autowired
    private  GestionService gestionService;

    @GetMapping("/lista-personal")
    public ResponseEntity<List<UsuarioDetalleProjection>> listarPersonal() {
        return new ResponseEntity<>(gestionService.obtenerUsuarios(), HttpStatus.OK);
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<?> actualizarEstado(@PathVariable Long id, @RequestParam String nuevoEstado) {
        try {
            gestionService.cambiarEstado(id, nuevoEstado);
            return ResponseEntity.ok().body("Estado actualizado correctamente");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al actualizar: " + e.getMessage());
        }
    }

    @GetMapping("/roles")
    public ResponseEntity<List<Rol>> listarRoles() {
        return ResponseEntity.ok(gestionService.listarRolesDisponibles());
    }

    @PatchMapping("/{idUsuario}/rol")
    public ResponseEntity<?> actualizarRol(@PathVariable Long idUsuario, @RequestParam Long idRol) {
        gestionService.asignarNuevoRol(idUsuario, idRol);
        return ResponseEntity.ok("Rol asignado correctamente");
    }
    @GetMapping("/resumen-roles")
    public ResponseEntity<List<ConteoUsuariosRolProjection>> obtenerResumenRoles() {
        List<ConteoUsuariosRolProjection> resumen = gestionService.obtenerResumenUsuariosPorRol();
        return ResponseEntity.ok(resumen);
    }
}
