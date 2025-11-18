package com.example.sgml_usco.controlador;

import com.example.sgml_usco.modelo.OrdenTrabajo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenTrabajoControlador {
/*
    private final OrdenTrabajoServicio ordenServicio;

    public OrdenTrabajoControlador(OrdenTrabajoServicio ordenServicio) {
        this.ordenServicio = ordenServicio;
    }

    @PostMapping("/crear")
    public ResponseEntity<OrdenTrabajo> crear(@RequestBody OrdenTrabajo orden) {
        return ResponseEntity.ok(ordenServicio.crearOrden(orden));
    }

    @GetMapping("/listar")
    public ResponseEntity<List<OrdenTrabajo>> listar() {
        return ResponseEntity.ok(ordenServicio.listarOrdenes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrdenTrabajo> obtenerPorId(@PathVariable Long id) {
        return ordenServicio.obtenerOrdenPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/finalizar")
    public ResponseEntity<OrdenTrabajo> finalizar(@PathVariable Long id) {
        return ResponseEntity.ok(ordenServicio.finalizarOrden(id));
    }


 */
}
