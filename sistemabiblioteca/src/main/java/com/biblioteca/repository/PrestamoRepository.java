package com.biblioteca.repository;

import java.util.List;
import java.util.Optional;

import com.biblioteca.model.Prestamo;

public interface PrestamoRepository extends Repositorio<Prestamo> {

    List<Prestamo> buscarPorUsuario(String idUsuario);

    Optional<Prestamo> buscarActivoPorLibro(String idLibro);
}
