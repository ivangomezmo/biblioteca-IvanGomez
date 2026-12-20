package app;

import model.Libro;

import java.util.List;

/** Catálogo de ejemplo para las demostraciones. */
public class DatosDemo {

    public static List<Libro> catalogo() {
        return List.of(
                new Libro("D1", "El Quijote", "Cervantes", 1605),
                new Libro("D2", "La Celestina", "Fernando de Rojas", 1499),
                new Libro("D3", "Fortunata y Jacinta", "Benito Pérez Galdós", 1887));
    }
}
