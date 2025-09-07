package com.libros;

import com.libros.Business.LibroService;
import com.libros.Persistence.Entity.Libro;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibrosApplication implements CommandLineRunner {

	private final LibroService libroService;

	// Spring inyecta LibroService automáticamente
	public LibrosApplication(LibroService libroService) {
		this.libroService = libroService;
	}

	public static void main(String[] args) {
		SpringApplication.run(LibrosApplication.class, args);
	}

	@Override
	public void run(String... args) {

		libroService.buscarPorPalabraClave("de");
		libroService.buscarAvanzado("gabriel", null, null);
		libroService.calificarLibro(2,4);
		libroService.escribirResena(1, "buen libro");
	}
}

