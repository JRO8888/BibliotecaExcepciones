package co.edu.tuuni.biblioteca.model;

public class Libro {
    private String isbn;
    private String titulo;
    private String autor;
    private int totalCopias;
    private int copiasDisponibles;

    public Libro(String isbn, String titulo, String autor, int totalCopias) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.totalCopias = totalCopias;
        this.copiasDisponibles = totalCopias;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getCopiasDisponibles() {
        return copiasDisponibles;
    }

    public void disminuirCopia() {
        copiasDisponibles--;
    }

    public void aumentarCopia() {
        copiasDisponibles++;
    }

    @Override
    public String toString() {
        return "Libro{isbn='" + isbn + "', titulo='" + titulo + "', autor='" + autor +
                "', totalCopias=" + totalCopias + ", copiasDisponibles=" + copiasDisponibles + "}";
    }
}