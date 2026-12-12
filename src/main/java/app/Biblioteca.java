package app;

import model.Libro;
import model.Usuario;
import service.BibliotecaService;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Fachada de la aplicación. Las pruebas de contrato solo usan esta clase:
 * sus métodos pueden cambiar por dentro, pero no su nombre ni sus parámetros.
 */
public class Biblioteca {

    private final BibliotecaService servicio = new BibliotecaService();
    private final Map<String, Libro> libros = new LinkedHashMap<>();
    private int siguienteId = 1;

    public void agregarLibro(String isbn, String titulo) {
        libros.put(isbn, new Libro(isbn, titulo));
    }

    public boolean reservar(String nombreUsuario, String isbn) {
        Usuario usuario = new Usuario(siguienteId++, nombreUsuario);
        return servicio.reservarLibro(usuario, libros.get(isbn));
    }

    public boolean devolver(String isbn) {
        return servicio.devolverLibro(libros.get(isbn));
    }

    public boolean estaDisponible(String isbn) {
        Libro libro = libros.get(isbn);
        return libro != null && libro.isDisponible();
    }

    public String describirLibro(String isbn) {
        Libro libro = libros.get(isbn);
        return libro == null ? "Libro no encontrado" : libro.toString();
    }

    public int numeroReservas() {
        return servicio.getReservas().size();
    }

    public long contarDisponibles() {
        return libros.values().stream()
                .filter(Libro::isDisponible)
                .count();
    }
}
