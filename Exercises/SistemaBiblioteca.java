package Exercises;

public class SistemaBiblioteca {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Usuario usuario = new UsuarioEstudiante("Nicolas");
        Libro libro = new Libro("Patrones de diseño");

        System.out.println(biblioteca.prestar(libro, usuario));
        System.out.println(biblioteca.devolver(libro, usuario));
    }
}
