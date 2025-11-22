package ma.clinic.grh.controller;

import ma.clinic.grh.model.Appointment;
import ma.clinic.grh.model.Patient;
import ma.clinic.grh.model.Doctor;
import ma.clinic.grh.service.AppointmentService;
import ma.clinic.grh.service.PatientService;
import ma.clinic.grh.service.DoctorService;
import ma.clinic.grh.service.ExportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*")
public class ReportController {
    
    @Autowired
    private AppointmentService appointmentService;
    
    @Autowired
    private PatientService patientService;
    
    @Autowired
    private DoctorService doctorService;
    
    @Autowired
    private ExportService exportService;
    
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
    
    /**
     * Exporter les rendez-vous en Excel
     * GET /api/reports/export/appointments/excel?date=...
     */
    @GetMapping("/export/appointments/excel")
    public ResponseEntity<byte[]> exporterRendezVousExcel(@RequestParam(required = false) String date) {
        try {
            List<Appointment> appointments;
            if (date != null && !date.isEmpty()) {
                appointments = appointmentService.afficherRendezVousParDate(date);
            } else {
                appointments = appointmentService.listerTousLesRendezVous();
            }
            
            byte[] excelFile = exportService.exporterRendezVousExcel(appointments);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            String filename = date != null ? "rendez-vous-" + date + ".xlsx" : "rendez-vous.xlsx";
            headers.setContentDispositionFormData("attachment", filename);
            
            return new ResponseEntity<>(excelFile, headers, HttpStatus.OK);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Exporter tous les patients en Excel
     * GET /api/reports/export/patients/excel
     */
    @GetMapping("/export/patients/excel")
    public ResponseEntity<byte[]> exporterPatientsExcel() {
        try {
            List<Patient> patients = patientService.listerTousLesPatients();
            byte[] excelFile = exportService.exporterPatientsExcel(patients);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            headers.setContentDispositionFormData("attachment", "patients.xlsx");
            
            return new ResponseEntity<>(excelFile, headers, HttpStatus.OK);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Exporter tous les médecins en Excel
     * GET /api/reports/export/doctors/excel
     */
    @GetMapping("/export/doctors/excel")
    public ResponseEntity<byte[]> exporterMedecinsExcel() {
        try {
            List<Doctor> doctors = doctorService.listerTousLesMedecins();
            byte[] excelFile = exportService.exporterMedecinsExcel(doctors);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            headers.setContentDispositionFormData("attachment", "medecins.xlsx");
            
            return new ResponseEntity<>(excelFile, headers, HttpStatus.OK);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}

