package com.example.sgml_usco.repositorio;

import com.example.sgml_usco.modelo.OrdenTrabajo;
import com.example.sgml_usco.modelo.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdenTrabajoRepository extends JpaRepository<OrdenTrabajo, Long> {

    List<OrdenTrabajo> findByTicket(Ticket ticket);

    List<OrdenTrabajo> findByEstadoTrabajo(String estadoTrabajo);
}
