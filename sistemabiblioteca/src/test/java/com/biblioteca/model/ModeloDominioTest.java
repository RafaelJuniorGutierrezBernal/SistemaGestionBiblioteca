package com.biblioteca.model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.biblioteca.exceptions.LibroNoPrestadoException;
import com.biblioteca.exceptions.LibroYaPrestadoException;

class ModeloDominioTest {

    @Test
    void marcarComoPrestado_DosVeces_LanzaExcepcion() {
        Libro libro = new Libro("L-001", "Rayuela", "Julio Cortázar");
        libro.marcarComoPrestado();

        assertThrows(LibroYaPrestadoException.class, libro::marcarComoPrestado);
    }

    @Test
    void marcarComoDisponible_SinEstarPrestado_LanzaExcepcion() {
        Libro libro = new Libro("L-001", "Rayuela", "Julio Cortázar");

        assertThrows(LibroNoPrestadoException.class, libro::marcarComoDisponible);
    }

    @Test
    void registrarDevolucion_PrestamoYaDevuelto_LanzaExcepcion() {
        Prestamo prestamo = new Prestamo("P-001", "L-001", "U-001", LocalDate.of(2026, 3, 1));
        prestamo.registrarDevolucion(LocalDate.of(2026, 3, 5));

        assertThrows(LibroNoPrestadoException.class,
                () -> prestamo.registrarDevolucion(LocalDate.of(2026, 3, 6)));
    }
}
