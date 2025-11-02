package com.reto_cuatro.peliculas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "peliculas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Peliculas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", nullable = false)
    private String titulo;

    @Column(name = "anno")
    private String anno;

    @Column(name = "director")
    private String director;

    @Column(name = "calificacion")
    private String calificacion;

    @Column(name = "sinopsis", length = 1000)
    private String sinopsis;

    @Column(name = "genero")
    private String genero;
}
