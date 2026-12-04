package com.biblioteca.repository;

import java.util.List;
import java.util.Optional;

import com.biblioteca.model.Identificable;

/**
 * Operaciones comunes de almacenamiento para cualquier entidad.
 *
 * @param <T> tipo de entidad
 */
public interface Repositorio<T extends Identificable> {

    /** Guarda la entidad o la reemplaza si ya existía con el mismo ID. */
    T guardar(T entidad);

    Optional<T> buscarPorId(String id);

    List<T> listarTodos();
}
