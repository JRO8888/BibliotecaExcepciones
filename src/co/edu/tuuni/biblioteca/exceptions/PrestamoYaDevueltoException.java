package co.edu.tuuni.biblioteca.exceptions;


public class PrestamoYaDevueltoException extends Exception {
    public PrestamoYaDevueltoException() {
        super("El préstamo ya fue devuelto.");
    }
}