package funcionalidad;

import app.Biblioteca;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DisponiblesTest {

    @Test
    void unLibroReservadoNoCuenta() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("J", "Java");
        b.agregarLibro("Q", "El Quijote");
        b.reservar("Ana", "J");
        assertEquals(1, b.contarDisponibles());
    }
}
