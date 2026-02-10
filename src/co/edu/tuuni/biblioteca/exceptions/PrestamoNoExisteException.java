package co.edu.tuuni.biblioteca.exceptions;


public class PrestamoNoExisteException extends Exception {
    public PrestamoNoExisteException() {
        super("El préstamo no existe.");
    }
}
