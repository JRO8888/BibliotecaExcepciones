package co.edu.tuuni.biblioteca.model;

public class Profesor extends Usuario {
    private String departamento;

    public Profesor(String id, String nombre, String correo, String departamento) {
        super(id, nombre, correo);
        this.departamento = departamento;
    }

    @Override
    public String toString() {
        return "Profesor{" + super.toString() + ", departamento='" + departamento + "'}";
    }
}