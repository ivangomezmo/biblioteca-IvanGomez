package funcionalidad;

import app.Biblioteca;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PrestamosDeUsuarioTest {

    @Test
    void listaLosTitulosPrestadosAUnUsuario() {
        Biblioteca b = new Biblioteca();
        b.agregarLibro("A", "Java");
        b.agregarLibro("B", "Python");
        b.agregarLibro("C", "Kotlin");
        b.reservar("Ana", "A");
        b.reservar("Luis", "B");
        b.reservar("Ana", "C");
        assertEquals(List.of("Java", "Kotlin"), b.prestamosDe("Ana"));
        assertEquals(List.of("Python"), b.prestamosDe("Luis"));
    }

    @Test
    void sinPrestamosDevuelveListaVacia() {
        Biblioteca b = new Biblioteca();
        assertTrue(b.prestamosDe("Nadie").isEmpty());
    }
}
