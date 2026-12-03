package comerEscenario.beans;
public class Mano {
    private String accion;
    private String tipo;

    public Mano(String accion, String tipo) {
        this.accion = accion;
        this.tipo = tipo;
    }

    public String getAccion() {
        return accion;
    }

    public String getTipo() {
        return tipo;
    }
}
class NotificationService {
    // Método notifyAccion estático
    public static void notifyAccion(String action, String content, String utensil, String dish, String actor) {
        System.out.println("Accion notificada: " + action);
        // Aquí puedes agregar más lógica para manejar la notificación
    }
}