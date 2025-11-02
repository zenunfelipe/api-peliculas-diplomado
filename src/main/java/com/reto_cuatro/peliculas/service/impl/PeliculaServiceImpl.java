package com.reto_cuatro.peliculas.service.impl;

import com.reto_cuatro.peliculas.exception.ResourceNotFoundException;
import com.reto_cuatro.peliculas.model.Peliculas;
import com.reto_cuatro.peliculas.repository.IPeliculaRepository;
import com.reto_cuatro.peliculas.service.IPeliculaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeliculaServiceImpl implements IPeliculaService {

    private final IPeliculaRepository peliculaRepository;

    PeliculaServiceImpl(IPeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }

    @Override
    public Peliculas createPelicula(Peliculas pelicula) {
        return peliculaRepository.save(pelicula);
    }

    @Override
    public List<Peliculas> getAllPeliculas() {
        return peliculaRepository.findAll();
    }

    @Override
    public Peliculas getPeliculaById(Long id) {
        return peliculaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Película no encontrada con id: " + id));
    }

    @Override
    public Peliculas updatePelicula(Long id, Peliculas peliculaDetails) {
        Peliculas pelicula = getPeliculaById(id);

        pelicula.setTitulo(peliculaDetails.getTitulo());
        pelicula.setAnno(peliculaDetails.getAnno());
        pelicula.setDirector(peliculaDetails.getDirector());
        pelicula.setCalificacion(peliculaDetails.getCalificacion());
        pelicula.setSinopsis(peliculaDetails.getSinopsis());
        pelicula.setGenero(peliculaDetails.getGenero());

        return peliculaRepository.save(pelicula);
    }

    @Override
    public void deletePelicula(Long id) {
        Peliculas pelicula = getPeliculaById(id);
        peliculaRepository.delete(pelicula);
    }
}
