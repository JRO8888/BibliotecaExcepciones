package co.edu.tuuni.biblioteca.model;

import co.edu.tuuni.biblioteca.exceptions.*;

public class Biblioteca {
    private Libro[] catalogo;
    private int numLibros;

    private Usuario[] usuarios;
    private int numUsuarios;

    private Prestamo[] prestamos;
    private int numPrestamos;

    public Biblioteca(int capLibros, int capUsuarios, int capPrestamos) {
        this.catalogo = new Libro[capLibros];
        this.usuarios = new Usuario[capUsuarios];
        this.prestamos = new Prestamo[capPrestamos];
        this.numLibros = 0;
        this.numUsuarios = 0;
        this.numPrestamos = 0;
    }

    public void agregarLibro(Libro libro) throws CapacidadLlenaException {
        if (numLibros == catalogo.length) throw new CapacidadLlenaException();
        catalogo[numLibros] = libro;
        numLibros++;
    }

    public void registrarUsuario(Usuario usuario) throws CapacidadLlenaException {
        if (numUsuarios == usuarios.length) throw new CapacidadLlenaException();
        usuarios[numUsuarios] = usuario;
        numUsuarios++;
    }

    public String prestar(String userId, String isbn, int dias)
            throws UsuarioNoExisteException, LibroNoExisteException, DiasPrestamoInvalidosException,
            CopiaNoDisponibleException, CapacidadLlenaException {

        int idxUsuario = buscarUsuarioPorId(userId);
        if (idxUsuario == -1) throw new UsuarioNoExisteException();

        int idxLibro = buscarLibroPorIsbn(isbn);
        if (idxLibro == -1) throw new LibroNoExisteException();

        // Validación días
        if (dias <= 0) throw new DiasPrestamoInvalidosException();

        Usuario u = usuarios[idxUsuario];
        if (u instanceof Estudiante && dias > 7) throw new DiasPrestamoInvalidosException();
        if (u instanceof Profesor && dias > 14) throw new DiasPrestamoInvalidosException();

        Libro l = catalogo[idxLibro];
        if (l.getCopiasDisponibles() == 0) throw new CopiaNoDisponibleException();

        if (numPrestamos == prestamos.length) throw new CapacidadLlenaException();

        // idPrestamo ejemplo: "PR-" + (numPrestamos + 1)
        String idPrestamo = "PR-" + (numPrestamos + 1);

        Prestamo p = new Prestamo(idPrestamo, u, l, dias); // estado ACTIVO
        l.disminuirCopia();
        prestamos[numPrestamos] = p;
        numPrestamos++;

        return idPrestamo;
    }

    public void devolver(String idPrestamo)
            throws PrestamoNoExisteException, PrestamoYaDevueltoException {

        int idxPrestamo = buscarPrestamoPorId(idPrestamo);
        if (idxPrestamo == -1) throw new PrestamoNoExisteException();

        Prestamo p = prestamos[idxPrestamo];
        if (p.getEstado() == EstadoPrestamo.DEVUELTO) throw new PrestamoYaDevueltoException();

        p.marcarDevuelto();
        p.getLibro().aumentarCopia();
    }

    public String listarLibrosDisponibles() {
        String salida = "";
        for (int i = 0; i < numLibros; i++) {
            if (catalogo[i].getCopiasDisponibles() > 0) {
                salida += catalogo[i].toString() + "\n";
            }
        }
        return salida;
    }

    public String listarPrestamosActivos() {
        String salida = "";
        for (int i = 0; i < numPrestamos; i++) {
            if (prestamos[i].getEstado() == EstadoPrestamo.ACTIVO) {
                salida += prestamos[i].toString() + "\n";
            }
        }
        return salida;
    }

    public int buscarLibroPorIsbn(String isbn) {
        for (int i = 0; i < numLibros; i++) {
            if (catalogo[i].getIsbn().equals(isbn)) return i;
        }
        return -1;
    }

    public int buscarUsuarioPorId(String userId) {
        for (int i = 0; i < numUsuarios; i++) {
            if (usuarios[i].getId().equals(userId)) return i;
        }
        return -1;
    }

    public int buscarPrestamoPorId(String idPrestamo) {
        for (int i = 0; i < numPrestamos; i++) {
            if (prestamos[i].getIdPrestamo().equals(idPrestamo)) return i;
        }
        return -1;
    }
}
