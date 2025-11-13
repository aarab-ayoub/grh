package ma.clinic.grh.service;

import ma.clinic.grh.model.Doctor;
import ma.clinic.grh.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {
    
    @Autowired
    private DoctorRepository doctorRepository;
    
    /**
     * Ajouter un nouveau médecin
     */
    public Doctor ajouterMedecin(Doctor doctor) {
        // Générer un doctor_id unique s'il n'est pas fourni
        if (doctor.getDoctorId() == null || doctor.getDoctorId().isEmpty()) {
            doctor.setDoctorId("D" + System.currentTimeMillis());
        }
        
        // Vérifier si le doctor_id existe déjà
        if (doctorRepository.findByDoctorId(doctor.getDoctorId()).isPresent()) {
            throw new RuntimeException("Un médecin avec l'ID " + doctor.getDoctorId() + " existe déjà");
        }
        
        return doctorRepository.save(doctor);
    }
    
    /**
     * Modifier un médecin existant
     */
    public Doctor modifierMedecin(String doctorId, Doctor doctorDetails) {
        Doctor doctor = rechercherMedecinParId(doctorId)
            .orElseThrow(() -> new RuntimeException("Médecin non trouvé avec l'ID: " + doctorId));
        
        doctor.setName(doctorDetails.getName());
        doctor.setSpecialization(doctorDetails.getSpecialization());
        doctor.setEmail(doctorDetails.getEmail());
        doctor.setPhone(doctorDetails.getPhone());
        doctor.setWorkingDays(doctorDetails.getWorkingDays());
        
        return doctorRepository.save(doctor);
    }
    
    /**
     * Supprimer un médecin
     */
    public void supprimerMedecin(String doctorId) {
        Doctor doctor = rechercherMedecinParId(doctorId)
            .orElseThrow(() -> new RuntimeException("Médecin non trouvé avec l'ID: " + doctorId));
        
        doctorRepository.delete(doctor);
    }
    
    /**
     * Rechercher un médecin par son ID
     */
    public Optional<Doctor> rechercherMedecinParId(String doctorId) {
        return doctorRepository.findByDoctorId(doctorId);
    }
    
    /**
     * Rechercher des médecins par nom
     */
    public List<Doctor> rechercherMedecinParNom(String name) {
        return doctorRepository.findByNameContainingIgnoreCase(name);
    }
    
    /**
     * Rechercher des médecins par spécialité
     */
    public List<Doctor> rechercherMedecinParSpecialite(String specialization) {
        return doctorRepository.findBySpecializationContainingIgnoreCase(specialization);
    }
    
    /**
     * Lister tous les médecins
     */
    public List<Doctor> listerTousLesMedecins() {
        return doctorRepository.findAll();
    }
}

