package co.edu.tuuni.biblioteca.exceptions;

public class LibroNoExisteException extends Exception {
    public LibroNoExisteException() {
        super("El libro no existe.");
    }
}