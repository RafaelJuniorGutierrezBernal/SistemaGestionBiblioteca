package com.biblioteca.service;

import com.biblioteca.exceptions.DatoInvalidoException;

/**
 * Reglas de validación de datos de entrada reutilizadas por los servicios.
 */
public final class Validaciones {

    private Validaciones() {
    }

    /** Devuelve el valor sin espacios sobrantes o lanza excepción si está vacío. */
    public static String obligatorio(String valor, String mensaje) {
        if (valor == null || valor.isBlank()) {
            throw new DatoInvalidoException(mensaje);
        }
        return valor.trim();
    }
}
