package Exercises;

public abstract class Figura {
    public abstract double calcularArea();

    protected void validar(double medida) {
        if (medida <= 0) {
            throw new IllegalArgumentException("La medida debe ser mayor que cero");
        }
    }
}
