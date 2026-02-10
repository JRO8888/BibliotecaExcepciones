package co.edu.tuuni.biblioteca.exceptions;

public class CapacidadLlenaException extends Exception {
    public CapacidadLlenaException() {
        super("Capacidad llena.");
    }
}