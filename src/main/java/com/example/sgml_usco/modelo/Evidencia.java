package com.example.sgml_usco.modelo;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;


@Entity
public class Evidencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_evidencia")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_orden")
    private OrdenTrabajo ordenTrabajo;

    @Column(name = "tipo")
    private String tipo; // foto, documento, video...

    @Column(name = "url_archivo")
    private String urlArchivo;

    @CreationTimestamp
    @Column(name = "fecha_captura", updatable = false)
    private LocalDateTime fechaCaptura;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subido_por")
    private Usuario subidoPor;

    public Evidencia(){}
}
