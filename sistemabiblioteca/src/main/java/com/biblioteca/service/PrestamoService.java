package com.biblioteca.service;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

import com.biblioteca.exceptions.LibroNoPrestadoException;
import com.biblioteca.model.Libro;
import com.biblioteca.model.Prestamo;
import com.biblioteca.repository.PrestamoRepository;

/**
 * Casos de uso de préstamos y devoluciones (HU-01).
 * Usa LibroService y UsuarioService en lugar de repetir sus búsquedas.
 */
public class PrestamoService {
    private final PrestamoRepository prestamoRepository;
    private final LibroService libroService;
    private final UsuarioService usuarioService;
    private final Clock reloj;
    private final GeneradorIds ids = new GeneradorIds("P");

    public PrestamoService(PrestamoRepository prestamoRepository, LibroService libroService,
                           UsuarioService usuarioService) {
        this(prestamoRepository, libroService, usuarioService, Clock.systemDefaultZone());
    }

    /** Permite fijar la fecha en las pruebas. */
    public PrestamoService(PrestamoRepository prestamoRepository, LibroService libroService,
                           UsuarioService usuarioService, Clock reloj) {
        this.prestamoRepository = prestamoRepository;
        this.libroService = libroService;
        this.usuarioService = usuarioService;
        this.reloj = reloj;
    }

    public Prestamo prestar(String idLibro, String idUsuario) {
        Libro libro = libroService.buscarPorId(idLibro);
        usuarioService.buscarPorId(idUsuario);

        libro.marcarComoPrestado();
        libroService.actualizar(libro);

        Prestamo prestamo = new Prestamo(ids.siguiente(), idLibro, idUsuario, LocalDate.now(reloj));
        return prestamoRepository.guardar(prestamo);
    }

    public Prestamo devolver(String idLibro) {
        Libro libro = libroService.buscarPorId(idLibro);
        Prestamo prestamo = prestamoRepository.buscarActivoPorLibro(idLibro)
                .orElseThrow(() -> new LibroNoPrestadoException(
                        "El libro \"" + libro.getTitulo() + "\" no tiene un préstamo activo."));

        prestamo.registrarDevolucion(LocalDate.now(reloj));
        prestamoRepository.guardar(prestamo);

        libro.marcarComoDisponible();
        libroService.actualizar(libro);
        return prestamo;
    }

    public List<Prestamo> buscarPorUsuario(String idUsuario) {
        usuarioService.buscarPorId(idUsuario);
        return prestamoRepository.buscarPorUsuario(idUsuario);
    }

    public long contarActivos() {
        return prestamoRepository.listarTodos().stream().filter(Prestamo::isActivo).count();
    }
}
