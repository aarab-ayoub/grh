package ma.clinic.grh;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GrhApplication {

    public static void main(String[] args) {
        SpringApplication.run(GrhApplication.class, args);
        System.out.println("========================================");
        System.out.println("GRH - Gestionnaire de Rendez-vous Hospitaliers");
        System.out.println("Application démarrée avec succès!");
        System.out.println("API disponible sur: http://localhost:8080");
        System.out.println("========================================");
    }
}

