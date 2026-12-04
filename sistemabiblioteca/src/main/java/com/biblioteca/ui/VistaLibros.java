package com.biblioteca.ui;

import java.util.List;

import com.biblioteca.model.Libro;
import com.biblioteca.service.LibroService;

/**
 * Pantallas del catálogo de libros.
 */
public class VistaLibros {
    private final Consola consola;
    private final LibroService libroService;

    public VistaLibros(Consola consola, LibroService libroService) {
        this.consola = consola;
        this.libroService = libroService;
    }

    public void agregar() {
        consola.titulo("AGREGAR LIBRO");
        String titulo = consola.leer("Ingrese el título del libro: ");
        String autor = consola.leer("Ingrese el autor del libro: ");
        Libro libro = libroService.agregar(titulo, autor);
        consola.mostrar("Libro agregado: " + libro);
    }

    public void buscarPorId() {
        consola.titulo("BUSCAR LIBRO POR ID");
        Libro libro = libroService.buscarPorId(consola.leer("Ingrese el ID del libro: ").trim());
        consola.mostrar("Libro encontrado: " + libro);
    }

    public void listar() {
        consola.titulo("CATÁLOGO DE LIBROS");
        mostrarLista(libroService.listar(), "No hay libros registrados en el catálogo.");
    }

    public void buscarPorTexto() {
        consola.titulo("BUSCAR LIBROS POR TÍTULO O AUTOR");
        String texto = consola.leer("Ingrese el texto a buscar: ");
        mostrarLista(libroService.buscarPorTexto(texto), "No se encontraron libros que coincidan con: " + texto);
    }

    private void mostrarLista(List<Libro> libros, String mensajeVacio) {
        if (libros.isEmpty()) {
            consola.mostrar(mensajeVacio);
            return;
        }
        libros.forEach(libro -> consola.mostrar("- " + libro));
        consola.mostrar("Total: " + libros.size() + " libro(s)");
    }
}
