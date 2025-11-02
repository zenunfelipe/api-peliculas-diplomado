package com.reto_cuatro.peliculas.repository;

import com.reto_cuatro.peliculas.model.Peliculas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPeliculaRepository extends JpaRepository<Peliculas, Long> {
}

