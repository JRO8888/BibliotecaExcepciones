package co.edu.tuuni.biblioteca.app;

import co.edu.tuuni.biblioteca.exceptions.*;
import co.edu.tuuni.biblioteca.model.*;

public class Main {
    public static void main(String[] args) {

        try {
            Biblioteca biblioteca = new Biblioteca(10, 10, 20);

            biblioteca.agregarLibro(new Libro(
                    "ISBN-ED-001",
                    "Estructuras de Datos en Java",
                    "Carlos Mendoza",
                    2
            ));

            biblioteca.agregarLibro(new Libro(
                    "ISBN-POO-002",
                    "Programación Orientada a Objetos",
                    "Laura Gómez",
                    1
            ));

            biblioteca.agregarLibro(new Libro(
                    "ISBN-ALG-003",
                    "Algoritmos y Complejidad",
                    "Andrés Ramírez",
                    3
            ));

            biblioteca.registrarUsuario(new Estudiante(
                    "E001",
                    "Sofía Martínez",
                    "sofia.martinez@eia.edu",
                    4
            ));

            biblioteca.registrarUsuario(new Estudiante(
                    "E002",
                    "Daniel Pérez",
                    "daniel.perez@eia.edu",
                    6
            ));

            biblioteca.registrarUsuario(new Profesor(
                    "P001",
                    "Julián Torres",
                    "julian.torres@eia.edu",
                    "Ingeniería de Sistemas"
            ));

            System.out.println("=== PRÉSTAMO VÁLIDO ===");
            String prestamoValido = biblioteca.prestar(
                    "E001",
                    "ISBN-ED-001",
                    7
            );
            System.out.println("Préstamo creado: " + prestamoValido);

            System.out.println("\n=== PRÉSTAMO INVÁLIDO POR DÍAS ===");
            try {
                biblioteca.prestar(
                        "E001",
                        "ISBN-ED-001",
                        8
                );
            } catch (DiasPrestamoInvalidosException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("\n=== PRÉSTAMO INVÁLIDO POR COPIA NO DISPONIBLE ===");
            String prestamoAgota = biblioteca.prestar(
                    "E002",
                    "ISBN-POO-002",
                    7
            );
            System.out.println("Préstamo creado: " + prestamoAgota);

            try {
                biblioteca.prestar(
                        "P001",
                        "ISBN-POO-002",
                        10
                );
            } catch (CopiaNoDisponibleException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("\n=== PRÉSTAMO INVÁLIDO POR USUARIO INEXISTENTE ===");
            try {
                biblioteca.prestar(
                        "E999",
                        "ISBN-ED-001",
                        5
                );
            } catch (UsuarioNoExisteException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("\n=== DEVOLUCIÓN VÁLIDA ===");
            biblioteca.devolver(prestamoAgota);
            System.out.println("Devuelto: " + prestamoAgota);

            System.out.println("\n=== DEVOLVER 2 VECES (DEBE FALLAR) ===");
            try {
                biblioteca.devolver(prestamoAgota);
            } catch (PrestamoYaDevueltoException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("\n=== LIBROS DISPONIBLES (copiasDisponibles > 0) ===");
            System.out.print(biblioteca.listarLibrosDisponibles());

            System.out.println("\n=== PRÉSTAMOS ACTIVOS (estado ACTIVO) ===");
            System.out.print(biblioteca.listarPrestamosActivos());

        } catch (CapacidadLlenaException | LibroNoExisteException | UsuarioNoExisteException |
                 DiasPrestamoInvalidosException | CopiaNoDisponibleException |
                 PrestamoNoExisteException | PrestamoYaDevueltoException e) {
            System.out.println("Error general: " + e.getMessage());
        }
    }
}
