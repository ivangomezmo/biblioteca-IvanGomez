package funcionalidad;

import app.Biblioteca;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EjemplaresTest {

    @Test
    void conDosEjemplaresSeAdmitenDosReservas() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("J", "Java");
        b.agregarEjemplar("J");
        assertTrue(b.reservar("Ana", "J"));
        assertTrue(b.reservar("Luis", "J"));
        assertFalse(b.reservar("Eva", "J"));
    }
}
