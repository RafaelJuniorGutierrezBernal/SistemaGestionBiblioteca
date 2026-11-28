package com.biblioteca.service;

import com.biblioteca.exceptions.BibliotecaException;
import com.biblioteca.model.Libro;
import com.biblioteca.model.Prestamo;
import com.biblioteca.model.ReporteBiblioteca;
import com.biblioteca.model.Usuario;
import com.biblioteca.repository.LibroRepository;
import com.biblioteca.repository.PrestamoRepository;
import com.biblioteca.repository.UsuarioRepository;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class BibliotecaService {
    private final LibroRepository libroRepository;
    private final UsuarioRepository usuarioRepository;
    private final PrestamoRepository prestamoRepository;

    public BibliotecaService(LibroRepository libroRepository, UsuarioRepository usuarioRepository,
                             PrestamoRepository prestamoRepository) {
        this.libroRepository = libroRepository;
        this.usuarioRepository = usuarioRepository;
        this.prestamoRepository = prestamoRepository;
    }

    /**
     * Agrega un nuevo libro al sistema.
     * HU-04: el título y el autor son obligatorios.
     *
     * @param titulo Título del libro
     * @param autor Autor del libro
     * @return Libro agregado
     * @throws BibliotecaException.DatoInvalidoException si el título o el autor están vacíos
     */
    public Libro agregarLibro(String titulo, String autor) {
        String tituloLimpio = validarObligatorio(titulo, "El título del libro es obligatorio.");
        String autorLimpio = validarObligatorio(autor, "El autor del libro es obligatorio.");
        String id = UUID.randomUUID().toString();
        Libro libro = new Libro(id, tituloLimpio, autorLimpio);
        return libroRepository.guardarLibro(libro);
    }

    /**
     * Busca un libro por su ID.
     * 
     * @param id ID del libro a buscar
     * @return Libro encontrado
     * @throws BibliotecaException.LibroNoEncontradoException si no se encuentra el libro
     */
    public Libro buscarLibroPorId(String id) {
        return libroRepository.buscarPorId(id)
                .orElseThrow(() -> new BibliotecaException.LibroNoEncontradoException("Libro no encontrado con ID: " + id));
    }

    /**
     * Registra un nuevo usuario en el sistema.
     * HU-04: el nombre es obligatorio.
     *
     * @param nombre Nombre del usuario
     * @return Usuario registrado
     * @throws BibliotecaException.DatoInvalidoException si el nombre está vacío
     */
    public Usuario registrarUsuario(String nombre) {
        String nombreLimpio = validarObligatorio(nombre, "El nombre del usuario es obligatorio.");
        String id = UUID.randomUUID().toString();
        Usuario usuario = new Usuario(id, nombreLimpio);
        return usuarioRepository.guardarUsuario(usuario);
    }

    /**
     * Realiza el préstamo de un libro a un usuario.
     * 
     * @param idLibro ID del libro a prestar
     * @param idUsuario ID del usuario que solicita el préstamo
     * @return Préstamo realizado
     * @throws BibliotecaException.LibroNoEncontradoException si no se encuentra el libro
     * @throws BibliotecaException.UsuarioNoEncontradoException si no se encuentra el usuario
     * @throws BibliotecaException.LibroYaPrestadoException si el libro ya está prestado
     */
    public Prestamo prestarLibro(String idLibro, String idUsuario) {
        // Verificar si el libro existe
        Libro libro = libroRepository.buscarPorId(idLibro)
                .orElseThrow(() -> new BibliotecaException.LibroNoEncontradoException("Libro no encontrado con ID: " + idLibro));
        
        // Verificar si el usuario existe
        Usuario usuario = usuarioRepository.buscarPorId(idUsuario)
                .orElseThrow(() -> new BibliotecaException.UsuarioNoEncontradoException("Usuario no encontrado con ID: " + idUsuario));
        
        // Verificar si el libro ya está prestado
        if (libro.isPrestado()) {
            throw new BibliotecaException.LibroYaPrestadoException("El libro con ID: " + idLibro + " ya está prestado");
        }
        
        // Marcar el libro como prestado
        libro.setPrestado(true);
        libroRepository.actualizarLibro(libro);
        
        // Crear y guardar el préstamo
        String idPrestamo = UUID.randomUUID().toString();
        Prestamo prestamo = new Prestamo(idPrestamo, idLibro, idUsuario, LocalDate.now());
        return prestamoRepository.guardarPrestamo(prestamo);
    }

    /**
     * Busca todos los préstamos realizados por un usuario.
     * 
     * @param idUsuario ID del usuario
     * @return Lista de préstamos del usuario
     * @throws BibliotecaException.UsuarioNoEncontradoException si no se encuentra el usuario
     */
    public List<Prestamo> buscarPrestamosPorUsuario(String idUsuario) {
        // Verificar si el usuario existe
        usuarioRepository.buscarPorId(idUsuario)
                .orElseThrow(() -> new BibliotecaException.UsuarioNoEncontradoException("Usuario no encontrado con ID: " + idUsuario));
        
        return prestamoRepository.buscarPorUsuario(idUsuario);
    }

    /**
     * HU-01: registra la devolución de un libro prestado.
     *
     * @param idLibro ID del libro que se devuelve
     * @return Préstamo cerrado con su fecha de devolución
     * @throws BibliotecaException.LibroNoEncontradoException si no se encuentra el libro
     * @throws BibliotecaException.LibroNoPrestadoException si el libro no está prestado
     */
    public Prestamo devolverLibro(String idLibro) {
        Libro libro = buscarLibroPorId(idLibro);

        if (!libro.isPrestado()) {
            throw new BibliotecaException.LibroNoPrestadoException("El libro con ID: " + idLibro + " no está prestado");
        }

        Prestamo prestamo = prestamoRepository.buscarPrestamoActivoPorLibro(idLibro)
                .orElseThrow(() -> new BibliotecaException.LibroNoPrestadoException(
                        "No hay un préstamo activo para el libro con ID: " + idLibro));

        prestamo.setFechaDevolucion(LocalDate.now());
        prestamoRepository.guardarPrestamo(prestamo);

        libro.setPrestado(false);
        libroRepository.actualizarLibro(libro);
        return prestamo;
    }
    /**
     * HU-02: lista todos los libros del catálogo ordenados por título.
     *
     * @return Lista de libros (vacía si no hay libros)
     */
    public List<Libro> listarLibros() {
        return libroRepository.listarTodos().stream()
                .sorted(Comparator.comparing(Libro::getTitulo, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }
//* HU-03: busca libros cuyo título o autor contenga el texto indicado,
     //* sin distinguir mayúsculas de minúsculas.
      //*@param texto Texto a buscar
     //*@return Libros que coinciden
      //*@throws BibliotecaException.DatoInvalidoException si el texto está vacío
    
    public List<Libro> buscarLibros(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new BibliotecaException.DatoInvalidoException("Debe ingresar un texto para buscar.");
        }
        String criterio = texto.trim().toLowerCase();
        return listarLibros().stream()
                .filter(libro -> libro.getTitulo().toLowerCase().contains(criterio)
                        || libro.getAutor().toLowerCase().contains(criterio))
                .collect(Collectors.toList());
    }

    /**
     * HU-05: genera un reporte con el estado general de la biblioteca.
     *
     * @return Reporte con totales de libros, usuarios y préstamos
     */
    public ReporteBiblioteca generarReporte() {
        List<Libro> libros = libroRepository.listarTodos();
        int prestados = (int) libros.stream().filter(Libro::isPrestado).count();
        int usuarios = usuarioRepository.listarTodos().size();
        int prestamosActivos = (int) prestamoRepository.listarTodos().stream().filter(Prestamo::isActivo).count();
        return new ReporteBiblioteca(libros.size(), prestados, usuarios, prestamosActivos);
    }

    // HU-04: valida que un dato obligatorio no esté vacío y lo devuelve sin espacios sobrantes
    private String validarObligatorio(String valor, String mensaje) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new BibliotecaException.DatoInvalidoException(mensaje);
        }
        return valor.trim();
    }
}