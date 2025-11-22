package ma.clinic.grh.service;

import ma.clinic.grh.model.Appointment;
import ma.clinic.grh.model.Patient;
import ma.clinic.grh.model.Doctor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Service de notification (MOCK)
 * Simule l'envoi de notifications par email/SMS
 * Les notifications sont loggées dans la console
 */
@Service
public class NotificationService {
    
    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);
    
    /**
     * Envoyer une notification de confirmation de rendez-vous
     */
    public void envoyerConfirmationRendezVous(Appointment appointment, Patient patient, Doctor doctor) {
        String message = String.format(
            """
            ========================================
            📧 NOTIFICATION EMAIL (MOCK)
            ========================================
            À: %s <%s>
            Sujet: Confirmation de rendez-vous
            
            Bonjour %s,
            
            Votre rendez-vous a été confirmé:
            - Médecin: %s
            - Spécialité: %s
            - Date: %s
            - Heure: %s
            - Statut: %s
            
            Référence: %s
            
            Merci,
            GRH - Gestionnaire de Rendez-vous Hospitaliers
            ========================================
            """,
            patient.getName(), patient.getEmail(),
            patient.getName(),
            doctor.getName(),
            doctor.getSpecialization(),
            appointment.getDate(),
            appointment.getTime(),
            appointment.getStatus(),
            appointment.getAppointmentId()
        );
        
        logger.info(message);
        
        // Simulation SMS
        String sms = String.format(
            """
            ========================================
            📱 NOTIFICATION SMS (MOCK)
            ========================================
            À: %s
            Message: Rendez-vous confirmé le %s à %s avec %s. Ref: %s
            ========================================
            """,
            patient.getPhone(),
            appointment.getDate(),
            appointment.getTime(),
            doctor.getName(),
            appointment.getAppointmentId()
        );
        
        logger.info(sms);
    }
    
    /**
     * Envoyer une notification de modification de rendez-vous
     */
    public void envoyerModificationRendezVous(Appointment appointment, Patient patient, Doctor doctor) {
        String message = String.format(
            """
            ========================================
            📧 NOTIFICATION EMAIL (MOCK)
            ========================================
            À: %s <%s>
            Sujet: Modification de rendez-vous
            
            Bonjour %s,
            
            Votre rendez-vous a été modifié:
            - Médecin: %s
            - Nouvelle date: %s
            - Nouvelle heure: %s
            - Statut: %s
            
            Référence: %s
            
            Merci,
            GRH
            ========================================
            """,
            patient.getName(), patient.getEmail(),
            patient.getName(),
            doctor.getName(),
            appointment.getDate(),
            appointment.getTime(),
            appointment.getStatus(),
            appointment.getAppointmentId()
        );
        
        logger.info(message);
    }
    
    /**
     * Envoyer une notification d'annulation de rendez-vous
     */
    public void envoyerAnnulationRendezVous(Appointment appointment, Patient patient, Doctor doctor) {
        String message = String.format(
            """
            ========================================
            📧 NOTIFICATION EMAIL (MOCK)
            ========================================
            À: %s <%s>
            Sujet: Annulation de rendez-vous
            
            Bonjour %s,
            
            Votre rendez-vous a été annulé:
            - Médecin: %s
            - Date: %s
            - Heure: %s
            - Référence: %s
            
            Pour reprendre un rendez-vous, veuillez nous contacter.
            
            Merci,
            GRH
            ========================================
            """,
            patient.getName(), patient.getEmail(),
            patient.getName(),
            doctor.getName(),
            appointment.getDate(),
            appointment.getTime(),
            appointment.getAppointmentId()
        );
        
        logger.info(message);
    }
    
    /**
     * Envoyer un rappel de rendez-vous
     */
    public void envoyerRappelRendezVous(Appointment appointment, Patient patient, Doctor doctor) {
        String message = String.format(
            """
            ========================================
            📧 NOTIFICATION EMAIL (MOCK)
            ========================================
            À: %s <%s>
            Sujet: Rappel de rendez-vous - Demain
            
            Bonjour %s,
            
            Rappel: Vous avez un rendez-vous demain
            - Médecin: %s
            - Spécialité: %s
            - Date: %s
            - Heure: %s
            
            Merci de vous présenter 10 minutes avant l'heure.
            
            Référence: %s
            
            GRH
            ========================================
            """,
            patient.getName(), patient.getEmail(),
            patient.getName(),
            doctor.getName(),
            doctor.getSpecialization(),
            appointment.getDate(),
            appointment.getTime(),
            appointment.getAppointmentId()
        );
        
        logger.info(message);
    }
}
