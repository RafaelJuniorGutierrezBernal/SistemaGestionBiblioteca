package com.biblioteca.exceptions;

public class BibliotecaException {
    public static class LibroNoEncontradoException extends RuntimeException {
        public LibroNoEncontradoException(String mensaje) {
            super(mensaje);
        }
    }

    public static class UsuarioNoEncontradoException extends IllegalArgumentException {
        public UsuarioNoEncontradoException(String mensaje) {
            super(mensaje);
        }
    }

    public static class LibroYaPrestadoException extends RuntimeException {
        public LibroYaPrestadoException(String mensaje) {
            super(mensaje);
        }
    }

    // HU-01: se intenta devolver un libro que no está prestado
    public static class LibroNoPrestadoException extends RuntimeException {
        public LibroNoPrestadoException(String mensaje) {
            super(mensaje);
        }
    }
    // HU-03 y HU-04: datos obligatorios vacíos o inválidos
    public static class DatoInvalidoException extends IllegalArgumentException {
        public DatoInvalidoException(String mensaje) {
            super(mensaje);
        }
    }

}