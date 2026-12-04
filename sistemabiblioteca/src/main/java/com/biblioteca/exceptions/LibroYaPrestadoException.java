package com.biblioteca.exceptions;

/** Se intenta prestar un libro que ya está prestado. */
public class LibroYaPrestadoException extends BibliotecaException {
    private static final long serialVersionUID = 1L;

    public LibroYaPrestadoException(String mensaje) {
        super(mensaje);
    }
}
