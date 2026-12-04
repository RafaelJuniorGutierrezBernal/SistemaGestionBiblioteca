package com.biblioteca.model;

import java.time.LocalDate;

import com.biblioteca.exceptions.LibroNoPrestadoException;

/**
 * Préstamo de un libro a un usuario. Está activo mientras no tenga fecha de devolución.
 */
public class Prestamo implements Identificable {
    private final String id;
    private final String idLibro;
    private final String idUsuario;
    private final LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo(String id, String idLibro, String idUsuario, LocalDate fechaPrestamo) {
        this.id = id;
        this.idLibro = idLibro;
        this.idUsuario = idUsuario;
        this.fechaPrestamo = fechaPrestamo;
    }

    /** Cierra el préstamo; falla si ya había sido devuelto. */
    public void registrarDevolucion(LocalDate fecha) {
        if (!isActivo()) {
            throw new LibroNoPrestadoException("El préstamo " + id + " ya fue devuelto.");
        }
        this.fechaDevolucion = fecha;
    }

    public boolean isActivo() {
        return fechaDevolucion == null;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getIdLibro() {
        return idLibro;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    @Override
    public String toString() {
        return "Préstamo " + id + " | prestado el " + fechaPrestamo
                + " | devuelto: " + (isActivo() ? "pendiente" : fechaDevolucion);
    }
}
