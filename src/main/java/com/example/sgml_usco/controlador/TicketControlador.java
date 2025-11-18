package com.example.sgml_usco.controlador;

import com.example.sgml_usco.modelo.EstadoTicket;
import com.example.sgml_usco.modelo.Ticket;
import com.example.sgml_usco.modelo.Usuario;
import com.example.sgml_usco.repositorio.TicketRepository;
import com.example.sgml_usco.repositorio.UsuarioRepository;
import com.example.sgml_usco.servicio.TicketServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketControlador {


    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TicketRepository ticketRepository;
    @Autowired
    private TicketServicio ticketServicio;


    // 🔹 Crear un nuevo ticket
    @PostMapping("/crear")
    public ResponseEntity<Ticket> crearTicket(@RequestBody Ticket ticket) {
        ticket.setEstado(EstadoTicket.PENDIENTE);
        Ticket nuevoTicket = ticketRepository.save(ticket);
        return ResponseEntity.ok(nuevoTicket);
    }

    // 🔹 Listar todos los tickets
    @GetMapping("/listar")
    public ResponseEntity<List<Ticket>> listarTickets() {
        return ResponseEntity.ok(ticketRepository.findAll());
    }
    // 🔹 Obtener un ticket por ID
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> obtenerTicketPorId(@PathVariable Long id) {
        return ticketRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 Asignar ticket a un usuario
    @PutMapping("/{idTicket}/asignar/{idUsuario}")
    public ResponseEntity<Ticket> asignarTicket(@PathVariable Long idTicket, @PathVariable Long idUsuario) {
        Ticket ticket = ticketRepository.findById(idTicket)
                .orElseThrow(() -> new RuntimeException("Ticket no encontrado"));

        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        ticket.setAsignadoA(usuario);
        ticket.setEstado(EstadoTicket.ASIGNADO);

        Ticket actualizado = ticketRepository.save(ticket);
        return ResponseEntity.ok(actualizado);
    }
    @PutMapping("/{idTicket}/estado")
    public ResponseEntity<Ticket> cambiarEstado(
            @PathVariable Long idTicket,
            @RequestBody Ticket request) throws Exception {

        EstadoTicket nuevoEstado = EstadoTicket.valueOf(request.getEstado().name().toUpperCase());
        Ticket actualizado = ticketServicio.cambiarEstado(idTicket, nuevoEstado);
        return ResponseEntity.ok(actualizado);
    }
    // 🔹 Cambiar prioridad (solo roles ADMIN o COORDINADOR)
    @PutMapping("/{idTicket}/prioridad")
    public ResponseEntity<Ticket> cambiarPrioridad(
            @PathVariable Long idTicket,
            @RequestParam String nuevaPrioridad,
            @RequestParam String rolUsuario) {

        if (!rolUsuario.equalsIgnoreCase("ADMIN") && !rolUsuario.equalsIgnoreCase("COORDINADOR")) {
            throw new RuntimeException("No tienes permisos para cambiar la prioridad");
        }

        Ticket ticket = ticketRepository.findById(idTicket)
                .orElseThrow(() -> new RuntimeException("Ticket no encontrado"));

        ticket.setPrioridad(nuevaPrioridad);
        Ticket actualizado = ticketRepository.save(ticket);
        return ResponseEntity.ok(actualizado);
    }

    // 🔹 Eliminar ticket (solo ADMIN o COORDINADOR)
    @DeleteMapping("/{idTicket}")
    public ResponseEntity<Void> eliminarTicket(@PathVariable Long idTicket, @RequestParam String rolUsuario) {
        if (!rolUsuario.equalsIgnoreCase("ADMIN") && !rolUsuario.equalsIgnoreCase("COORDINADOR")) {
            throw new RuntimeException("No tienes permisos para eliminar tickets");
        }

        if (!ticketRepository.existsById(idTicket)) {
            throw new RuntimeException("Ticket no encontrado");
        }

        ticketRepository.deleteById(idTicket);
        return ResponseEntity.noContent().build();
    }
}
