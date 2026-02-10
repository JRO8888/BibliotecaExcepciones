package co.edu.tuuni.biblioteca.model;

public class Prestamo {
    private String idPrestamo;
    private Usuario usuario;
    private Libro libro;
    private int diasPrestamo;
    private EstadoPrestamo estado;

    public Prestamo(String idPrestamo, Usuario usuario, Libro libro, int dias) {
        this.idPrestamo = idPrestamo;
        this.usuario = usuario;
        this.libro = libro;
        this.diasPrestamo = dias;
        this.estado = EstadoPrestamo.ACTIVO;
    }

    public String getIdPrestamo() {
        return idPrestamo;
    }

    public EstadoPrestamo getEstado() {
        return estado;
    }

    public Libro getLibro() {
        return libro;
    }

    public void marcarDevuelto() {
        this.estado = EstadoPrestamo.DEVUELTO;
    }

    @Override
    public String toString() {
        return "Prestamo{idPrestamo='" + idPrestamo + "', usuario=" + usuario +
                ", libro=" + libro + ", diasPrestamo=" + diasPrestamo +
                ", estado=" + estado + "}";
    }
}