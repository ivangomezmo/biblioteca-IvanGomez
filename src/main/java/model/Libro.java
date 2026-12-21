
package model;

public class Libro {
    private String isbn;
    private String titulo;
    private String autor;
    private int anio;
    private int ejemplaresLibres;

    public Libro(String isbn, String titulo) {
        this(isbn, titulo, "Anónimo", 0);
    }

    public Libro(String isbn, String titulo, String autor) {
        this(isbn, titulo, autor, 0);
    }

    public Libro(String isbn, String titulo, int anio) {
        this(isbn, titulo, "Anónimo", anio);
    }

    public Libro(String isbn, String titulo, String autor, int anio) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.ejemplaresLibres = 1;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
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
        return titulo + ", de " + autor + " (" + anio + ", " + isbn + ") - "
                + ejemplaresLibres + " ejemplares libres";
    }
}
