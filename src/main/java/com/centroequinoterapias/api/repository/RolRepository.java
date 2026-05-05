package com.centroequinoterapias.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.centroequinoterapias.api.model.entity.Rol;

@Repository
public interface RolRepository extends JpaRepository<Rol, Long> {
    @Query("SELECT r FROM Rol r WHERE r.id <> 1")
    List<Rol> findAllExceptAdmin();
}
