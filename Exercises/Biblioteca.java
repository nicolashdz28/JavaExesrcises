package Exercises;

public class Biblioteca {
    public boolean prestar(Libro libro, Usuario usuario) {
        if (libro.isPrestado() || usuario.getLibros().size() >= usuario.limitePrestamos()) {
            return false;
        }
        libro.setPrestado(true);
        usuario.getLibros().add(libro);
        return true;
    }

    public boolean devolver(Libro libro, Usuario usuario) {
        if (!usuario.getLibros().remove(libro)) {
            return false;
        }
        libro.setPrestado(false);
        return true;
    }
}
