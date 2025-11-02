package com.reto_cuatro.peliculas.controller;

import com.reto_cuatro.peliculas.dto.ApiResponse;
import com.reto_cuatro.peliculas.model.Peliculas;
import com.reto_cuatro.peliculas.service.IPeliculaService;
import com.reto_cuatro.peliculas.util.Message;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/peliculas")
public class PeliculasController {

    private final IPeliculaService peliculaService;

    public PeliculasController(IPeliculaService peliculaService) {
        this.peliculaService = peliculaService;
    }

    @GetMapping("/health")
    public ResponseEntity<ApiResponse<Void>> healthCheck() {
        return ResponseEntity.ok(ApiResponse.success(null, "Health check exitoso."));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Peliculas>> createPelicula(@RequestBody Peliculas pelicula) {
        Peliculas nuevaPelicula = peliculaService.createPelicula(pelicula);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(nuevaPelicula, Message.PELICULA_CREATED));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Peliculas>>> getAllPeliculas() {
        List<Peliculas> peliculas = peliculaService.getAllPeliculas();
        return ResponseEntity.ok(ApiResponse.success(peliculas, Message.PELICULAS_FOUND));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Peliculas>> getPeliculaById(@PathVariable Long id) {
        Peliculas pelicula = peliculaService.getPeliculaById(id);
        return ResponseEntity.ok(ApiResponse.success(pelicula, Message.PELICULA_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Peliculas>> updatePelicula(
            @PathVariable Long id,
            @RequestBody Peliculas peliculaDetails) {
        Peliculas peliculaActualizada = peliculaService.updatePelicula(id, peliculaDetails);
        return ResponseEntity.ok(ApiResponse.success(peliculaActualizada, Message.PELICULA_UPDATED));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePelicula(@PathVariable Long id) {
        peliculaService.deletePelicula(id);
        return ResponseEntity.ok(ApiResponse.success(null, Message.PELICULA_DELETED));
    }
}
