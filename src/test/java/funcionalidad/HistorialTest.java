package funcionalidad;

import app.Biblioteca;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HistorialTest {

    @Test
    void lasDevolucionesQuedanEnElHistorial() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("A", "Java");
        b.agregarLibro("B", "Python");
        b.reservar("Ana", "A");
        b.reservar("Ana", "B");
        b.devolver("A");
        assertEquals(1, b.numeroDevoluciones());
        assertEquals(List.of("Java"), b.historialDe("Ana"));
        assertEquals(1, b.numeroReservas());
    }

    @Test
    void sinDevolucionesElHistorialEstaVacio() {
        Biblioteca b = new Biblioteca();
        assertEquals(0, b.numeroDevoluciones());
        assertTrue(b.historialDe("Ana").isEmpty());
    }
}
