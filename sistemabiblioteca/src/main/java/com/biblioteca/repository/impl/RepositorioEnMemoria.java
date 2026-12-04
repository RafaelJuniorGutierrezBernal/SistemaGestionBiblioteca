package com.biblioteca.repository.impl;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.biblioteca.model.Identificable;
import com.biblioteca.repository.Repositorio;

/**
 * Implementación en memoria compartida por todos los repositorios.
 * Antes cada repositorio repetía este mismo código.
 */
public abstract class RepositorioEnMemoria<T extends Identificable> implements Repositorio<T> {
    private final Map<String, T> datos = new LinkedHashMap<>();

    @Override
    public T guardar(T entidad) {
        datos.put(entidad.getId(), entidad);
        return entidad;
    }

    @Override
    public Optional<T> buscarPorId(String id) {
        return Optional.ofNullable(datos.get(id));
    }

    @Override
    public List<T> listarTodos() {
        return new ArrayList<>(datos.values());
    }
}
