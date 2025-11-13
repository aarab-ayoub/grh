package ma.clinic.grh.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

@Configuration
@EnableScheduling
public class SchedulingConfig {
    // Configuration pour activer la planification automatique des tâches
    // Permet l'exécution de @Scheduled dans AppointmentService
}

