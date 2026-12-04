package com.biblioteca.service;

import com.biblioteca.exceptions.UsuarioNoEncontradoException;
import com.biblioteca.model.Usuario;
import com.biblioteca.repository.UsuarioRepository;

/**
 * Casos de uso de usuarios.
 */
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final GeneradorIds ids = new GeneradorIds("U");

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario registrar(String nombre) {
        String nombreLimpio = Validaciones.obligatorio(nombre, "El nombre del usuario es obligatorio.");
        return usuarioRepository.guardar(new Usuario(ids.siguiente(), nombreLimpio));
    }

    public Usuario buscarPorId(String id) {
        return usuarioRepository.buscarPorId(id)
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario no encontrado con ID: " + id));
    }

    public int contar() {
        return usuarioRepository.listarTodos().size();
    }
}
