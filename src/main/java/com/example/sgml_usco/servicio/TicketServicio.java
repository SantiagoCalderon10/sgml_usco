package com.example.sgml_usco.servicio;

import com.example.sgml_usco.modelo.Dependencia;
import com.example.sgml_usco.modelo.EstadoTicket;
import com.example.sgml_usco.modelo.Prioridad;
import com.example.sgml_usco.modelo.Ticket;
import com.example.sgml_usco.modelo.Usuario;
import com.example.sgml_usco.repositorio.DependenciaRepository;
import com.example.sgml_usco.repositorio.TicketRepository;
import com.example.sgml_usco.repositorio.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketServicio {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private DependenciaRepository dependenciaRepository;

    // ✅ Crear un ticket asignando el usuario creador
    public Ticket crearTicket(Ticket ticket, Long idUsuarioCreador) {
        Usuario creador = usuarioRepository.findById(idUsuarioCreador)
                .orElseThrow(() -> new EntityNotFoundException("Usuario creador no encontrado"));

        ticket.setCreadoPor(creador);
        ticket.setEstado(EstadoTicket.PENDIENTE);
        return ticketRepository.save(ticket);
    }

    // ✅ Asignar ticket a un usuario técnico
    public Ticket asignarTicket(Long idTicket, Long idUsuarioAsignado) {
        Ticket ticket = ticketRepository.findById(idTicket)
                .orElseThrow(() -> new EntityNotFoundException("Ticket no encontrado"));

        Usuario asignado = usuarioRepository.findById(idUsuarioAsignado)
                .orElseThrow(() -> new EntityNotFoundException("Usuario asignado no encontrado"));

        ticket.setAsignadoA(asignado);
        ticket.setEstado(EstadoTicket.ASIGNADO);

        return ticketRepository.save(ticket);
    }

    // ✅ Cambiar estado del ticket correctamente
    public Ticket cambiarEstado(Long idTicket, EstadoTicket nuevoEstado) throws Exception {
        Ticket ticket = ticketRepository.findById(idTicket)
                .orElseThrow(() -> new EntityNotFoundException("Ticket no encontrado"));
        if (nuevoEstado.name().equalsIgnoreCase("FINALIZADO") && nuevoEstado.name().equalsIgnoreCase("CERRADO")) {
           ticket.setEstado(nuevoEstado);
           return ticketRepository.save(ticket);
        } else{
            throw new Exception("No puedes cerrar el ticket sin haberlo completado");
        }
    }

    // ✅ Listar todos los tickets
    public List<Ticket> listarTodos() {
        return ticketRepository.findAll();
    }

    // ✅ Obtener un ticket por su ID
    public Ticket obtenerPorId(Long idTicket) {
        return ticketRepository.findById(idTicket)
                .orElseThrow(() -> new EntityNotFoundException("Ticket no encontrado"));
    }

    // ✅ Eliminar ticket sin roles
    public void eliminarTicket(Long idTicket) {
        if (!ticketRepository.existsById(idTicket)) {
            throw new EntityNotFoundException("El ticket no existe");
        }
        ticketRepository.deleteById(idTicket);
    }

    // ✅ Listar tickets por dependencia
    public List<Ticket> listarPorDependencia(Long idDependencia) {
        Dependencia dependencia = dependenciaRepository.findById(idDependencia)
                .orElseThrow(() -> new EntityNotFoundException("Dependencia no encontrada"));
        return ticketRepository.findByDependencia(dependencia);
    }

    // ✅ Listar tickets por estado
    public List<Ticket> listarPorEstado(String estado) {
        try {
            EstadoTicket estadoEnum = EstadoTicket.valueOf(estado.toUpperCase());
            return ticketRepository.findByEstado(estadoEnum);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Estado inválido. Usa: PENDIENTE, VALIDADO, ASIGNADO, EN_PROCESO, FINALIZADO, CERRADO");
        }
    }

    // ✅ Cambiar prioridad (solo roles ADMIN o COORDINADOR)
    public Ticket cambiarPrioridad(Long idTicket, String nuevaPrioridad, String rolUsuario) {
        Ticket ticket = ticketRepository.findById(idTicket)
                .orElseThrow(() -> new RuntimeException("Ticket no encontrado"));

        if (rolUsuario.equalsIgnoreCase("ADMIN") || rolUsuario.equalsIgnoreCase("COORDINADOR")) {
            try {
                Prioridad prioridadEnum = Prioridad.valueOf(nuevaPrioridad.toUpperCase());
                ticket.setPrioridad(prioridadEnum);
                return ticketRepository.save(ticket);
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("Prioridad inválida. Usa: BAJA, MEDIA, ALTA");
            }
        } else {
            throw new RuntimeException("No tiene permisos para cambiar la prioridad");
        }
    }

    // ✅ Eliminar ticket con control de roles
    public void eliminarTicketConRol(Long idTicket, String rolUsuario) {
        if (rolUsuario.equalsIgnoreCase("ADMIN") || rolUsuario.equalsIgnoreCase("COORDINADOR")) {
            if (!ticketRepository.existsById(idTicket)) {
                throw new EntityNotFoundException("El ticket no existe");
            }
            ticketRepository.deleteById(idTicket);
        } else {
            throw new RuntimeException("No tiene permisos para eliminar tickets");
        }
    }
}
