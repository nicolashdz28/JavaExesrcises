package Exercises;

public class NotificacionCorreo implements Notificacion {
    private String correo;

    public NotificacionCorreo(String correo) {
        this.correo = correo;
    }

    public void enviar(String mensaje) {
        System.out.println("Correo para " + correo + ": " + mensaje);
    }
}
