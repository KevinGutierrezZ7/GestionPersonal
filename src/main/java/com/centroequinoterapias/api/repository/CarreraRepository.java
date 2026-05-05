package com.centroequinoterapias.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.centroequinoterapias.api.model.entity.Carrera;

@Repository
public interface CarreraRepository extends JpaRepository<Carrera, Long> {
    List<Carrera> findByUniversidadId(Long universidadId);
}
