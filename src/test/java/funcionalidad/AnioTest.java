package funcionalidad;

import app.Biblioteca;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnioTest {

    @Test
    void laDescripcionIncluyeElAnio() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("Q", "El Quijote", 1605);
        assertTrue(b.describirLibro("Q").contains("1605"));
    }
}
