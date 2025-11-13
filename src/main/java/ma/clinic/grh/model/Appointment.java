package ma.clinic.grh.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Document(collection = "appointments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
    
    @Id
    private String id;
    
    @Indexed(unique = true)
    @NotBlank(message = "L'identifiant rendez-vous est obligatoire")
    private String appointmentId;
    
    @NotBlank(message = "L'identifiant patient est obligatoire")
    private String patientId;
    
    @NotBlank(message = "L'identifiant médecin est obligatoire")
    private String doctorId;
    
    @NotBlank(message = "La date est obligatoire")
    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "Format de date invalide (YYYY-MM-DD)")
    private String date; // Format YYYY-MM-DD
    
    @NotBlank(message = "L'heure est obligatoire")
    @Pattern(regexp = "^([0-1]?[0-9]|2[0-3]):[0-5][0-9]$", message = "Format d'heure invalide (HH:MM)")
    private String time; // Format HH:MM
    
    @NotBlank(message = "Le statut est obligatoire")
    private String status; // Planifié, Terminé, Annulé
    
    private String remarks;
    
    /**
     * Vérifie si le rendez-vous est passé
     */
    public boolean isPast() {
        try {
            LocalDate appointmentDate = LocalDate.parse(this.date, DateTimeFormatter.ISO_DATE);
            LocalDate today = LocalDate.now();
            return appointmentDate.isBefore(today) || 
                   (appointmentDate.isEqual(today) && isTimePast());
        } catch (Exception e) {
            return false;
        }
    }
    
    private boolean isTimePast() {
        try {
            String[] timeParts = this.time.split(":");
            int hour = Integer.parseInt(timeParts[0]);
            int minute = Integer.parseInt(timeParts[1]);
            java.time.LocalTime appointmentTime = java.time.LocalTime.of(hour, minute);
            return appointmentTime.isBefore(java.time.LocalTime.now());
        } catch (Exception e) {
            return false;
        }
    }
}

