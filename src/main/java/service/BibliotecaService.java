package service;

import model.Libro;
import model.Reserva;
import model.Usuario;
import util.Validador;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BibliotecaService {

    private List<Reserva> reservas = new ArrayList<>();

    public boolean reservarLibro(Usuario usuario, Libro libro) {
        return reservarLibro(usuario, libro, LocalDate.now());
    }

    public boolean reservarLibro(Usuario usuario, Libro libro, LocalDate fecha) {
        if (!Validador.validarUsuario(usuario)) {
            return false;
        }

        if (libro == null || !libro.isDisponible()) {
            return false;
        }

        libro.ocupar();
        reservas.add(new Reserva(usuario, libro, fecha));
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

    /** Devuelve la multa a pagar (0 si llega a tiempo) o -1 si el libro no estaba reservado. */
    public double devolverLibro(Libro libro, LocalDate hoy) {
        for (Reserva r : reservas) {
            if (r.getLibro() == libro) {
                double multa = r.calcularMulta(hoy);
                reservas.remove(r);
                libro.liberar();
                return multa;
            }
        }
        return -1;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }
}
