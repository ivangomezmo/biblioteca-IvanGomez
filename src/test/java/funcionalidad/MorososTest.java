package funcionalidad;

import app.Biblioteca;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MorososTest {

    @Test
    void conMultasPendientesNoSePuedeReservar() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("J", "Java");
        b.registrarMulta("Ana", 2.0);
        assertEquals(2.0, b.multasPendientes("Ana"), 0.001);
        assertFalse(b.reservar("Ana", "J"));
        assertTrue(b.reservar("Luis", "J"));
    }

    @Test
    void pagarLasMultasDesbloqueaAlUsuario() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("J", "Java");
        b.registrarMulta("Ana", 1.5);
        b.pagarMultas("Ana");
        assertEquals(0.0, b.multasPendientes("Ana"), 0.001);
        assertTrue(b.reservar("Ana", "J"));
    }

    @Test
    void lasMultasSeAcumulan() {
        Biblioteca b = new Biblioteca();
        b.registrarMulta("Ana", 1.0);
        b.registrarMulta("Ana", 0.5);
        assertEquals(1.5, b.multasPendientes("Ana"), 0.001);
    }
}
