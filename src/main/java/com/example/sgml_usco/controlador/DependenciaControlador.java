package com.example.sgml_usco.controlador;

import com.example.sgml_usco.modelo.Dependencia;
import com.example.sgml_usco.servicio.DependenciaServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dependencias")
public class DependenciaControlador {

    private final DependenciaServicio dependenciaServicio;

    public DependenciaControlador(DependenciaServicio dependenciaServicio) {
        this.dependenciaServicio = dependenciaServicio;
    }

    @PostMapping("/crear")
    public ResponseEntity<Dependencia> crear(@RequestBody Dependencia dependencia) {
        return ResponseEntity.ok(dependenciaServicio.crearDependencia(dependencia));
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Dependencia>> listar() {
        return ResponseEntity.ok(dependenciaServicio.listarDependencias());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dependencia> obtenerPorId(@PathVariable Long id) {
        return dependenciaServicio.obtenerDependenciaPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        dependenciaServicio.eliminarDependencia(id);
        return ResponseEntity.noContent().build();
    }
}
