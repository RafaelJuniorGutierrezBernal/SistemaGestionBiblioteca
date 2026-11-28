package com.biblioteca.repository;

import java.util.List;
import java.util.Optional;

import com.biblioteca.model.Prestamo;

public interface PrestamoRepository {
    Prestamo guardarPrestamo(Prestamo prestamo);
    List<Prestamo> buscarPorUsuario(String idUsuario);
    Optional<Prestamo> buscarLibroPrestado(String idLibro);

    // HU-01
    Optional<Prestamo> buscarPrestamoActivoPorLibro(String idLibro);

    // HU-05
    List<Prestamo> listarTodos();
}