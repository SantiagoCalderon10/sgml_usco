package com.example.sgml_usco.repositorio;

import com.example.sgml_usco.modelo.Evidencia;
import com.example.sgml_usco.modelo.OrdenTrabajo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EvidenciaRepository extends JpaRepository<Evidencia, Long> {
/*
    List<Evidencia> findByOrdenTrabajo(OrdenTrabajo ordenTrabajo);

    List<Evidencia> findByTipo(String tipo);

 */
}
