package com.example.sgml_usco.servicio;

import com.example.sgml_usco.modelo.Reporte;
import com.example.sgml_usco.repositorio.ReporteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReporteServicio {

    private final ReporteRepository reporteRepository;

    public ReporteServicio(ReporteRepository reporteRepository) {
        this.reporteRepository = reporteRepository;
    }

    public Reporte crearReporte(Reporte reporte) {
        return reporteRepository.save(reporte);
    }

    public List<Reporte> listarReportes() {
        return reporteRepository.findAll();
    }

    public Optional<Reporte> obtenerReportePorId(Long id) {
        return reporteRepository.findById(id);
    }
/*
    public List<Reporte> listarReportesPorOrden(Long idOrden) {
        return reporteRepository.findByOrdenTrabajoIdOrden(idOrden);
    }

 */
}
