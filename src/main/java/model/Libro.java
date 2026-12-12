package model;

public class Libro {
    private String isbn;
    private String titulo;
    private int ejemplaresLibres;

    public Libro(String isbn, String titulo) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.ejemplaresLibres = 1;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponible() {
        return ejemplaresLibres > 0;
    }

    public void anadirEjemplar() {
        ejemplaresLibres++;
    }

    public void ocupar() {
        ejemplaresLibres--;
    }

    public void liberar() {
        ejemplaresLibres++;
    }

    @Override
    public String toString() {
        return titulo + " (" + isbn + ") - " +
               ejemplaresLibres + " ejemplares libres";
    }
}
