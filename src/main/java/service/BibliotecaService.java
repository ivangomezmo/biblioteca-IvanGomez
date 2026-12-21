package service;

import model.Libro;
import model.Reserva;
import model.Usuario;

import java.util.ArrayList;
import java.util.List;

public class BibliotecaService {

    private List<Reserva> reservas = new ArrayList<>();

    public boolean reservarLibro(Usuario usuario, Libro libro) {
        if (usuario == null || !usuario.esValido()) {
            return false;
        }

        if (libro == null || !libro.isDisponible()) {
            return false;
        }

        libro.ocupar();
        reservas.add(new Reserva(usuario, libro));
        return true;
    }

    public boolean devolverLibro(Libro libro) {
        for (Reserva r : reservas) {
            if (r.getLibro() == libro) {
                reservas.remove(r);
                libro.liberar();
                return true;
            }
        }
        return false;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }
}
