package com.biblioteca.service;

import java.util.Comparator;
import java.util.List;

import com.biblioteca.exceptions.LibroNoEncontradoException;
import com.biblioteca.model.Libro;
import com.biblioteca.repository.LibroRepository;

/**
 * Casos de uso del catálogo de libros (HU-02, HU-03, HU-04).
 */
public class LibroService {
    private final LibroRepository libroRepository;
    private final GeneradorIds ids = new GeneradorIds("L");

    public LibroService(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public Libro agregar(String titulo, String autor) {
        String tituloLimpio = Validaciones.obligatorio(titulo, "El título del libro es obligatorio.");
        String autorLimpio = Validaciones.obligatorio(autor, "El autor del libro es obligatorio.");
        return libroRepository.guardar(new Libro(ids.siguiente(), tituloLimpio, autorLimpio));
    }

    public Libro buscarPorId(String id) {
        return libroRepository.buscarPorId(id)
                .orElseThrow(() -> new LibroNoEncontradoException("Libro no encontrado con ID: " + id));
    }

    /** Catálogo completo ordenado por título. */
    public List<Libro> listar() {
        return libroRepository.listarTodos().stream()
                .sorted(Comparator.comparing(Libro::getTitulo, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    /** Libros cuyo título o autor contienen el texto, sin distinguir mayúsculas. */
    public List<Libro> buscarPorTexto(String texto) {
        String criterio = Validaciones.obligatorio(texto, "Debe ingresar un texto para buscar.").toLowerCase();
        return listar().stream()
                .filter(libro -> libro.coincideCon(criterio))
                .toList();
    }

    public void actualizar(Libro libro) {
        libroRepository.guardar(libro);
    }
}
