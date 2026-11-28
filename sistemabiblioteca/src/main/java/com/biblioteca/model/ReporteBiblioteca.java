package com.biblioteca.model;

/**
 * HU-05: resumen del estado general de la biblioteca.
 */
public class ReporteBiblioteca {
    private final int totalLibros;
    private final int librosPrestados;
    private final int totalUsuarios;
    private final int prestamosActivos;

    public ReporteBiblioteca(int totalLibros, int librosPrestados, int totalUsuarios, int prestamosActivos) {
        this.totalLibros = totalLibros;
        this.librosPrestados = librosPrestados;
        this.totalUsuarios = totalUsuarios;
        this.prestamosActivos = prestamosActivos;
    }

    public int getTotalLibros() {
        return totalLibros;
    }

    public int getLibrosPrestados() {
        return librosPrestados;
    }

    public int getLibrosDisponibles() {
        return totalLibros - librosPrestados;
    }

    public int getTotalUsuarios() {
        return totalUsuarios;
    }

    public int getPrestamosActivos() {
        return prestamosActivos;
    }

    @Override
    public String toString() {
        return "Total de libros: " + totalLibros +
                "\nLibros prestados: " + librosPrestados +
                "\nLibros disponibles: " + getLibrosDisponibles() +
                "\nUsuarios registrados: " + totalUsuarios +
                "\nPréstamos activos: " + prestamosActivos;
    }
}
