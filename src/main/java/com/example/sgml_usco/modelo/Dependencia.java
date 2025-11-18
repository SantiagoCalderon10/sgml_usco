package com.example.sgml_usco.modelo;

import jakarta.persistence.*;

import java.util.*;


@Entity
public class Dependencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_dependencia")
    private Long id;

    @Column(name = "nombre_dependencia", nullable = false, unique = true)
    private String nombre;

    @Column(name = "bloque")
    private String bloque;

    @Column(name = "piso")
    private String piso;

    @OneToMany(mappedBy = "dependencia", fetch = FetchType.LAZY)
    private List<Ticket> tickets;
}
