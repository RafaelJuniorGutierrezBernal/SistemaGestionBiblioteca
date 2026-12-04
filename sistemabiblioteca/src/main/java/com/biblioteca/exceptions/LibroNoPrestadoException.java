package com.biblioteca.exceptions;

/** Se intenta devolver un libro que no está prestado. */
public class LibroNoPrestadoException extends BibliotecaException {
    private static final long serialVersionUID = 1L;

    public LibroNoPrestadoException(String mensaje) {
        super(mensaje);
    }
}
