package com.example.sgml_usco.repositorio;

import com.example.sgml_usco.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // 🔹 Buscar usuario por email
    Optional<Usuario> findByCorreo(String email);

    // 🔹 Buscar usuarios por rol (ej: ADMIN, COORDINADOR, OPERARIO)
    List<Usuario> findByRol_Nombre(String nombreRol);

    // 🔹 Buscar operarios por habilidad y ubicación
    List<Usuario> findByHabilidadAndUbicacion(String habilidad, String ubicacion);
}