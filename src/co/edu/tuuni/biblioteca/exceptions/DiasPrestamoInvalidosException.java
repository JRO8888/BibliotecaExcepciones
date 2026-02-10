package co.edu.tuuni.biblioteca.exceptions;


public class DiasPrestamoInvalidosException extends Exception {
    public DiasPrestamoInvalidosException() {
        super("Días de préstamo inválidos.");
    }
}