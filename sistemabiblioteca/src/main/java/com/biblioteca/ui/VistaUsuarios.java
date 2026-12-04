package com.biblioteca.ui;

import com.biblioteca.model.Usuario;
import com.biblioteca.service.UsuarioService;

/**
 * Pantallas de usuarios.
 */
public class VistaUsuarios {
    private final Consola consola;
    private final UsuarioService usuarioService;

    public VistaUsuarios(Consola consola, UsuarioService usuarioService) {
        this.consola = consola;
        this.usuarioService = usuarioService;
    }

    public void registrar() {
        consola.titulo("REGISTRAR USUARIO");
        Usuario usuario = usuarioService.registrar(consola.leer("Ingrese el nombre del usuario: "));
        consola.mostrar("Usuario registrado: " + usuario);
    }
}
