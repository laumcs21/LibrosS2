package com.libros.Business;

import com.libros.Persistence.Entity.Libro;
import com.libros.Persistence.Repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository repo;

    public LibroService(LibroRepository repo) {
        this.repo = repo;
    }

    // Historia 1: búsqueda simple (autor o título)
    public List<Libro> buscarPorPalabraClave(String palabra) {
        List<Libro> lista = repo.findAll().stream().filter(libro -> libro.getAutor().toLowerCase().contains(palabra.toLowerCase())
                || libro.getTitulo().toLowerCase().contains(palabra.toLowerCase()))
                .toList();
        System.out.println(lista.toString());
        return lista;
    }

    // Historia 2: búsqueda combinada
    public List<Libro> buscarAvanzado(String autor, String titulo, String isbn) {
        String autorLower  = (autor  == null || autor.isBlank())  ? null : autor.trim().toLowerCase();
        String tituloLower = (titulo == null || titulo.isBlank()) ? null : titulo.trim().toLowerCase();
        String isbnLower   = (isbn   == null || isbn.isBlank())   ? null : isbn.trim().toLowerCase();

        List<Libro> lista = repo.findAll().stream()
                .filter(l -> autorLower  == null || (l.getAutor()  != null && l.getAutor().toLowerCase().contains(autorLower)))
                .filter(l -> tituloLower == null || (l.getTitulo() != null && l.getTitulo().toLowerCase().contains(tituloLower)))
                .filter(l -> isbnLower   == null || (l.getIsbn()   != null && l.getIsbn().toLowerCase().contains(isbnLower)))
                .toList();

        System.out.println(lista.toString());
        return lista;
    }


    // Historia 3: calificar libro
    public void calificarLibro(int libroId, int rating) {
        if (rating < 1 || rating > 5) throw new RuntimeException("Calificación inválida");
        Libro l = repo.findById((long) libroId)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));
        System.out.println("La calificación del libro: "+ l.getTitulo()+ " es:" +rating);
    }

    // Historia 4: escribir reseña
    public void escribirResena(int libroId, String resena) {
        Libro l = repo.findById((long) libroId)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));
        System.out.println("Reseña del libro " + l.getTitulo()+ ":" + resena);
    }
}

