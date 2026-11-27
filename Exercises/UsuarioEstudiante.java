package Exercises;

public class UsuarioEstudiante extends Usuario {
    public UsuarioEstudiante(String nombre) {
        super(nombre);
    }

    public int limitePrestamos() {
        return 2;
    }
}
