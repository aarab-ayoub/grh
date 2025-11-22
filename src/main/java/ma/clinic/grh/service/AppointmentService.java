package ma.clinic.grh.service;

import ma.clinic.grh.model.Appointment;
import ma.clinic.grh.model.Doctor;
import ma.clinic.grh.model.Patient;
import ma.clinic.grh.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AppointmentService {
    
    @Autowired
    private AppointmentRepository appointmentRepository;
    
    @Autowired
    private PatientService patientService;
    
    @Autowired
    private DoctorService doctorService;
    
    @Autowired
    private NotificationService notificationService;
    
    // Créneaux horaires disponibles (peut être configuré)
    private static final String[] TIME_SLOTS = {
        "08:00", "08:30", "09:00", "09:30", "10:00", "10:30",
        "11:00", "11:30", "14:00", "14:30", "15:00", "15:30",
        "16:00", "16:30", "17:00", "17:30"
    };
    
    /**
     * Réserver un nouveau rendez-vous avec vérification de disponibilité
     */
    public Appointment reserverRendezVous(Appointment appointment) {
        // Vérifier que le patient existe
        patientService.rechercherPatientParId(appointment.getPatientId())
            .orElseThrow(() -> new RuntimeException("Patient non trouvé avec l'ID: " + appointment.getPatientId()));
        
        // Vérifier que le médecin existe
        Doctor doctor = doctorService.rechercherMedecinParId(appointment.getDoctorId())
            .orElseThrow(() -> new RuntimeException("Médecin non trouvé avec l'ID: " + appointment.getDoctorId()));
        
        // Vérifier la disponibilité du médecin
        if (!estDisponible(appointment.getDoctorId(), appointment.getDate(), appointment.getTime())) {
            throw new RuntimeException("Le créneau horaire n'est pas disponible pour ce médecin");
        }
        
        // Vérifier que le médecin travaille ce jour-là
        if (!medecinTravailleCeJour(doctor, appointment.getDate())) {
            throw new RuntimeException("Le médecin ne travaille pas ce jour-là");
        }
        
        // Générer un appointment_id unique s'il n'est pas fourni
        if (appointment.getAppointmentId() == null || appointment.getAppointmentId().isEmpty()) {
            appointment.setAppointmentId("A" + System.currentTimeMillis());
        }
        
        // Vérifier si l'appointment_id existe déjà
        if (appointmentRepository.findByAppointmentId(appointment.getAppointmentId()).isPresent()) {
            throw new RuntimeException("Un rendez-vous avec l'ID " + appointment.getAppointmentId() + " existe déjà");
        }
        
        // Définir le statut par défaut
        if (appointment.getStatus() == null || appointment.getStatus().isEmpty()) {
            appointment.setStatus("Planifié");
        }
        
        Appointment savedAppointment = appointmentRepository.save(appointment);
        
        // Envoyer notification de confirmation
        try {
            Patient patient = patientService.rechercherPatientParId(appointment.getPatientId()).orElse(null);
            if (patient != null && doctor != null) {
                notificationService.envoyerConfirmationRendezVous(savedAppointment, patient, doctor);
            }
        } catch (Exception e) {
            // Log error but don't fail the appointment creation
            System.err.println("Erreur lors de l'envoi de la notification: " + e.getMessage());
        }
        
        return savedAppointment;
    }
    
    /**
     * Modifier un rendez-vous existant
     */
    public Appointment modifierRendezVous(String appointmentId, Appointment appointmentDetails) {
        Appointment appointment = rechercherRendezVousParId(appointmentId)
            .orElseThrow(() -> new RuntimeException("Rendez-vous non trouvé avec l'ID: " + appointmentId));
        
        // Si la date ou l'heure change, vérifier la disponibilité
        if (!appointment.getDate().equals(appointmentDetails.getDate()) || 
            !appointment.getTime().equals(appointmentDetails.getTime())) {
            
            if (!estDisponible(appointmentDetails.getDoctorId(), 
                              appointmentDetails.getDate(), 
                              appointmentDetails.getTime())) {
                throw new RuntimeException("Le nouveau créneau horaire n'est pas disponible");
            }
        }
        
        appointment.setDate(appointmentDetails.getDate());
        appointment.setTime(appointmentDetails.getTime());
        appointment.setStatus(appointmentDetails.getStatus());
        appointment.setRemarks(appointmentDetails.getRemarks());
        
        Appointment savedAppointment = appointmentRepository.save(appointment);
        
        // Envoyer notification de modification
        try {
            Patient patient = patientService.rechercherPatientParId(appointment.getPatientId()).orElse(null);
            Doctor doctor = doctorService.rechercherMedecinParId(appointment.getDoctorId()).orElse(null);
            if (patient != null && doctor != null) {
                notificationService.envoyerModificationRendezVous(savedAppointment, patient, doctor);
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de l'envoi de la notification: " + e.getMessage());
        }
        
        return savedAppointment;
    }
    
    /**
     * Annuler un rendez-vous
     */
    public void annulerRendezVous(String appointmentId) {
        Appointment appointment = rechercherRendezVousParId(appointmentId)
            .orElseThrow(() -> new RuntimeException("Rendez-vous non trouvé avec l'ID: " + appointmentId));
        
        appointment.setStatus("Annulé");
        appointmentRepository.save(appointment);
        
        // Envoyer notification d'annulation
        try {
            Patient patient = patientService.rechercherPatientParId(appointment.getPatientId()).orElse(null);
            Doctor doctor = doctorService.rechercherMedecinParId(appointment.getDoctorId()).orElse(null);
            if (patient != null && doctor != null) {
                notificationService.envoyerAnnulationRendezVous(appointment, patient, doctor);
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de l'envoi de la notification: " + e.getMessage());
        }
    }
    
    /**
     * Afficher tous les rendez-vous d'un médecin
     */
    public List<Appointment> afficherRendezVousParMedecin(String doctorId) {
        return appointmentRepository.findByDoctorId(doctorId);
    }
    
    /**
     * Afficher tous les rendez-vous d'une date spécifique
     */
    public List<Appointment> afficherRendezVousParDate(String date) {
        return appointmentRepository.findByDate(date);
    }
    
    /**
     * Trouver les créneaux disponibles pour un médecin à une date donnée
     */
    public List<String> trouverCreneauxDisponibles(String doctorId, String date) {
        // Vérifier que le médecin existe
        Doctor doctor = doctorService.rechercherMedecinParId(doctorId)
            .orElseThrow(() -> new RuntimeException("Médecin non trouvé avec l'ID: " + doctorId));
        
        // Vérifier que le médecin travaille ce jour-là
        if (!medecinTravailleCeJour(doctor, date)) {
            return new ArrayList<>(); // Aucun créneau disponible
        }
        
        // Récupérer les rendez-vous existants pour ce médecin à cette date
        List<Appointment> existingAppointments = appointmentRepository
            .findActiveAppointmentsByDoctorAndDate(doctorId, date);
        
        List<String> occupiedSlots = existingAppointments.stream()
            .filter(apt -> !apt.getStatus().equals("Annulé"))
            .map(Appointment::getTime)
            .collect(Collectors.toList());
        
        // Filtrer les créneaux disponibles
        List<String> availableSlots = new ArrayList<>();
        for (String slot : TIME_SLOTS) {
            if (!occupiedSlots.contains(slot)) {
                availableSlots.add(slot);
            }
        }
        
        return availableSlots;
    }
    
    /**
     * Vérifier si un créneau est disponible
     */
    public boolean estDisponible(String doctorId, String date, String time) {
        Optional<Appointment> existing = appointmentRepository
            .findByDoctorIdAndDateAndTimeAndStatusNotCancelled(doctorId, date, time);
        
        return existing.isEmpty();
    }
    
    /**
     * Vérifier si le médecin travaille ce jour-là
     */
    private boolean medecinTravailleCeJour(Doctor doctor, String date) {
        try {
            LocalDate localDate = LocalDate.parse(date, DateTimeFormatter.ISO_DATE);
            DayOfWeek dayOfWeek = localDate.getDayOfWeek();
            
            String dayName = getDayNameInFrench(dayOfWeek);
            return doctor.getWorkingDays().contains(dayName);
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Convertir DayOfWeek en nom français
     */
    private String getDayNameInFrench(DayOfWeek dayOfWeek) {
        switch (dayOfWeek) {
            case MONDAY: return "Lundi";
            case TUESDAY: return "Mardi";
            case WEDNESDAY: return "Mercredi";
            case THURSDAY: return "Jeudi";
            case FRIDAY: return "Vendredi";
            case SATURDAY: return "Samedi";
            case SUNDAY: return "Dimanche";
            default: return "";
        }
    }
    
    /**
     * Rechercher un rendez-vous par son ID
     */
    public Optional<Appointment> rechercherRendezVousParId(String appointmentId) {
        return appointmentRepository.findByAppointmentId(appointmentId);
    }

    /**
     * Lister tous les rendez-vous
     */
    public List<Appointment> listerTousLesRendezVous() {
        return appointmentRepository.findAll();
    }
    
    /**
     * Marquer automatiquement les rendez-vous passés comme "Terminés"
     * Cette méthode est exécutée automatiquement chaque jour à minuit
     */
    @Scheduled(cron = "0 0 0 * * ?") // Tous les jours à minuit
    public void marquerRendezVousPasses() {
        List<Appointment> appointments = appointmentRepository.findByStatus("Planifié");
        
        for (Appointment appointment : appointments) {
            if (appointment.isPast()) {
                appointment.setStatus("Terminé");
                appointmentRepository.save(appointment);
            }
        }
    }
    
    /**
     * Compter le nombre de rendez-vous par médecin
     */
    public long compterRendezVousParMedecin(String doctorId) {
        return appointmentRepository.findByDoctorId(doctorId).size();
    }
    
    /**
     * Compter le nombre de rendez-vous par spécialité
     */
    public long compterRendezVousParSpecialite(String specialization) {
        List<Doctor> doctors = doctorService.rechercherMedecinParSpecialite(specialization);
        long count = 0;
        for (Doctor doctor : doctors) {
            count += appointmentRepository.findByDoctorId(doctor.getDoctorId()).size();
        }
        return count;
    }
    
    /**
     * Obtenir l'historique des rendez-vous d'un patient
     */
    public List<Appointment> obtenirHistoriquePatient(String patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }
    
    /**
     * Identifier les patients ayant effectué plusieurs visites récentes
     * @param days Nombre de jours à considérer comme "récent" (par défaut 30)
     * @param minVisits Nombre minimum de visites (par défaut 2)
     * @return Map avec patientId comme clé et nombre de visites comme valeur
     */
    public Map<String, Long> identifierPatientsFrequents(int days, int minVisits) {
        LocalDate cutoffDate = LocalDate.now().minusDays(days);
        
        // Récupérer tous les rendez-vous récents
        List<Appointment> recentAppointments = appointmentRepository.findAll().stream()
            .filter(apt -> {
                try {
                    LocalDate aptDate = LocalDate.parse(apt.getDate(), DateTimeFormatter.ISO_DATE);
                    return !aptDate.isBefore(cutoffDate) && 
                           !apt.getStatus().equals("Annulé");
                } catch (Exception e) {
                    return false;
                }
            })
            .collect(java.util.stream.Collectors.toList());
        
        // Compter les visites par patient
        Map<String, Long> patientVisits = recentAppointments.stream()
            .collect(java.util.stream.Collectors.groupingBy(
                Appointment::getPatientId,
                java.util.stream.Collectors.counting()
            ));
        
        // Filtrer ceux qui ont au moins minVisits visites
        return patientVisits.entrySet().stream()
            .filter(entry -> entry.getValue() >= minVisits)
            .collect(java.util.stream.Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue
            ));
    }
    
    /**
     * Identifier les patients ayant effectué plusieurs visites récentes (avec paramètres par défaut)
     */
    public Map<String, Long> identifierPatientsFrequents() {
        return identifierPatientsFrequents(30, 2);
    }
}

