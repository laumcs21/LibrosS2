package com.libros.Aplication;

import com.libros.Persistence.Entity.Libro;
import com.libros.Business.LibroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService service;

    public LibroController(LibroService service) {
        this.service = service;
    }

    // Historia 1: búsqueda simple (autor o título)
    @GetMapping("/buscar")
    public List<Libro> buscarPorPalabra(@RequestParam String palabra) {
        return service.buscarPorPalabraClave(palabra);
    }

    // Historia 2: búsqueda avanzada
    @GetMapping("/buscar-avanzado")
    public List<Libro> buscarAvanzado(
            @RequestParam(required = false) String autor,
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String isbn) {
        return service.buscarAvanzado(autor, titulo, isbn);
    }

    // Historia 3: calificar libro
    @PostMapping("/{id}/calificar")
    public ResponseEntity<String> calificarLibro(
            @PathVariable int id,
            @RequestParam int rating) {
        service.calificarLibro(id, rating);
        return ResponseEntity.ok("Libro calificado con " + rating + " estrellas");
    }

    // Historia 4: escribir reseña
    @PostMapping("/{id}/resena")
    public ResponseEntity<String> escribirResena(
            @PathVariable int id,
            @RequestParam String texto) {
        service.escribirResena(id, texto);
        return ResponseEntity.ok("Reseña agregada al libro " + id);
    }
}

