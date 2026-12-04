package com.biblioteca.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.biblioteca.exceptions.DatoInvalidoException;
import com.biblioteca.exceptions.LibroNoEncontradoException;
import com.biblioteca.model.Libro;
import com.biblioteca.repository.impl.LibroRepositoryImpl;

class LibroServiceTest {

    private LibroService libroService;

    @BeforeEach
    void setUp() {
        libroService = new LibroService(new LibroRepositoryImpl());
    }

    @Test
    void agregar_DatosValidos_GuardaElLibroConIdLegible() {
        Libro libro = libroService.agregar("  Cien años de soledad ", " Gabriel García Márquez ");

        assertEquals("L-001", libro.getId());
        assertEquals("Cien años de soledad", libro.getTitulo());
        assertEquals("Gabriel García Márquez", libro.getAutor());
        assertFalse(libro.isPrestado());
        assertSame(libro, libroService.buscarPorId("L-001"));
    }

    @Test
    void agregar_TituloVacio_LanzaExcepcionYNoGuarda() {
        assertThrows(DatoInvalidoException.class, () -> libroService.agregar("   ", "Autor"));
        assertTrue(libroService.listar().isEmpty());
    }

    @Test
    void agregar_AutorNulo_LanzaExcepcionYNoGuarda() {
        assertThrows(DatoInvalidoException.class, () -> libroService.agregar("Título", null));
        assertTrue(libroService.listar().isEmpty());
    }

    @Test
    void buscarPorId_LibroNoExistente_LanzaExcepcion() {
        LibroNoEncontradoException e = assertThrows(LibroNoEncontradoException.class,
                () -> libroService.buscarPorId("L-999"));
        assertTrue(e.getMessage().contains("L-999"));
    }

    @Test
    void listar_RetornaLibrosOrdenadosPorTitulo() {
        libroService.agregar("Rayuela", "Julio Cortázar");
        libroService.agregar("el túnel", "Ernesto Sabato");
        libroService.agregar("Cien años de soledad", "Gabriel García Márquez");

        List<String> titulos = libroService.listar().stream().map(Libro::getTitulo).toList();

        assertEquals(List.of("Cien años de soledad", "el túnel", "Rayuela"), titulos);
    }

    @Test
    void listar_SinLibros_RetornaListaVacia() {
        assertTrue(libroService.listar().isEmpty());
    }

    @Test
    void buscarPorTexto_PorAutorSinDistinguirMayusculas_RetornaCoincidencias() {
        libroService.agregar("Cien años de soledad", "Gabriel García Márquez");
        libroService.agregar("Rayuela", "Julio Cortázar");

        List<Libro> resultado = libroService.buscarPorTexto("MÁRQUEZ");

        assertEquals(1, resultado.size());
        assertEquals("Cien años de soledad", resultado.get(0).getTitulo());
    }

    @Test
    void buscarPorTexto_PorTitulo_RetornaCoincidencias() {
        libroService.agregar("Cien años de soledad", "Gabriel García Márquez");
        libroService.agregar("Rayuela", "Julio Cortázar");

        assertEquals(1, libroService.buscarPorTexto("rayu").size());
    }

    @Test
    void buscarPorTexto_SinCoincidencias_RetornaListaVacia() {
        libroService.agregar("Rayuela", "Julio Cortázar");

        assertTrue(libroService.buscarPorTexto("Borges").isEmpty());
    }

    @Test
    void buscarPorTexto_TextoVacio_LanzaExcepcion() {
        assertThrows(DatoInvalidoException.class, () -> libroService.buscarPorTexto(" "));
    }
}
