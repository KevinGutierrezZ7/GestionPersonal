package com.centroequinoterapias.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.centroequinoterapias.api.model.entity.UsuarioRol;

import java.util.Optional;

public interface UsuarioRolRepository extends JpaRepository<UsuarioRol, Long> {
    // Busca si el usuario ya tiene un rol asignado para actualizarlo en lugar de crear uno nuevo// Cambia findByUsuarioIdUsuario -> findByUsuarioId
    Optional<UsuarioRol> findByUsuarioId(Long idUsuario);
}
