package com.biblioteca.ui;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import com.biblioteca.repository.impl.LibroRepositoryImpl;
import com.biblioteca.repository.impl.PrestamoRepositoryImpl;
import com.biblioteca.repository.impl.UsuarioRepositoryImpl;
import com.biblioteca.service.LibroService;
import com.biblioteca.service.PrestamoService;
import com.biblioteca.service.ReporteService;
import com.biblioteca.service.UsuarioService;

/**
 * Pruebas del menú con entradas simuladas, como si un usuario escribiera en la consola.
 */
class MenuPrincipalTest {

    private String ejecutar(String... lineas) {
        LibroService libros = new LibroService(new LibroRepositoryImpl());
        UsuarioService usuarios = new UsuarioService(new UsuarioRepositoryImpl());
        PrestamoService prestamos = new PrestamoService(new PrestamoRepositoryImpl(), libros, usuarios);
        ReporteService reportes = new ReporteService(libros, usuarios, prestamos);

        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        Consola consola = new Consola(new Scanner(String.join("\n", lineas) + "\n"),
                new PrintStream(bytes, true, StandardCharsets.UTF_8));
        new MenuPrincipal(consola, new VistaLibros(consola, libros), new VistaUsuarios(consola, usuarios),
                new VistaPrestamos(consola, prestamos, libros), new VistaReportes(consola, reportes)).iniciar();
        return bytes.toString(StandardCharsets.UTF_8);
    }

    @Test
    void opcion8_BuscaPorTituloOAutor_NoPorId() {
        // Regresión: antes la opción 8 llamaba a la búsqueda por ID
        String salida = ejecutar("1", "Cien años de soledad", "Gabriel García Márquez", "8", "Márquez", "0");

        assertTrue(salida.contains("BUSCAR LIBROS POR TÍTULO O AUTOR"));
        assertTrue(salida.contains("Total: 1 libro(s)"));
        assertFalse(salida.contains("Libro no encontrado con ID"));
    }

    @Test
    void errorDeNegocio_SeMuestraYElMenuContinua() {
        String salida = ejecutar("2", "L-999", "9", "0");

        assertTrue(salida.contains("Error: Libro no encontrado con ID: L-999"));
        assertTrue(salida.contains("REPORTE DE LA BIBLIOTECA"));
    }

    @Test
    void entradaNoNumerica_MuestraMensajeYContinua() {
        String salida = ejecutar("abc", "0");

        assertTrue(salida.contains("Debe ingresar un número válido."));
        assertTrue(salida.contains("¡Gracias por usar"));
    }

    @Test
    void opcionInexistente_MuestraMensaje() {
        assertTrue(ejecutar("42", "0").contains("Opción no válida"));
    }
}
