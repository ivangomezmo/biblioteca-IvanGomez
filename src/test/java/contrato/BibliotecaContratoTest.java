package contrato;

import app.Biblioteca;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** PRUEBAS DE CONTRATO: no se pueden modificar. */
class BibliotecaContratoTest {

    private Biblioteca biblioteca;

    @BeforeEach
    void preparar() {
        biblioteca = new Biblioteca();
        biblioteca.agregarLibro("ISBN1", "Programación en Java");
    }

    @Test
    void unLibroNuevoEstaDisponible() {
        assertTrue(biblioteca.estaDisponible("ISBN1"));
    }

    @Test
    void reservarOcupaElUnicoEjemplar() {
        assertTrue(biblioteca.reservar("Ana", "ISBN1"));
        assertFalse(biblioteca.estaDisponible("ISBN1"));
        assertFalse(biblioteca.reservar("Luis", "ISBN1"));
        assertEquals(1, biblioteca.numeroReservas());
    }

    @Test
    void devolverLiberaElLibro() {
        biblioteca.reservar("Ana", "ISBN1");
        assertTrue(biblioteca.devolver("ISBN1"));
        assertTrue(biblioteca.estaDisponible("ISBN1"));
        assertEquals(0, biblioteca.numeroReservas());
    }

    @Test
    void noSeDevuelveLoQueNoEstaReservado() {
        assertFalse(biblioteca.devolver("ISBN1"));
    }

    @Test
    void noSeReservaUnLibroInexistente() {
        assertFalse(biblioteca.reservar("Ana", "NADA"));
    }

    @Test
    void noSeAceptaUnUsuarioSinNombre() {
        assertFalse(biblioteca.reservar("  ", "ISBN1"));
    }

    @Test
    void laDescripcionIncluyeTituloEIsbn() {
        String texto = biblioteca.describirLibro("ISBN1");
        assertTrue(texto.contains("Programación en Java"));
        assertTrue(texto.contains("ISBN1"));
    }
}
