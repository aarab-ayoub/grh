package ma.clinic.grh.controller;

import ma.clinic.grh.model.Appointment;
import ma.clinic.grh.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
@Validated
public class AppointmentController {
    
    @Autowired
    private AppointmentService appointmentService;
    
    /**
     * Réserver un nouveau rendez-vous
     * POST /api/appointments
     */
    @PostMapping
    public ResponseEntity<?> reserverRendezVous(@Valid @RequestBody Appointment appointment) {
        try {
            Appointment nouveauRendezVous = appointmentService.reserverRendezVous(appointment);
            return ResponseEntity.status(HttpStatus.CREATED).body(nouveauRendezVous);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Erreur: " + e.getMessage());
        }
    }
    
    /**
     * Modifier un rendez-vous existant
     * PUT /api/appointments/{appointmentId}
     */
    @PutMapping("/{appointmentId}")
    public ResponseEntity<?> modifierRendezVous(
            @PathVariable String appointmentId,
            @Valid @RequestBody Appointment appointment) {
        try {
            Appointment rendezVousModifie = appointmentService.modifierRendezVous(appointmentId, appointment);
            return ResponseEntity.ok(rendezVousModifie);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Erreur: " + e.getMessage());
        }
    }
    
    /**
     * Annuler un rendez-vous
     * DELETE /api/appointments/{appointmentId}
     */
    @DeleteMapping("/{appointmentId}")
    public ResponseEntity<?> annulerRendezVous(@PathVariable String appointmentId) {
        try {
            appointmentService.annulerRendezVous(appointmentId);
            return ResponseEntity.ok("Rendez-vous annulé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Erreur: " + e.getMessage());
        }
    }
    
    /**
     * Rechercher un rendez-vous par son ID
     * GET /api/appointments/{appointmentId}
     */
    @GetMapping("/{appointmentId}")
    public ResponseEntity<?> rechercherRendezVousParId(@PathVariable String appointmentId) {
        Optional<Appointment> appointment = appointmentService.rechercherRendezVousParId(appointmentId);
        if (appointment.isPresent()) {
            return ResponseEntity.ok(appointment.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Rendez-vous non trouvé avec l'ID: " + appointmentId);
        }
    }
    
    /**
     * Afficher tous les rendez-vous d'un médecin
     * GET /api/appointments/medecin/{doctorId}
     */
    @GetMapping("/medecin/{doctorId}")
    public ResponseEntity<List<Appointment>> afficherRendezVousParMedecin(@PathVariable String doctorId) {
        List<Appointment> appointments = appointmentService.afficherRendezVousParMedecin(doctorId);
        return ResponseEntity.ok(appointments);
    }
    
    /**
     * Afficher tous les rendez-vous d'une date spécifique
     * GET /api/appointments/date/{date}
     */
    @GetMapping("/date/{date}")
    public ResponseEntity<List<Appointment>> afficherRendezVousParDate(@PathVariable String date) {
        List<Appointment> appointments = appointmentService.afficherRendezVousParDate(date);
        return ResponseEntity.ok(appointments);
    }
    
    /**
     * Trouver les créneaux disponibles pour un médecin à une date donnée
     * GET /api/appointments/creneaux-disponibles?doctorId=...&date=...
     */
    @GetMapping("/creneaux-disponibles")
    public ResponseEntity<?> trouverCreneauxDisponibles(
            @RequestParam String doctorId,
            @RequestParam String date) {
        try {
            List<String> creneaux = appointmentService.trouverCreneauxDisponibles(doctorId, date);
            return ResponseEntity.ok(creneaux);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Erreur: " + e.getMessage());
        }
    }
    
    /**
     * Obtenir l'historique des rendez-vous d'un patient
     * GET /api/appointments/patient/{patientId}
     */
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Appointment>> obtenirHistoriquePatient(@PathVariable String patientId) {
        List<Appointment> appointments = appointmentService.obtenirHistoriquePatient(patientId);
        return ResponseEntity.ok(appointments);
    }
    
    /**
     * Lister tous les rendez-vous
     * GET /api/appointments
     */
    @GetMapping
    public ResponseEntity<List<Appointment>> listerTousLesRendezVous() {
        // Retourner tous les rendez-vous via le service (si implémenté)
        List<Appointment> appointments = appointmentService.listerTousLesRendezVous();
        return ResponseEntity.ok(appointments);
    }
}

