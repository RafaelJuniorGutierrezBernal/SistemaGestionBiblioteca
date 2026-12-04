package com.biblioteca.ui;

import java.util.EnumMap;
import java.util.Map;
import java.util.OptionalInt;

import com.biblioteca.exceptions.BibliotecaException;

/**
 * Ciclo del menú principal: muestra las opciones, lee la elegida y ejecuta su acción.
 * Los errores de negocio se manejan en un solo lugar.
 */
public class MenuPrincipal {
    private final Consola consola;
    private final Map<OpcionMenu, Runnable> acciones = new EnumMap<>(OpcionMenu.class);

    public MenuPrincipal(Consola consola, VistaLibros libros, VistaUsuarios usuarios,
                         VistaPrestamos prestamos, VistaReportes reportes) {
        this.consola = consola;
        acciones.put(OpcionMenu.AGREGAR_LIBRO, libros::agregar);
        acciones.put(OpcionMenu.BUSCAR_LIBRO_POR_ID, libros::buscarPorId);
        acciones.put(OpcionMenu.REGISTRAR_USUARIO, usuarios::registrar);
        acciones.put(OpcionMenu.PRESTAR_LIBRO, prestamos::prestar);
        acciones.put(OpcionMenu.CONSULTAR_PRESTAMOS, prestamos::consultarPorUsuario);
        acciones.put(OpcionMenu.DEVOLVER_LIBRO, prestamos::devolver);
        acciones.put(OpcionMenu.LISTAR_CATALOGO, libros::listar);
        acciones.put(OpcionMenu.BUSCAR_POR_TITULO_O_AUTOR, libros::buscarPorTexto);
        acciones.put(OpcionMenu.VER_REPORTE, reportes::mostrar);
        verificarQueTodasLasOpcionesTienenAccion();
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir && consola.hayMasEntrada()) {
            imprimirMenu();
            OptionalInt codigo = consola.leerEntero("Seleccione una opción: ");
            if (codigo.isEmpty()) {
                consola.error("Debe ingresar un número válido.");
                continue;
            }
            OpcionMenu opcion = OpcionMenu.desdeCodigo(codigo.getAsInt()).orElse(null);
            if (opcion == null) {
                consola.mostrar("Opción no válida. Intente de nuevo.");
            } else if (opcion == OpcionMenu.SALIR) {
                salir = true;
            } else {
                ejecutar(opcion);
            }
        }
        consola.mostrar("¡Gracias por usar el Sistema de Gestión de Biblioteca!");
    }

    private void ejecutar(OpcionMenu opcion) {
        try {
            acciones.get(opcion).run();
        } catch (BibliotecaException e) {
            consola.error(e.getMessage());
        }
    }

    private void imprimirMenu() {
        consola.mostrar("");
        consola.mostrar("===== SISTEMA DE GESTIÓN DE BIBLIOTECA =====");
        for (OpcionMenu opcion : OpcionMenu.values()) {
            consola.mostrar(opcion.toString());
        }
    }

    private void verificarQueTodasLasOpcionesTienenAccion() {
        for (OpcionMenu opcion : OpcionMenu.values()) {
            if (opcion != OpcionMenu.SALIR && !acciones.containsKey(opcion)) {
                throw new IllegalStateException("La opción " + opcion + " no tiene acción asignada.");
            }
        }
    }
}
