package com.centroequinoterapias.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.centroequinoterapias.api.model.entity.Universidad;

@Repository
public interface UniversidadRepository extends JpaRepository<Universidad, Long> {
}
