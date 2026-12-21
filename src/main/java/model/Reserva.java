package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reserva {
    public static final int PLAZO_DIAS = 15;
    public static final double MULTA_POR_DIA = 0.50;

    private Usuario usuario;
    private Libro libro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaLimite;

    public Reserva(Usuario usuario, Libro libro, LocalDate fechaPrestamo) {
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaLimite = fechaPrestamo.plusDays(PLAZO_DIAS);
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    /** Importe de la multa si el libro se devuelve en la fecha indicada. */
    public double calcularMulta(LocalDate devolucion) {
        long retraso = ChronoUnit.DAYS.between(fechaLimite, devolucion);
        return retraso > 0 ? retraso * MULTA_POR_DIA : 0;
    }

    @Override
    public String toString() {
        return usuario.getNombre() + " ha reservado " + libro.getTitulo();
    }
}
