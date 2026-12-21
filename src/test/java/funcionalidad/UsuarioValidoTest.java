package funcionalidad;

import app.Biblioteca;
import model.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioValidoTest {

    @Test
    void unUsuarioSinNombreNoEsValido() {
        assertFalse(new Usuario(1, "  ").esValido());
        assertFalse(new Usuario(1, null).esValido());
        assertTrue(new Usuario(1, "Ana").esValido());
    }

    @Test
    void laFachadaRechazaUsuariosSinNombre() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("J", "Java");
        assertFalse(b.reservar("", "J"));
        assertTrue(b.estaDisponible("J"));
    }
}
