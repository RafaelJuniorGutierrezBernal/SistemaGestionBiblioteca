package com.biblioteca.exceptions;

/**
 * Excepción base de todas las reglas de negocio de la biblioteca.
 * La interfaz de usuario solo necesita capturar este tipo para mostrar el error.
 */
public abstract class BibliotecaException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    protected BibliotecaException(String mensaje) {
        super(mensaje);
    }
}
