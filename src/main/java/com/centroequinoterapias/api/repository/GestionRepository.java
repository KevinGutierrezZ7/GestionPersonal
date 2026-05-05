package com.centroequinoterapias.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.centroequinoterapias.api.model.entity.Usuario;
import com.centroequinoterapias.api.model.projections.ConteoUsuariosRolProjection;
import com.centroequinoterapias.api.model.projections.UsuarioDetalleProjection;

@Repository
public interface GestionRepository extends JpaRepository<Usuario, Long> {
    @Query(value = "SELECT p.nombre, p.apellido_paterno AS apellidoPaterno, " +
                   "p.apellido_materno AS apellidoMaterno, u.email, u.estado, " +
                   "r.nombre_rol AS nombreRol, ur.id_rol AS idRol, ur.id_usuario AS idUsuario, " +
                   "c.id AS idCarrera, c.nombre AS nombreCarrera, " + // Datos Carrera
                   "un.id AS idUniversidad, un.nombre AS nombreUniversidad " + // Datos Universidad
                   "FROM personas p " +
                   "JOIN usuarios u ON u.id_persona = p.id " +
                   "LEFT JOIN carreras c ON c.id = u.id_carrera " +
                   "LEFT JOIN universidades un ON un.id = c.id_universidad " +
                   "JOIN usuario_rol ur ON ur.id_usuario = u.id " +
                   "JOIN roles r ON r.id = ur.id_rol " +
                   "WHERE r.id != 1 AND u.verificado = true " +
                   "ORDER BY (CASE WHEN u.estado = 'ACTIVO' THEN 1 ELSE 2 END) ASC, p.nombre ASC", 
           nativeQuery = true)
    List<UsuarioDetalleProjection> listarUsuariosNativo();


    @Query(value = "SELECT ur.id_rol, COUNT(*) AS total_usuarios " +
               "FROM usuario_rol ur " +
               "JOIN usuarios u ON ur.id_usuario = u.id " +
               "WHERE ur.id_rol IN (3, 4, 5, 6) " +
               "AND u.estado = 'ACTIVO' " +
               "GROUP BY ur.id_rol " +
               "ORDER BY ur.id_rol ASC", nativeQuery = true)
    List<ConteoUsuariosRolProjection> obtenerConteoPorRoles();
}

