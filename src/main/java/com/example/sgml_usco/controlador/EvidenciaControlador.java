package com.example.sgml_usco.controlador;

import com.example.sgml_usco.modelo.Evidencia;
import com.example.sgml_usco.servicio.EvidenciaServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evidencias")
public class EvidenciaControlador {
/*
    private final EvidenciaServicio evidenciaServicio;

    public EvidenciaControlador(EvidenciaServicio evidenciaServicio) {
        this.evidenciaServicio = evidenciaServicio;
    }

    @PostMapping("/crear")
    public ResponseEntity<Evidencia> crear(@RequestBody Evidencia evidencia) {
        return ResponseEntity.ok(evidenciaServicio.crearEvidencia(evidencia));
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Evidencia>> listar() {
        return ResponseEntity.ok(evidenciaServicio.listarEvidencias());
    }

    @GetMapping("/orden/{idOrden}")
    public ResponseEntity<List<Evidencia>> listarPorOrden(@PathVariable Long idOrden) {
        return ResponseEntity.ok(evidenciaServicio.listarEvidenciasPorOrden(idOrden));
    }
    
 */
}
