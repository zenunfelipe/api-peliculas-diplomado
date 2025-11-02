package com.reto_cuatro.peliculas.service;

import com.reto_cuatro.peliculas.model.Peliculas;

import java.util.List;

public interface IPeliculaService {

    Peliculas createPelicula(Peliculas pelicula);

    List<Peliculas> getAllPeliculas();

    Peliculas getPeliculaById(Long id);

    Peliculas updatePelicula(Long id, Peliculas pelicula);

    void deletePelicula(Long id);
}

