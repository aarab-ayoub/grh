package ma.clinic.grh.repository;

import ma.clinic.grh.model.Doctor;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends MongoRepository<Doctor, String> {
    
    Optional<Doctor> findByDoctorId(String doctorId);
    
    @Query("{ 'name': { $regex: ?0, $options: 'i' } }")
    List<Doctor> findByNameContainingIgnoreCase(String name);
    
    List<Doctor> findBySpecialization(String specialization);
    
    @Query("{ 'specialization': { $regex: ?0, $options: 'i' } }")
    List<Doctor> findBySpecializationContainingIgnoreCase(String specialization);
}

