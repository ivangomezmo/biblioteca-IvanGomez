package funcionalidad;

import app.Biblioteca;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PlazoTest {

    @Test
    void elPlazoDeDevolucionEsDeCatorceDias() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("J", "Java");
        assertTrue(b.reservar("Ana", "J", LocalDate.of(2026, 1, 10)));
        assertEquals(LocalDate.of(2026, 1, 24), b.fechaVencimiento("J"));
    }

    @Test
    void unLibroSinReservaNoTieneVencimiento() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("J", "Java");
        assertNull(b.fechaVencimiento("J"));
    }
}
