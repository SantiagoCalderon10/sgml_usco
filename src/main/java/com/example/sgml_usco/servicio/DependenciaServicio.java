package com.example.sgml_usco.servicio;

import com.example.sgml_usco.modelo.Dependencia;
import com.example.sgml_usco.repositorio.DependenciaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DependenciaServicio {

    private final DependenciaRepository dependenciaRepository;

    public DependenciaServicio(DependenciaRepository dependenciaRepository) {
        this.dependenciaRepository = dependenciaRepository;
    }

    public Dependencia crearDependencia(Dependencia dependencia) {
        return dependenciaRepository.save(dependencia);
    }

    public List<Dependencia> listarDependencias() {
        return dependenciaRepository.findAll();
    }

    public Optional<Dependencia> obtenerDependenciaPorId(Long id) {
        return dependenciaRepository.findById(id);
    }

    public void eliminarDependencia(Long id) {
        dependenciaRepository.deleteById(id);
    }
}
