package ma.clinic.grh.controller;

import ma.clinic.grh.model.Patient;
import ma.clinic.grh.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*")
@Validated
public class PatientController {
    
    @Autowired
    private PatientService patientService;
    
    /**
     * Créer un nouveau patient
     * POST /api/patients
     */
    @PostMapping
    public ResponseEntity<?> ajouterPatient(@Valid @RequestBody Patient patient) {
        try {
            Patient nouveauPatient = patientService.ajouterPatient(patient);
            return ResponseEntity.status(HttpStatus.CREATED).body(nouveauPatient);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Erreur: " + e.getMessage());
        }
    }
    
    /**
     * Modifier un patient existant
     * PUT /api/patients/{patientId}
     */
    @PutMapping("/{patientId}")
    public ResponseEntity<?> modifierPatient(
            @PathVariable String patientId,
            @Valid @RequestBody Patient patient) {
        try {
            Patient patientModifie = patientService.modifierPatient(patientId, patient);
            return ResponseEntity.ok(patientModifie);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Erreur: " + e.getMessage());
        }
    }
    
    /**
     * Supprimer un patient
     * DELETE /api/patients/{patientId}
     */
    @DeleteMapping("/{patientId}")
    public ResponseEntity<?> supprimerPatient(@PathVariable String patientId) {
        try {
            patientService.supprimerPatient(patientId);
            return ResponseEntity.ok("Patient supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Erreur: " + e.getMessage());
        }
    }
    
    /**
     * Rechercher un patient par son ID
     * GET /api/patients/{patientId}
     */
    @GetMapping("/{patientId}")
    public ResponseEntity<?> rechercherPatientParId(@PathVariable String patientId) {
        Optional<Patient> patient = patientService.rechercherPatientParId(patientId);
        if (patient.isPresent()) {
            return ResponseEntity.ok(patient.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Patient non trouvé avec l'ID: " + patientId);
        }
    }
    
    /**
     * Rechercher des patients par nom
     * GET /api/patients/recherche?name=...
     */
    @GetMapping("/recherche")
    public ResponseEntity<List<Patient>> rechercherPatientParNom(@RequestParam String name) {
        List<Patient> patients = patientService.rechercherPatientParNom(name);
        return ResponseEntity.ok(patients);
    }
    
    /**
     * Lister tous les patients
     * GET /api/patients
     */
    @GetMapping
    public ResponseEntity<List<Patient>> listerTousLesPatients() {
        List<Patient> patients = patientService.listerTousLesPatients();
        return ResponseEntity.ok(patients);
    }
}

