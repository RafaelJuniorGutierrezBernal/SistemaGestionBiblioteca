package com.biblioteca.model;

import com.biblioteca.exceptions.LibroNoPrestadoException;
import com.biblioteca.exceptions.LibroYaPrestadoException;

/**
 * Libro del catálogo. El propio libro controla sus cambios de estado,
 * así ninguna otra clase puede dejarlo en un estado inconsistente.
 */
public class Libro implements Identificable {
    private final String id;
    private final String titulo;
    private final String autor;
    private boolean prestado;

    public Libro(String id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.prestado = false;
    }

    /** Marca el libro como prestado; falla si ya lo estaba. */
    public void marcarComoPrestado() {
        if (prestado) {
            throw new LibroYaPrestadoException("El libro \"" + titulo + "\" ya está prestado.");
        }
        prestado = true;
    }

    /** Marca el libro como disponible; falla si no estaba prestado. */
    public void marcarComoDisponible() {
        if (!prestado) {
            throw new LibroNoPrestadoException("El libro \"" + titulo + "\" no está prestado.");
        }
        prestado = false;
    }

    /** Indica si el título o el autor contienen el texto, sin distinguir mayúsculas. */
    public boolean coincideCon(String textoEnMinusculas) {
        return titulo.toLowerCase().contains(textoEnMinusculas)
                || autor.toLowerCase().contains(textoEnMinusculas);
    }

    @Override
    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public boolean isPrestado() {
        return prestado;
    }

    public String getEstado() {
        return prestado ? "Prestado" : "Disponible";
    }

    @Override
    public String toString() {
        return titulo + " | " + autor + " | " + getEstado() + " | ID: " + id;
    }
}
