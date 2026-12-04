package com.biblioteca.exceptions;

/** Un dato obligatorio llegó vacío o con un formato inválido. */
public class DatoInvalidoException extends BibliotecaException {
    private static final long serialVersionUID = 1L;

    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
