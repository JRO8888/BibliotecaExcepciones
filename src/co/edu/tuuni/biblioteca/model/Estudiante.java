package co.edu.tuuni.biblioteca.model;

public class Estudiante extends Usuario {
    private int semestre;

    public Estudiante(String id, String nombre, String correo, int semestre) {
        super(id, nombre, correo);
        this.semestre = semestre;
    }

    @Override
    public String toString() {
        return "Estudiante{" + super.toString() + ", semestre=" + semestre + "}";
    }
}