package com.example.sgml_usco.repositorio;

import com.example.sgml_usco.modelo.OrdenTrabajo;
import com.example.sgml_usco.modelo.Reporte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReporteRepository extends JpaRepository<Reporte, Long> {

    List<Reporte> findByOrdenTrabajo(OrdenTrabajo ordenTrabajo);

/*
    List<Reporte> findByOrdenTrabajoIdOrden(Long idOrden);
    */
}

