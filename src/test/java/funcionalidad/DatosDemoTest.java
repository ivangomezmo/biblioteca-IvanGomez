package funcionalidad;

import app.DatosDemo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DatosDemoTest {

    @Test
    void elCatalogoDeEjemploTieneTresLibros() {
        assertEquals(3, DatosDemo.catalogo().size());
    }
}
