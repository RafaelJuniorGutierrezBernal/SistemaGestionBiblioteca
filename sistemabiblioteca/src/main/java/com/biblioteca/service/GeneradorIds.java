package com.biblioteca.service;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Genera IDs cortos y legibles (L-001, U-001, P-001) en lugar de UUID,
 * para que el usuario pueda escribirlos fácilmente en la consola.
 */
public class GeneradorIds {
    private final String prefijo;
    private final AtomicInteger contador = new AtomicInteger();

    public GeneradorIds(String prefijo) {
        this.prefijo = prefijo;
    }

    public String siguiente() {
        return String.format("%s-%03d", prefijo, contador.incrementAndGet());
    }
}
