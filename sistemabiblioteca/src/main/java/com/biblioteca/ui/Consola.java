package com.biblioteca.ui;

import java.io.PrintStream;
import java.util.OptionalInt;
import java.util.Scanner;

/**
 * Envuelve la entrada y salida de texto. Al recibirlas por constructor,
 * el menú se puede probar con entradas simuladas.
 */
public class Consola {
    private final Scanner entrada;
    private final PrintStream salida;

    public Consola(Scanner entrada, PrintStream salida) {
        this.entrada = entrada;
        this.salida = salida;
    }

    public String leer(String mensaje) {
        salida.print(mensaje);
        return entrada.hasNextLine() ? entrada.nextLine() : "";
    }

    /** Lee un número entero; vacío si el texto no es un número. */
    public OptionalInt leerEntero(String mensaje) {
        try {
            return OptionalInt.of(Integer.parseInt(leer(mensaje).trim()));
        } catch (NumberFormatException e) {
            return OptionalInt.empty();
        }
    }

    public boolean hayMasEntrada() {
        return entrada.hasNextLine();
    }

    public void mostrar(String texto) {
        salida.println(texto);
    }

    public void titulo(String texto) {
        salida.println();
        salida.println("-- " + texto + " --");
    }

    public void error(String texto) {
        salida.println("Error: " + texto);
    }
}
