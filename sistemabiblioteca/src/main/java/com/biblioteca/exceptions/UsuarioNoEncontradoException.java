package com.biblioteca.exceptions;

/** No existe un usuario con el ID indicado. */
public class UsuarioNoEncontradoException extends BibliotecaException {
    private static final long serialVersionUID = 1L;

    public UsuarioNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
