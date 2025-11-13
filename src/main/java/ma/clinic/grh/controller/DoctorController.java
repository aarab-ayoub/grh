package ma.clinic.grh.controller;

import ma.clinic.grh.model.Doctor;
import ma.clinic.grh.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "*")
@Validated
public class DoctorController {
    
    @Autowired
    private DoctorService doctorService;
    
    /**
     * Créer un nouveau médecin
     * POST /api/doctors
     */
    @PostMapping
    public ResponseEntity<?> ajouterMedecin(@Valid @RequestBody Doctor doctor) {
        try {
            Doctor nouveauMedecin = doctorService.ajouterMedecin(doctor);
            return ResponseEntity.status(HttpStatus.CREATED).body(nouveauMedecin);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Erreur: " + e.getMessage());
        }
    }
    
    /**
     * Modifier un médecin existant
     * PUT /api/doctors/{doctorId}
     */
    @PutMapping("/{doctorId}")
    public ResponseEntity<?> modifierMedecin(
            @PathVariable String doctorId,
            @Valid @RequestBody Doctor doctor) {
        try {
            Doctor medecinModifie = doctorService.modifierMedecin(doctorId, doctor);
            return ResponseEntity.ok(medecinModifie);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Erreur: " + e.getMessage());
        }
    }
    
    /**
     * Supprimer un médecin
     * DELETE /api/doctors/{doctorId}
     */
    @DeleteMapping("/{doctorId}")
    public ResponseEntity<?> supprimerMedecin(@PathVariable String doctorId) {
        try {
            doctorService.supprimerMedecin(doctorId);
            return ResponseEntity.ok("Médecin supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Erreur: " + e.getMessage());
        }
    }
    
    /**
     * Rechercher un médecin par son ID
     * GET /api/doctors/{doctorId}
     */
    @GetMapping("/{doctorId}")
    public ResponseEntity<?> rechercherMedecinParId(@PathVariable String doctorId) {
        Optional<Doctor> doctor = doctorService.rechercherMedecinParId(doctorId);
        if (doctor.isPresent()) {
            return ResponseEntity.ok(doctor.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Médecin non trouvé avec l'ID: " + doctorId);
        }
    }
    
    /**
     * Rechercher des médecins par nom
     * GET /api/doctors/recherche/name?name=...
     */
    @GetMapping("/recherche/name")
    public ResponseEntity<List<Doctor>> rechercherMedecinParNom(@RequestParam String name) {
        List<Doctor> doctors = doctorService.rechercherMedecinParNom(name);
        return ResponseEntity.ok(doctors);
    }
    
    /**
     * Rechercher des médecins par spécialité
     * GET /api/doctors/recherche/specialite?specialization=...
     */
    @GetMapping("/recherche/specialite")
    public ResponseEntity<List<Doctor>> rechercherMedecinParSpecialite(@RequestParam String specialization) {
        List<Doctor> doctors = doctorService.rechercherMedecinParSpecialite(specialization);
        return ResponseEntity.ok(doctors);
    }
    
    /**
     * Lister tous les médecins
     * GET /api/doctors
     */
    @GetMapping
    public ResponseEntity<List<Doctor>> listerTousLesMedecins() {
        List<Doctor> doctors = doctorService.listerTousLesMedecins();
        return ResponseEntity.ok(doctors);
    }
}

