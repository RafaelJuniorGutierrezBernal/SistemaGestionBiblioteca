package com.biblioteca.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.biblioteca.model.ReporteBiblioteca;
import com.biblioteca.repository.impl.LibroRepositoryImpl;
import com.biblioteca.repository.impl.PrestamoRepositoryImpl;
import com.biblioteca.repository.impl.UsuarioRepositoryImpl;

class ReporteServiceTest {

    @Test
    void generar_CalculaTotalesDeLaBiblioteca() {
        LibroService libros = new LibroService(new LibroRepositoryImpl());
        UsuarioService usuarios = new UsuarioService(new UsuarioRepositoryImpl());
        PrestamoService prestamos = new PrestamoService(new PrestamoRepositoryImpl(), libros, usuarios);
        ReporteService reporteService = new ReporteService(libros, usuarios, prestamos);

        String l1 = libros.agregar("Rayuela", "Julio Cortázar").getId();
        String l2 = libros.agregar("El túnel", "Ernesto Sabato").getId();
        libros.agregar("Ficciones", "Jorge Luis Borges");
        String u1 = usuarios.registrar("Ana").getId();
        usuarios.registrar("Luis");
        prestamos.prestar(l1, u1);
        prestamos.prestar(l2, u1);
        prestamos.devolver(l2);

        ReporteBiblioteca reporte = reporteService.generar();

        assertEquals(3, reporte.getTotalLibros());
        assertEquals(1, reporte.getLibrosPrestados());
        assertEquals(2, reporte.getLibrosDisponibles());
        assertEquals(2, reporte.getTotalUsuarios());
        assertEquals(1, reporte.getPrestamosActivos());
    }
}
