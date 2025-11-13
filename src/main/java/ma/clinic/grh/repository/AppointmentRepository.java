package ma.clinic.grh.repository;

import ma.clinic.grh.model.Appointment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepository extends MongoRepository<Appointment, String> {
    
    Optional<Appointment> findByAppointmentId(String appointmentId);
    
    List<Appointment> findByDoctorId(String doctorId);
    
    List<Appointment> findByPatientId(String patientId);
    
    List<Appointment> findByDate(String date);
    
    List<Appointment> findByDoctorIdAndDate(String doctorId, String date);
    
    @Query("{ 'doctorId': ?0, 'date': ?1, 'time': ?2, 'status': { $ne: 'Annulé' } }")
    Optional<Appointment> findByDoctorIdAndDateAndTimeAndStatusNotCancelled(
        String doctorId, String date, String time);
    
    @Query("{ 'doctorId': ?0, 'date': ?1, 'status': { $in: ['Planifié', 'Terminé'] } }")
    List<Appointment> findActiveAppointmentsByDoctorAndDate(String doctorId, String date);
    
    @Query("{ 'status': ?0 }")
    List<Appointment> findByStatus(String status);
}

