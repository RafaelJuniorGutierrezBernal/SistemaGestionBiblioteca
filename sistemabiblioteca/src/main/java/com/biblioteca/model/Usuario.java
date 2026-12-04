package com.biblioteca.model;

/**
 * Usuario registrado en la biblioteca.
 */
public class Usuario implements Identificable {
    private final String id;
    private final String nombre;

    public Usuario(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    @Override
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre + " | ID: " + id;
    }
}
