package com.biblioteca.exceptions;

/** No existe un libro con el ID indicado. */
public class LibroNoEncontradoException extends BibliotecaException {
    private static final long serialVersionUID = 1L;

    public LibroNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
