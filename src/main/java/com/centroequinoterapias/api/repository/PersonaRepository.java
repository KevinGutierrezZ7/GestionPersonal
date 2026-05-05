package com.centroequinoterapias.api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.centroequinoterapias.api.model.entity.Persona;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {
    @Query("SELECT u.persona FROM Usuario u WHERE u.id = :usuarioId")
    Optional<Persona> findByUsuarioId(@Param("usuarioId") Long usuarioId);
}
