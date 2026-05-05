package com.centroequinoterapias.api.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.centroequinoterapias.api.model.dto.DatosAcademicosDTO;
import com.centroequinoterapias.api.model.dto.PersonaDTO;
import com.centroequinoterapias.api.model.dto.UsuarioDTO;
import com.centroequinoterapias.api.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioDTO> guardar(@RequestBody UsuarioDTO dto) {
        return ResponseEntity.ok(usuarioService.guardar(dto));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> listar() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> editar(@PathVariable Long id, @RequestBody UsuarioDTO dto) {
        return ResponseEntity.ok(usuarioService.editar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UsuarioDTO loginRequest) {

        UsuarioDTO usuarioValido = usuarioService.login(loginRequest.getEmail(), loginRequest.getContrasena());

        if (usuarioValido != null) {
            return ResponseEntity.ok(usuarioValido);
        } else {
            // Caso: El correo no existe o la contraseña no coincide
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Email o contraseña incorrectos");
        }

    }
    @PostMapping("/login-google")
    public ResponseEntity<?> loginWithGoogle(@RequestBody Map<String, String> body) {
        String idTokenString = body.get("idToken");
        
        // 1. Validar el token con Google
        UsuarioDTO usuarioValido = usuarioService.loginConGoogle(idTokenString);

        if (usuarioValido != null) {
            return ResponseEntity.ok(usuarioValido);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Token de Google inválido");
        }
    }

    @GetMapping("/{id}/datos-personales")
    public ResponseEntity<?> obtenerDatosPersonales(@PathVariable Long id) {
        try {
            // El servicio debe retornar un DTO de la Persona asociada a ese ID de usuario
            return ResponseEntity.ok(usuarioService.obtenerPersonaPorUsuarioId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/{id}/datos-personales")
    public ResponseEntity<?> actualizarDatosPersonales(@PathVariable Long id, @RequestBody PersonaDTO personaDto) {
        try {
            // Llamamos al servicio pasando el ID del usuario y el objeto con los nuevos
            // datos
            PersonaDTO actualizada = usuarioService.actualizarPersonaPorUsuarioId(id, personaDto);
            return ResponseEntity.ok(actualizada);
        } catch (RuntimeException e) {
            // Si el usuario no existe o no tiene persona vinculada, devolvemos 404
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            // Para cualquier otro error (error de base de datos, etc.) devolvemos 500
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al actualizar los datos");
        }
    }

    @GetMapping("/{id}/rol")
    public ResponseEntity<?> getRolByUsuario(@PathVariable Long id) {
        String nombreRol = usuarioService.obtenerNombreRol(id);
        Map<String, String> response = new HashMap<>();
        response.put("nombre", nombreRol);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/datos-academicos")
    public ResponseEntity<DatosAcademicosDTO> obtenerDatosAcademicos(@PathVariable Long id) {
        DatosAcademicosDTO datos = usuarioService.obtenerDatosAcademicosPorUsuarioId(id);
        return ResponseEntity.ok(datos);
    }

}
