package com.centroequinoterapias.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.centroequinoterapias.api.model.dto.AsistenciaDTO;
import com.centroequinoterapias.api.model.dto.TotalHorasDTO;
import com.centroequinoterapias.api.service.AsistenciaService;

@RestController
@RequestMapping("/api/asistencias")
public class AsistenciController {
    
    @Autowired
    private AsistenciaService asistenciaService;

    @PostMapping("/guardar")
    public AsistenciaDTO guardar(@RequestBody AsistenciaDTO dto) {
        return asistenciaService.guardar(dto);
    }

    @GetMapping("/listar")
    public List<AsistenciaDTO> listar() {
        return asistenciaService.listarTodos();
    }
    @GetMapping("/usuario/{id}")
    public List<AsistenciaDTO> listarPorUsuario(@PathVariable Long id) {
        return asistenciaService.listarPorUsuario(id);
    }

    @GetMapping("/usuario/ultimo/{id}")
    public AsistenciaDTO obtenerUltima(@PathVariable Long id) {
        return asistenciaService.obtenerUltima(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AsistenciaDTO> editar(@PathVariable Long id, @RequestBody AsistenciaDTO dto) {
        return ResponseEntity.ok(asistenciaService.editar(id, dto));
    }

    @GetMapping("/usuario/total-horas/{id}")
    public ResponseEntity<TotalHorasDTO> obtenerTotalHoras(@PathVariable Long id) {
        TotalHorasDTO total = asistenciaService.obtenerTotalHoras(id);
        return ResponseEntity.ok(total);
    }

}
