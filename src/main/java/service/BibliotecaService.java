package service;

import model.Libro;
import model.Prestamo;
import model.Usuario;
import util.Validador;

import java.util.ArrayList;
import java.util.List;

public class BibliotecaService {

    private List<Prestamo> prestamos = new ArrayList<>();

    public boolean prestarLibro(Usuario usuario, Libro libro) {
        if (!Validador.validarUsuario(usuario)) {
            return false;
        }

        if (libro == null || !libro.isDisponible()) {
            return false;
        }

        libro.ocupar();
        prestamos.add(new Prestamo(usuario, libro));
        return true;
    }

    public boolean devolverLibro(Libro libro) {
        for (Prestamo r : prestamos) {
            if (r.getLibro() == libro) {
                prestamos.remove(r);
                libro.liberar();
                return true;
            }
        }
        return false;
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }
}
