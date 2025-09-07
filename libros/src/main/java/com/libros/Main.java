package com.libros;

import com.libros.Persistence.Entity.Libro;

public class Main {
    public static void main(String[] args) {
        Libro libro = new Libro();
        libro.setTitulo("Cien años de soledad");
        libro.setAutor("Gabriel García Márquez");

        System.out.println(libro.getTitulo());
        System.out.println(libro.getAutor());
    }
}
