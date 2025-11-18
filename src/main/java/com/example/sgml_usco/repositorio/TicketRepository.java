package com.example.sgml_usco.repositorio;

import com.example.sgml_usco.modelo.Dependencia;
import com.example.sgml_usco.modelo.EstadoTicket;
import com.example.sgml_usco.modelo.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByDependencia(Dependencia dependencia);

    List<Ticket> findByEstado(EstadoTicket estadoTicket);

    Optional<Object> findById(long intExact);
}