package com.biblioteca;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import com.biblioteca.repository.impl.LibroRepositoryImpl;
import com.biblioteca.repository.impl.PrestamoRepositoryImpl;
import com.biblioteca.repository.impl.UsuarioRepositoryImpl;
import com.biblioteca.service.LibroService;
import com.biblioteca.service.PrestamoService;
import com.biblioteca.service.ReporteService;
import com.biblioteca.service.UsuarioService;
import com.biblioteca.ui.Consola;
import com.biblioteca.ui.MenuPrincipal;
import com.biblioteca.ui.VistaLibros;
import com.biblioteca.ui.VistaPrestamos;
import com.biblioteca.ui.VistaReportes;
import com.biblioteca.ui.VistaUsuarios;

/**
 * Punto de entrada: solo crea los objetos y los conecta entre sí.
 */
public class Main {

    public static void main(String[] args) {
        LibroService libroService = new LibroService(new LibroRepositoryImpl());
        UsuarioService usuarioService = new UsuarioService(new UsuarioRepositoryImpl());
        PrestamoService prestamoService = new PrestamoService(new PrestamoRepositoryImpl(), libroService, usuarioService);
        ReporteService reporteService = new ReporteService(libroService, usuarioService, prestamoService);

        Consola consola = new Consola(new Scanner(System.in, StandardCharsets.UTF_8),
                new PrintStream(System.out, true, StandardCharsets.UTF_8));

        new MenuPrincipal(consola,
                new VistaLibros(consola, libroService),
                new VistaUsuarios(consola, usuarioService),
                new VistaPrestamos(consola, prestamoService, libroService),
                new VistaReportes(consola, reporteService)).iniciar();
    }
}
