package app;

import model.Libro;

import java.util.List;

/** Catálogo de ejemplo para las demostraciones. */
public class DatosDemo {

    public static List<Libro> catalogo() {
        return List.of(
                new Libro("D1", "El Quijote"),
                new Libro("D2", "La Celestina"),
                new Libro("D3", "Fortunata y Jacinta"));
    }
}
