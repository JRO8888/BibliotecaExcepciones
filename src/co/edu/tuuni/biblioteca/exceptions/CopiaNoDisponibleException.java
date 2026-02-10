package co.edu.tuuni.biblioteca.exceptions;


public class CopiaNoDisponibleException extends Exception {
    public CopiaNoDisponibleException() {
        super("No hay copias disponibles del libro.");
    }
}