package funcionalidad;

import app.Biblioteca;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConvivenciaTest {

    @Test
    void autorYAnioConviven() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("Q", "El Quijote", "Cervantes", 1605);
        String d = b.describirLibro("Q");
        assertTrue(d.contains("Cervantes"));
        assertTrue(d.contains("1605"));
    }
}
