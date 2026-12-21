package funcionalidad;

import app.Biblioteca;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConvivenciaTest {

    @Test
    void unLibroPuedeTenerAutorYAnioALaVez() {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregarLibro("Q", "El Quijote", "Cervantes", 1605);

        String descripcion = biblioteca.describirLibro("Q");

        assertTrue(descripcion.contains("Cervantes"));
        assertTrue(descripcion.contains("1605"));
    }
}