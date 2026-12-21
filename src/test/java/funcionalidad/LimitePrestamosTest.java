package funcionalidad;

import app.Biblioteca;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LimitePrestamosTest {

    @Test
    void unUsuarioNoPuedeTenerMasDeTresPrestamos() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("A", "Uno");
        b.agregarLibro("B", "Dos");
        b.agregarLibro("C", "Tres");
        b.agregarLibro("D", "Cuatro");
        assertTrue(b.reservar("Ana", "A"));
        assertTrue(b.reservar("Ana", "B"));
        assertTrue(b.reservar("Ana", "C"));
        assertFalse(b.reservar("Ana", "D"));
        assertTrue(b.estaDisponible("D"));
    }

    @Test
    void elLimiteEsPorUsuario() {
        Biblioteca b = new Biblioteca();
        for (String isbn : new String[]{"A", "B", "C", "D"}) {
            b.agregarLibro(isbn, "Libro " + isbn);
        }
        b.reservar("Ana", "A");
        b.reservar("Ana", "B");
        b.reservar("Ana", "C");
        assertTrue(b.reservar("Luis", "D"));
    }

    @Test
    void alDevolverSeRecuperaElCupo() {
        Biblioteca b = new Biblioteca();
        for (String isbn : new String[]{"A", "B", "C", "D"}) {
            b.agregarLibro(isbn, "Libro " + isbn);
        }
        b.reservar("Ana", "A");
        b.reservar("Ana", "B");
        b.reservar("Ana", "C");
        b.devolver("A");
        assertTrue(b.reservar("Ana", "D"));
    }
}
