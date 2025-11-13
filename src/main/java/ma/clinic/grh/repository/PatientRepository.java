package ma.clinic.grh.repository;

import ma.clinic.grh.model.Patient;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends MongoRepository<Patient, String> {
    
    Optional<Patient> findByPatientId(String patientId);
    
    @Query("{ 'name': { $regex: ?0, $options: 'i' } }")
    List<Patient> findByNameContainingIgnoreCase(String name);
    
    List<Patient> findByEmail(String email);
}

