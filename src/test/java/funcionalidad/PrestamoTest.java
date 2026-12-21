package funcionalidad;

import model.Libro;
import model.Prestamo;
import model.Usuario;
import org.junit.jupiter.api.Test;
import service.BibliotecaService;

import static org.junit.jupiter.api.Assertions.*;

class PrestamoTest {

    @Test
    void prestarCreaUnPrestamo() {
        BibliotecaService servicio = new BibliotecaService();
        Libro libro = new Libro("A", "Java", "Autor", 2020);
        assertTrue(servicio.prestarLibro(new Usuario(1, "Ana"), libro));
        assertEquals(1, servicio.getPrestamos().size());
        Prestamo p = servicio.getPrestamos().get(0);
        assertTrue(p.toString().contains("Ana"));
        assertSame(libro, p.getLibro());
    }

    @Test
    void devolverQuitaElPrestamo() {
        BibliotecaService servicio = new BibliotecaService();
        Libro libro = new Libro("A", "Java", "Autor", 2020);
        servicio.prestarLibro(new Usuario(1, "Ana"), libro);
        assertTrue(servicio.devolverLibro(libro));
        assertTrue(servicio.getPrestamos().isEmpty());
    }
}
