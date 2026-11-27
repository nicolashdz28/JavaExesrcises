package Exercises;

import java.util.ArrayList;

public abstract class Usuario {
    private String nombre;
    private ArrayList<Libro> libros = new ArrayList<Libro>();

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Libro> getLibros() {
        return libros;
    }

    public abstract int limitePrestamos();
}
