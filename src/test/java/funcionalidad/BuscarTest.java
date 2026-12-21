package funcionalidad;

import app.Biblioteca;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BuscarTest {

    @Test
    void buscaSinDistinguirMayusculas() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("J", "Programación en Java");
        b.agregarLibro("Q", "El Quijote");
        assertEquals(1, b.buscarPorTitulo("JAVA").size());
    }
}
