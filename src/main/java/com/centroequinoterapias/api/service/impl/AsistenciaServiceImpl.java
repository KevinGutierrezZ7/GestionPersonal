package com.centroequinoterapias.api.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.centroequinoterapias.api.model.dto.AsistenciaDTO;
import com.centroequinoterapias.api.model.dto.TotalHorasDTO;
import com.centroequinoterapias.api.model.entity.Asistencia;
import com.centroequinoterapias.api.model.entity.Usuario;
import com.centroequinoterapias.api.repository.AsistenciaRepository;
import com.centroequinoterapias.api.repository.UsuarioRepository;
import com.centroequinoterapias.api.service.AsistenciaService;

@Service
public class AsistenciaServiceImpl implements AsistenciaService {

    @Autowired
    private AsistenciaRepository asistenciaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public AsistenciaDTO guardar(AsistenciaDTO dto) {
        Asistencia asistencia = new Asistencia();
        
        // Buscamos el usuario para la relación
        Usuario usuario = usuarioRepository.findById(dto.getIdUsuario()).orElse(null);
        if (usuario == null) throw new RuntimeException("Usuario no existe");

        asistencia.setUsuario(usuario);
        asistencia.setFecha(LocalDate.now());
        asistencia.setHoraEntrada(dto.getHoraEntrada());
        asistencia.setHoraSalida(dto.getHoraSalida());

        asistencia = asistenciaRepository.save(asistencia);
        dto.setId(asistencia.getId());
        return dto;
    }

    @Override
    public List<AsistenciaDTO> listarTodos() {
        List<Asistencia> asistencias = asistenciaRepository.findAll();
        List<AsistenciaDTO> dtos = new ArrayList<>();
        
        for (Asistencia a : asistencias) {
            AsistenciaDTO dto = new AsistenciaDTO();
            dto.setId(a.getId());
            dto.setIdUsuario(a.getUsuario().getId());
            dto.setFecha(a.getFecha());
            dto.setHoraEntrada(a.getHoraEntrada());
            dto.setHoraSalida(a.getHoraSalida());
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public List<AsistenciaDTO> listarPorUsuario(Long idUsuario) {
        // Usamos el nuevo método del repositorio
        List<Asistencia> asistencias = asistenciaRepository.findByUsuarioId(idUsuario);
        List<AsistenciaDTO> dtos = new ArrayList<>();
        
        for (Asistencia a : asistencias) {
            AsistenciaDTO dto = new AsistenciaDTO();
            dto.setId(a.getId());
            dto.setIdUsuario(a.getUsuario().getId());
            dto.setFecha(a.getFecha());
            dto.setHoraEntrada(a.getHoraEntrada());
            dto.setHoraSalida(a.getHoraSalida());
            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public AsistenciaDTO editar(Long id, AsistenciaDTO dto) {
        Asistencia a = asistenciaRepository.findById(id).orElse(null);
        if (a != null) {
            if (dto.getHoraEntrada() != null) {
            a.setHoraEntrada(dto.getHoraEntrada());
            }
            
            if (dto.getHoraSalida() != null) {
                a.setHoraSalida(dto.getHoraSalida());
            }
            
            if (dto.getFecha() != null) {
                a.setFecha(dto.getFecha());
            }

            asistenciaRepository.save(a);
            dto.setId(id);
            return dto;
        }
        return null;
    }
    @Override
    public AsistenciaDTO obtenerUltima(Long idUsuario) {
        return asistenciaRepository.findFirstByUsuarioIdOrderByIdDesc(idUsuario)
                .map(a -> {
                    AsistenciaDTO dto = new AsistenciaDTO();
                    dto.setId(a.getId());
                    dto.setIdUsuario(a.getUsuario().getId());
                    dto.setFecha(a.getFecha());
                    dto.setHoraEntrada(a.getHoraEntrada());
                    dto.setHoraSalida(a.getHoraSalida());
                    return dto;
                }).orElse(null); // O lanzar una excepción si prefieres
    }
    @Override
    public TotalHorasDTO obtenerTotalHoras(Long idUsuario) {
        return asistenciaRepository.obtenerTotalHorasPorUsuario(idUsuario);
    }


}
