package com.biblioteca.repository.impl;

import java.util.List;
import java.util.Optional;

import com.biblioteca.model.Prestamo;
import com.biblioteca.repository.PrestamoRepository;

public class PrestamoRepositoryImpl extends RepositorioEnMemoria<Prestamo> implements PrestamoRepository {

    @Override
    public List<Prestamo> buscarPorUsuario(String idUsuario) {
        return listarTodos().stream()
                .filter(prestamo -> prestamo.getIdUsuario().equals(idUsuario))
                .toList();
    }

    @Override
    public Optional<Prestamo> buscarActivoPorLibro(String idLibro) {
        return listarTodos().stream()
                .filter(prestamo -> prestamo.getIdLibro().equals(idLibro) && prestamo.isActivo())
                .findFirst();
    }
}
