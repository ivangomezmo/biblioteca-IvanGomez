package funcionalidad;

import app.Biblioteca;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AutorTest {

    @Test
    void laDescripcionIncluyeElAutor() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("Q", "El Quijote", "Cervantes");
        assertTrue(b.describirLibro("Q").contains("Cervantes"));
    }
}
