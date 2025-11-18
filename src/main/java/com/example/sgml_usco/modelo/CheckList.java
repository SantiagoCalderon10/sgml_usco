package com.example.sgml_usco.modelo;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class CheckList {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_checklist")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_orden")
    private OrdenTrabajo ordenTrabajo;

    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "completado")
    private Boolean completado = Boolean.FALSE;
}
