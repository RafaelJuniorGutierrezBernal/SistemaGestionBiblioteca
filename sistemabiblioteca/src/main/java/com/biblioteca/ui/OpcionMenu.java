package com.biblioteca.ui;

import java.util.Arrays;
import java.util.Optional;

/**
 * Opciones del menú principal. El número y el texto viven juntos,
 * así el menú impreso y la acción ejecutada no se pueden desalinear.
 */
public enum OpcionMenu {
    AGREGAR_LIBRO(1, "Agregar un libro"),
    BUSCAR_LIBRO_POR_ID(2, "Buscar un libro por ID"),
    REGISTRAR_USUARIO(3, "Registrar un usuario"),
    PRESTAR_LIBRO(4, "Prestar un libro"),
    CONSULTAR_PRESTAMOS(5, "Consultar préstamos por usuario"),
    DEVOLVER_LIBRO(6, "Devolver un libro"),
    LISTAR_CATALOGO(7, "Listar catálogo de libros"),
    BUSCAR_POR_TITULO_O_AUTOR(8, "Buscar libros por título o autor"),
    VER_REPORTE(9, "Ver reporte de la biblioteca"),
    SALIR(0, "Salir");

    private final int codigo;
    private final String texto;

    OpcionMenu(int codigo, String texto) {
        this.codigo = codigo;
        this.texto = texto;
    }

    public static Optional<OpcionMenu> desdeCodigo(int codigo) {
        return Arrays.stream(values()).filter(opcion -> opcion.codigo == codigo).findFirst();
    }

    @Override
    public String toString() {
        return codigo + ". " + texto;
    }
}
