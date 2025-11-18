package com.example.sgml_usco.controlador;

import com.example.sgml_usco.modelo.Reporte;
import com.example.sgml_usco.servicio.ReporteServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reportes")
public class ReporteControlador {

    private final ReporteServicio reporteServicio;

    public ReporteControlador(ReporteServicio reporteServicio) {
        this.reporteServicio = reporteServicio;
    }

    @PostMapping("/crear")
    public ResponseEntity<Reporte> crear(@RequestBody Reporte reporte) {
        return ResponseEntity.ok(reporteServicio.crearReporte(reporte));
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Reporte>> listar() {
        return ResponseEntity.ok(reporteServicio.listarReportes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reporte> obtenerPorId(@PathVariable Long id) {
        return reporteServicio.obtenerReportePorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
/*
    @GetMapping("/orden/{idOrden}")
    public ResponseEntity<List<Reporte>> listarPorOrden(@PathVariable Long idOrden) {
        return ResponseEntity.ok(reporteServicio.listarReportesPorOrden(idOrden));
    }

 */
}
