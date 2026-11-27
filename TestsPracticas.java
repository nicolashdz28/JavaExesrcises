import Exercises.*;
import java.util.ArrayList;

public class TestsPracticas{

    public static void main(String[] args) {
        boolean success = true;

        CuentaBancaria cuenta = new CuentaBancaria("Nicolas", 100);
        if (cuenta.depositar(-10) || cuenta.retirar(500))
            success = false;
        cuenta.depositar(50);
        cuenta.retirar(30);
        if (cuenta.getSaldo() != 120)
            success = false;

        if (new Rectangulo(2, 3).calcularArea() != 6)
            success = false;
        if (new Circulo(1).calcularArea() != Math.PI)
            success = false;
        try {
            new Circulo(0);
            success = false;
        } catch (IllegalArgumentException e) {
        }

        Vehiculo auto = new Automovil("Nissan", "Versa", 4);
        Vehiculo moto = new Motocicleta("Yamaha", "V-Star", 250);
        if (!auto.mostrarInformacion().equals("Nissan Versa, puertas: 4"))
            success = false;
        if (!moto.mostrarInformacion().equals("Yamaha V-Star, cilindraje: 250"))
            success = false;

        ArrayList<Notificacion> notificaciones = new ArrayList<Notificacion>();
        notificaciones.add(new NotificacionCorreo("alumno@ejemplo.com"));
        notificaciones.add(new NotificacionConsola());
        for (Notificacion notificacion : notificaciones)
            notificacion.enviar("Hola");

        Biblioteca biblioteca = new Biblioteca();
        Usuario estudiante = new UsuarioEstudiante("Ana");
        Libro libro = new Libro("Java");
        if (!biblioteca.prestar(libro, estudiante) || biblioteca.prestar(libro, estudiante))
            success = false;
        biblioteca.prestar(new Libro("UML"), estudiante);
        if (biblioteca.prestar(new Libro("SQL"), estudiante))
            success = false;
        if (!biblioteca.devolver(libro, estudiante) || libro.isPrestado())
            success = false;
        if (new UsuarioProfesor("Luis").limitePrestamos() != 5)
            success = false;

        System.out.println(success);
    }
}
