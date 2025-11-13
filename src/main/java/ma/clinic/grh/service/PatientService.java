package ma.clinic.grh.service;

import ma.clinic.grh.model.Patient;
import ma.clinic.grh.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    
    @Autowired
    private PatientRepository patientRepository;
    
    /**
     * Ajouter un nouveau patient
     */
    public Patient ajouterPatient(Patient patient) {
        // Générer un patient_id unique s'il n'est pas fourni
        if (patient.getPatientId() == null || patient.getPatientId().isEmpty()) {
            patient.setPatientId("P" + System.currentTimeMillis());
        }
        
        // Vérifier si le patient_id existe déjà
        if (patientRepository.findByPatientId(patient.getPatientId()).isPresent()) {
            throw new RuntimeException("Un patient avec l'ID " + patient.getPatientId() + " existe déjà");
        }
        
        return patientRepository.save(patient);
    }
    
    /**
     * Modifier un patient existant
     */
    public Patient modifierPatient(String patientId, Patient patientDetails) {
        Patient patient = rechercherPatientParId(patientId)
            .orElseThrow(() -> new RuntimeException("Patient non trouvé avec l'ID: " + patientId));
        
        patient.setName(patientDetails.getName());
        patient.setDob(patientDetails.getDob());
        patient.setGender(patientDetails.getGender());
        patient.setPhone(patientDetails.getPhone());
        patient.setEmail(patientDetails.getEmail());
        patient.setAddress(patientDetails.getAddress());
        
        return patientRepository.save(patient);
    }
    
    /**
     * Supprimer un patient
     */
    public void supprimerPatient(String patientId) {
        Patient patient = rechercherPatientParId(patientId)
            .orElseThrow(() -> new RuntimeException("Patient non trouvé avec l'ID: " + patientId));
        
        patientRepository.delete(patient);
    }
    
    /**
     * Rechercher un patient par son ID
     */
    public Optional<Patient> rechercherPatientParId(String patientId) {
        return patientRepository.findByPatientId(patientId);
    }
    
    /**
     * Rechercher des patients par nom
     */
    public List<Patient> rechercherPatientParNom(String name) {
        return patientRepository.findByNameContainingIgnoreCase(name);
    }
    
    /**
     * Lister tous les patients
     */
    public List<Patient> listerTousLesPatients() {
        return patientRepository.findAll();
    }
    
    /**
     * Rechercher un patient par email
     */
    public Optional<Patient> rechercherPatientParEmail(String email) {
        List<Patient> patients = patientRepository.findByEmail(email);
        return patients.isEmpty() ? Optional.empty() : Optional.of(patients.get(0));
    }
}

