package com.biblioteca.service;

import java.util.List;

import com.biblioteca.model.Libro;
import com.biblioteca.model.ReporteBiblioteca;

/**
 * HU-05: resumen del estado general de la biblioteca.
 */
public class ReporteService {
    private final LibroService libroService;
    private final UsuarioService usuarioService;
    private final PrestamoService prestamoService;

    public ReporteService(LibroService libroService, UsuarioService usuarioService,
                          PrestamoService prestamoService) {
        this.libroService = libroService;
        this.usuarioService = usuarioService;
        this.prestamoService = prestamoService;
    }

    public ReporteBiblioteca generar() {
        List<Libro> libros = libroService.listar();
        int prestados = (int) libros.stream().filter(Libro::isPrestado).count();
        return new ReporteBiblioteca(libros.size(), prestados, usuarioService.contar(),
                (int) prestamoService.contarActivos());
    }
}
