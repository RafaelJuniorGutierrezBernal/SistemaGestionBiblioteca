package com.biblioteca.ui;

import java.util.List;

import com.biblioteca.model.Libro;
import com.biblioteca.model.Prestamo;
import com.biblioteca.service.LibroService;
import com.biblioteca.service.PrestamoService;

/**
 * Pantallas de préstamos y devoluciones.
 */
public class VistaPrestamos {
    private final Consola consola;
    private final PrestamoService prestamoService;
    private final LibroService libroService;

    public VistaPrestamos(Consola consola, PrestamoService prestamoService, LibroService libroService) {
        this.consola = consola;
        this.prestamoService = prestamoService;
        this.libroService = libroService;
    }

    public void prestar() {
        consola.titulo("PRESTAR LIBRO");
        String idLibro = consola.leer("Ingrese el ID del libro: ").trim();
        String idUsuario = consola.leer("Ingrese el ID del usuario: ").trim();
        Prestamo prestamo = prestamoService.prestar(idLibro, idUsuario);
        consola.mostrar("Préstamo realizado: " + prestamo);
    }

    public void devolver() {
        consola.titulo("DEVOLVER LIBRO");
        Prestamo prestamo = prestamoService.devolver(consola.leer("Ingrese el ID del libro: ").trim());
        consola.mostrar("Devolución registrada: " + prestamo);
    }

    public void consultarPorUsuario() {
        consola.titulo("CONSULTAR PRÉSTAMOS POR USUARIO");
        List<Prestamo> prestamos = prestamoService.buscarPorUsuario(consola.leer("Ingrese el ID del usuario: ").trim());
        if (prestamos.isEmpty()) {
            consola.mostrar("El usuario no tiene préstamos registrados.");
            return;
        }
        for (Prestamo prestamo : prestamos) {
            Libro libro = libroService.buscarPorId(prestamo.getIdLibro());
            consola.mostrar("- " + libro.getTitulo() + " de " + libro.getAutor() + " | " + prestamo);
        }
    }
}
