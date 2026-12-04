package com.biblioteca.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.biblioteca.exceptions.DatoInvalidoException;
import com.biblioteca.exceptions.UsuarioNoEncontradoException;
import com.biblioteca.model.Usuario;
import com.biblioteca.repository.impl.UsuarioRepositoryImpl;

class UsuarioServiceTest {

    private UsuarioService usuarioService;

    @BeforeEach
    void setUp() {
        usuarioService = new UsuarioService(new UsuarioRepositoryImpl());
    }

    @Test
    void registrar_NombreValido_GuardaElUsuario() {
        Usuario usuario = usuarioService.registrar(" Ana Pérez ");

        assertEquals("U-001", usuario.getId());
        assertEquals("Ana Pérez", usuario.getNombre());
        assertEquals(1, usuarioService.contar());
    }

    @Test
    void registrar_NombreVacio_LanzaExcepcionYNoGuarda() {
        assertThrows(DatoInvalidoException.class, () -> usuarioService.registrar(""));
        assertEquals(0, usuarioService.contar());
    }

    @Test
    void buscarPorId_UsuarioNoExistente_LanzaExcepcion() {
        assertThrows(UsuarioNoEncontradoException.class, () -> usuarioService.buscarPorId("U-404"));
    }
}
