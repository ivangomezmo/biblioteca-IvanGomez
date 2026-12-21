package app;

import model.Libro;
import model.Usuario;
import service.BibliotecaService;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Fachada de la aplicación. Las pruebas de contrato solo usan esta clase:
 * sus métodos pueden cambiar por dentro, pero no su nombre ni sus parámetros.
 */
public class Biblioteca {

    private final BibliotecaService servicio = new BibliotecaService();
    private final Map<String, Libro> libros = new LinkedHashMap<>();
    private final Map<String, Usuario> usuarios = new HashMap<>();
    private int siguienteId = 1;

    public void agregarLibro(String isbn, String titulo) {
        agregarLibro(isbn, titulo, "Anónimo", 0);
    }

    public void agregarLibro(String isbn, String titulo, String autor) {
        agregarLibro(isbn, titulo, autor, 0);
    }

    public void agregarLibro(String isbn, String titulo, int anio) {
        agregarLibro(isbn, titulo, "Anónimo", anio);
    }

    public void agregarLibro(String isbn, String titulo, String autor, int anio) {
        libros.put(isbn, new Libro(isbn, titulo, autor, anio));
    }

    public void agregarEjemplar(String isbn) {
        libros.get(isbn).anadirEjemplar();
    }

    public boolean reservar(String nombreUsuario, String isbn) {
        Usuario usuario = obtenerUsuario(nombreUsuario);
        if (usuario.isBloqueado()) {
            return false;
        }
        return servicio.reservarLibro(usuario, libros.get(isbn));
    }

    private Usuario obtenerUsuario(String nombre) {
        return usuarios.computeIfAbsent(nombre, n -> new Usuario(siguienteId++, n));
    }

    public void registrarMulta(String nombreUsuario, double importe) {
        obtenerUsuario(nombreUsuario).anadirMulta(importe);
    }

    public double multasPendientes(String nombreUsuario) {
        return obtenerUsuario(nombreUsuario).getMultasPendientes();
    }

    public void pagarMultas(String nombreUsuario) {
        obtenerUsuario(nombreUsuario).pagarMultas();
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

    public List<String> buscarPorTitulo(String texto) {
        return libros.values().stream()
                .filter(l -> l.getTitulo().toLowerCase().contains(texto.toLowerCase()))
                .map(Libro::toString)
                .toList();
    }

    public long contarDisponibles() {
        return libros.values().stream()
                .filter(Libro::isDisponible)
                .count();
    }
}
