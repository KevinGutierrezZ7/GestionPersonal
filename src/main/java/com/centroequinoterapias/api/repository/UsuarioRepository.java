package com.centroequinoterapias.api.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import com.centroequinoterapias.api.model.entity.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByEmail(String email); // Esto devuelve true si el email ya existe
    Optional<Usuario> findByTokenVerificacion(String token);

    Optional<Usuario> findByEmail(String email);  //login

    @Query(value = "SELECT r.nombre_rol FROM usuarios u " +
                   "JOIN usuario_rol ur ON ur.id_usuario = u.id " +
                   "JOIN roles r ON r.id = ur.id_rol " +
                   "WHERE u.id = :idUsuario", nativeQuery = true)
    String findRolByUsuarioId(@Param("idUsuario") Long idUsuario);
}
