package com.example.sgml_usco.modelo;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Reporte {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reporte")
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_orden")
    private OrdenTrabajo ordenTrabajo;

    @Column(name = "fecha_inicio")
    private LocalDateTime fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDateTime fechaFin;

    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
}
