package com.example.sgml_usco.repositorio;


import com.example.sgml_usco.modelo.Dependencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DependenciaRepository extends JpaRepository<Dependencia, Long> {
}
