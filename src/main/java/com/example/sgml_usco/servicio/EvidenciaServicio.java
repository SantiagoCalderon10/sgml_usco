package com.example.sgml_usco.servicio;

import com.example.sgml_usco.modelo.Evidencia;
import com.example.sgml_usco.repositorio.EvidenciaRepository;
import com.example.sgml_usco.repositorio.OrdenTrabajoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvidenciaServicio {

    private final EvidenciaRepository evidenciaRepository;

    private final OrdenTrabajoRepository ordenTrabajoRepository;

    public EvidenciaServicio(EvidenciaRepository evidenciaRepository, OrdenTrabajoRepository ordenTrabajoRepository) {
        this.evidenciaRepository = evidenciaRepository;
        this.ordenTrabajoRepository = ordenTrabajoRepository;
    }

    public Evidencia crearEvidencia(Evidencia evidencia) {
        return evidenciaRepository.save(evidencia);
    }

    public List<Evidencia> listarEvidencias() {
        return evidenciaRepository.findAll();
    }


}
