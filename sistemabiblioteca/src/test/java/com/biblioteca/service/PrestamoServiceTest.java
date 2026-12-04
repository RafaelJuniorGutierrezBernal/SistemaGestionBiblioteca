package com.biblioteca.service;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.biblioteca.exceptions.LibroNoEncontradoException;
import com.biblioteca.exceptions.LibroNoPrestadoException;
import com.biblioteca.exceptions.LibroYaPrestadoException;
import com.biblioteca.exceptions.UsuarioNoEncontradoException;
import com.biblioteca.model.Prestamo;
import com.biblioteca.repository.impl.LibroRepositoryImpl;
import com.biblioteca.repository.impl.PrestamoRepositoryImpl;
import com.biblioteca.repository.impl.UsuarioRepositoryImpl;

class PrestamoServiceTest {

    private static final LocalDate HOY = LocalDate.of(2026, 3, 15);

    private LibroService libroService;
    private PrestamoService prestamoService;
    private String idLibro;
    private String idUsuario;

    @BeforeEach
    void setUp() {
        libroService = new LibroService(new LibroRepositoryImpl());
        UsuarioService usuarioService = new UsuarioService(new UsuarioRepositoryImpl());
        Clock relojFijo = Clock.fixed(HOY.atStartOfDay(ZoneId.systemDefault()).toInstant(), ZoneId.systemDefault());
        prestamoService = new PrestamoService(new PrestamoRepositoryImpl(), libroService, usuarioService, relojFijo);

        idLibro = libroService.agregar("Rayuela", "Julio Cortázar").getId();
        idUsuario = usuarioService.registrar("Ana Pérez").getId();
    }

    @Test
    void prestar_LibroYUsuarioExistentes_RegistraPrestamoYMarcaLibro() {
        Prestamo prestamo = prestamoService.prestar(idLibro, idUsuario);

        assertEquals("P-001", prestamo.getId());
        assertEquals(HOY, prestamo.getFechaPrestamo());
        assertTrue(prestamo.isActivo());
        assertTrue(libroService.buscarPorId(idLibro).isPrestado());
    }

    @Test
    void prestar_LibroNoExistente_LanzaExcepcion() {
        assertThrows(LibroNoEncontradoException.class, () -> prestamoService.prestar("L-999", idUsuario));
    }

    @Test
    void prestar_UsuarioNoExistente_LanzaExcepcionYNoMarcaLibro() {
        assertThrows(UsuarioNoEncontradoException.class, () -> prestamoService.prestar(idLibro, "U-999"));
        assertFalse(libroService.buscarPorId(idLibro).isPrestado());
    }

    @Test
    void prestar_LibroYaPrestado_LanzaExcepcion() {
        prestamoService.prestar(idLibro, idUsuario);

        assertThrows(LibroYaPrestadoException.class, () -> prestamoService.prestar(idLibro, idUsuario));
        assertEquals(1, prestamoService.contarActivos());
    }

    @Test
    void devolver_LibroPrestado_CierraPrestamoYLiberaLibro() {
        prestamoService.prestar(idLibro, idUsuario);

        Prestamo prestamo = prestamoService.devolver(idLibro);

        assertFalse(prestamo.isActivo());
        assertEquals(HOY, prestamo.getFechaDevolucion());
        assertFalse(libroService.buscarPorId(idLibro).isPrestado());
        assertEquals(0, prestamoService.contarActivos());
    }

    @Test
    void devolver_LibroNoPrestado_LanzaExcepcion() {
        assertThrows(LibroNoPrestadoException.class, () -> prestamoService.devolver(idLibro));
    }

    @Test
    void devolver_LibroNoExistente_LanzaExcepcion() {
        assertThrows(LibroNoEncontradoException.class, () -> prestamoService.devolver("L-999"));
    }

    @Test
    void prestar_DespuesDeDevolver_PermiteNuevoPrestamo() {
        prestamoService.prestar(idLibro, idUsuario);
        prestamoService.devolver(idLibro);

        Prestamo segundo = prestamoService.prestar(idLibro, idUsuario);

        assertTrue(segundo.isActivo());
        assertEquals(2, prestamoService.buscarPorUsuario(idUsuario).size());
    }

    @Test
    void buscarPorUsuario_UsuarioExistente_RetornaSusPrestamos() {
        prestamoService.prestar(idLibro, idUsuario);

        List<Prestamo> prestamos = prestamoService.buscarPorUsuario(idUsuario);

        assertEquals(1, prestamos.size());
        assertEquals(idLibro, prestamos.get(0).getIdLibro());
    }

    @Test
    void buscarPorUsuario_UsuarioNoExistente_LanzaExcepcion() {
        assertThrows(UsuarioNoEncontradoException.class, () -> prestamoService.buscarPorUsuario("U-999"));
    }
}
