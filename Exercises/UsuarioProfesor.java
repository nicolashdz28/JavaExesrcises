package Exercises;

public class UsuarioProfesor extends Usuario {
    public UsuarioProfesor(String nombre) {
        super(nombre);
    }

    public int limitePrestamos() {
        return 5;
    }
}
