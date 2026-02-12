package main;

public class NotificacionTask implements Runnable {

    private String seguidor;
    private String publicacion;

    public NotificacionTask(String seguidor, String publicacion) {
        this.seguidor = seguidor;
        this.publicacion = publicacion;
    }

    @Override
    public void run() {
        try {
            System.out.println("Enviando notificación a " + seguidor);
            Thread.sleep(1000); // Simula tiempo de envío (red, base de datos, etc)
            System.out.println("✔ " + seguidor + " notificado de: " + publicacion);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

