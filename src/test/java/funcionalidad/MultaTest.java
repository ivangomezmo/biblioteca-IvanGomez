package funcionalidad;

import app.Biblioteca;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MultaTest {

    @Test
    void cadaDiaDeRetrasoCuestaMedioEuro() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("J", "Java");
        b.reservar("Ana", "J", LocalDate.of(2026, 1, 10));
        LocalDate limite = b.fechaLimite("J");
        assertEquals(2.0, b.devolverConMulta("J", limite.plusDays(4)), 0.001);
        assertTrue(b.estaDisponible("J"));
    }

    @Test
    void devolverAHoraNoTieneMulta() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("J", "Java");
        b.reservar("Ana", "J", LocalDate.of(2026, 1, 10));
        assertEquals(0.0, b.devolverConMulta("J", b.fechaLimite("J")), 0.001);
    }

    @Test
    void devolverUnLibroNoReservadoDaMenosUno() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("J", "Java");
        assertEquals(-1.0, b.devolverConMulta("J", LocalDate.of(2026, 1, 10)), 0.001);
    }
}
