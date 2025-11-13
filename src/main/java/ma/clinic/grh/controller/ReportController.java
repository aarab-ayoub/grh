package ma.clinic.grh.controller;

import ma.clinic.grh.model.Appointment;
import ma.clinic.grh.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*")
public class ReportController {
    
    @Autowired
    private AppointmentService appointmentService;
    
    /**
     * Générer la liste de tous les rendez-vous pour un jour donné
     * GET /api/reports/rendez-vous-jour?date=...
     */
    @GetMapping("/rendez-vous-jour")
    public ResponseEntity<List<Appointment>> rendezVousParJour(@RequestParam String date) {
        List<Appointment> appointments = appointmentService.afficherRendezVousParDate(date);
        return ResponseEntity.ok(appointments);
    }
    
    /**
     * Compter le nombre total de rendez-vous par médecin
     * GET /api/reports/count/medecin/{doctorId}
     */
    @GetMapping("/count/medecin/{doctorId}")
    public ResponseEntity<Map<String, Object>> compterRendezVousParMedecin(@PathVariable String doctorId) {
        long count = appointmentService.compterRendezVousParMedecin(doctorId);
        Map<String, Object> response = new HashMap<>();
        response.put("doctorId", doctorId);
        response.put("totalAppointments", count);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Compter le nombre total de rendez-vous par spécialité
     * GET /api/reports/count/specialite?specialization=...
     */
    @GetMapping("/count/specialite")
    public ResponseEntity<Map<String, Object>> compterRendezVousParSpecialite(@RequestParam String specialization) {
        long count = appointmentService.compterRendezVousParSpecialite(specialization);
        Map<String, Object> response = new HashMap<>();
        response.put("specialization", specialization);
        response.put("totalAppointments", count);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtenir les statistiques générales
     * GET /api/reports/statistiques
     */
    @GetMapping("/statistiques")
    public ResponseEntity<Map<String, Object>> obtenirStatistiques() {
        Map<String, Object> stats = new HashMap<>();
        // Cette méthode peut être étendue pour inclure plus de statistiques
        stats.put("message", "Statistiques disponibles via les autres endpoints");
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Identifier les patients ayant effectué plusieurs visites récentes
     * GET /api/reports/patients-frequents?days=30&minVisits=2
     */
    @GetMapping("/patients-frequents")
    public ResponseEntity<Map<String, Long>> identifierPatientsFrequents(
            @RequestParam(required = false, defaultValue = "30") int days,
            @RequestParam(required = false, defaultValue = "2") int minVisits) {
        Map<String, Long> patients = appointmentService.identifierPatientsFrequents(days, minVisits);
        return ResponseEntity.ok(patients);
    }
}

