package main;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.List;
import java.util.Arrays;

public class RedSocial {

    public static void main(String[] args) {

        // Simulación de seguidores
        List<String> seguidores = Arrays.asList(
            "Ana", "Luis", "Carlos", "Marta", "Sofía",
            "Diego", "Elena", "Jorge", "Lucía", "Pedro"
        );

        String publicacion = "Omar publicó una nueva foto";

        // Pool de 5 hilos (como lo haría un backend real)
        ExecutorService pool = Executors.newFixedThreadPool(5);

        for (String seguidor : seguidores) {
            pool.execute(new NotificacionTask(seguidor, publicacion));
        }

        pool.shutdown();
    }
}
