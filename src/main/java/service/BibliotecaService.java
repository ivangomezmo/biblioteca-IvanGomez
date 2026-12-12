package service;

import model.Libro;
import model.Reserva;
import model.Usuario;
import util.Validador;

import java.util.ArrayList;
import java.util.List;

public class BibliotecaService {

    private List<Reserva> reservas = new ArrayList<>();

    public boolean reservarLibro(Usuario usuario, Libro libro) {
        if (!Validador.validarUsuario(usuario)) {
            return false;
        }

        if (libro == null || !libro.isDisponible()) {
            return false;
        }

        libro.setDisponible(false);
        reservas.add(new Reserva(usuario, libro));
        return true;
    }

    public boolean devolverLibro(Libro libro) {
        for (Reserva r : reservas) {
            if (r.getLibro() == libro) {
                reservas.remove(r);
                libro.setDisponible(true);
                return true;
            }
        }
        return false;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }
}
