package ma.clinic.grh.controller;

import ma.clinic.grh.model.Appointment;
import ma.clinic.grh.model.Doctor;
import ma.clinic.grh.model.Patient;
import ma.clinic.grh.service.AppointmentService;
import ma.clinic.grh.service.DoctorService;
import ma.clinic.grh.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Controller
public class WebController {
    
    @Autowired
    private PatientService patientService;
    
    @Autowired
    private DoctorService doctorService;
    
    @Autowired
    private AppointmentService appointmentService;
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "GRH - Accueil");
        return "index";
    }
    
    @GetMapping("/patients")
    public String patients(Model model) {
        List<Patient> patients = patientService.listerTousLesPatients();
        model.addAttribute("patients", patients);
        model.addAttribute("title", "Gestion des Patients");
        return "patients";
    }
    
    @GetMapping("/doctors")
    public String doctors(Model model) {
        List<Doctor> doctors = doctorService.listerTousLesMedecins();
        model.addAttribute("doctors", doctors);
        model.addAttribute("title", "Gestion des Médecins");
        return "doctors";
    }
    
    @GetMapping("/appointments")
    public String appointments(
            @RequestParam(required = false) String date,
            Model model) {
        String selectedDate = date != null ? date : java.time.LocalDate.now().toString();
        List<Appointment> appointments = appointmentService.afficherRendezVousParDate(selectedDate);
        List<Patient> patients = patientService.listerTousLesPatients();
        List<Doctor> doctors = doctorService.listerTousLesMedecins();
        
        model.addAttribute("appointments", appointments);
        model.addAttribute("patients", patients);
        model.addAttribute("doctors", doctors);
        model.addAttribute("selectedDate", selectedDate);
        model.addAttribute("title", "Gestion des Rendez-vous");
        return "appointments";
    }
    
    @PostMapping("/patients/add")
    @ResponseBody
    public Patient addPatient(@RequestBody Patient patient) {
        return patientService.ajouterPatient(patient);
    }
    
    @PostMapping("/doctors/add")
    @ResponseBody
    public Doctor addDoctor(@RequestBody Map<String, Object> data) {
        Doctor doctor = new Doctor();
        doctor.setDoctorId((String) data.get("doctorId"));
        doctor.setName((String) data.get("name"));
        doctor.setSpecialization((String) data.get("specialization"));
        doctor.setEmail((String) data.get("email"));
        doctor.setPhone((String) data.get("phone"));
        
    Object workingDaysObj = data.get("workingDays");
        if (workingDaysObj instanceof List) {
            @SuppressWarnings("unchecked")
            List<String> workingDays = (List<String>) workingDaysObj;
            doctor.setWorkingDays(workingDays);
        } else if (workingDaysObj instanceof String) {
            String workingDaysStr = (String) workingDaysObj;
            doctor.setWorkingDays(Arrays.asList(workingDaysStr.split(",")));
        }
        
        return doctorService.ajouterMedecin(doctor);
    }
    
    @PostMapping("/appointments/add")
    @ResponseBody
    public Appointment addAppointment(@RequestBody Appointment appointment) {
        return appointmentService.reserverRendezVous(appointment);
    }
    
    @GetMapping("/appointments/available-slots")
    @ResponseBody
    public List<String> getAvailableSlots(@RequestParam String doctorId, @RequestParam String date) {
        return appointmentService.trouverCreneauxDisponibles(doctorId, date);
    }
    
    // ========== PATIENTS ==========
    
    @GetMapping("/patients/search")
    public String searchPatients(@RequestParam(required = false) String name, Model model) {
        List<Patient> patients;
        if (name != null && !name.isEmpty()) {
            patients = patientService.rechercherPatientParNom(name);
        } else {
            patients = patientService.listerTousLesPatients();
        }
        model.addAttribute("patients", patients);
        model.addAttribute("title", "Recherche de Patients");
        model.addAttribute("searchTerm", name);
        return "patients";
    }
    
    @PutMapping("/patients/{patientId}")
    @ResponseBody
    public Patient updatePatient(@PathVariable String patientId, @RequestBody Patient patient) {
        return patientService.modifierPatient(patientId, patient);
    }
    
    @DeleteMapping("/patients/{patientId}")
    @ResponseBody
    public Map<String, String> deletePatient(@PathVariable String patientId) {
        patientService.supprimerPatient(patientId);
        return Map.of("message", "Patient supprimé avec succès");
    }
    
    // ========== DOCTORS ==========
    
    @GetMapping("/doctors/search")
    public String searchDoctors(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String specialization,
            Model model) {
        List<Doctor> doctors;
        if (specialization != null && !specialization.isEmpty()) {
            doctors = doctorService.rechercherMedecinParSpecialite(specialization);
        } else if (name != null && !name.isEmpty()) {
            doctors = doctorService.rechercherMedecinParNom(name);
        } else {
            doctors = doctorService.listerTousLesMedecins();
        }
        model.addAttribute("doctors", doctors);
        model.addAttribute("title", "Recherche de Médecins");
        return "doctors";
    }
    
    @PutMapping("/doctors/{doctorId}")
    @ResponseBody
    public Doctor updateDoctor(@PathVariable String doctorId, @RequestBody Map<String, Object> data) {
        Doctor doctor = new Doctor();
        doctor.setDoctorId((String) data.get("doctorId"));
        doctor.setName((String) data.get("name"));
        doctor.setSpecialization((String) data.get("specialization"));
        doctor.setEmail((String) data.get("email"));
        doctor.setPhone((String) data.get("phone"));
        
        Object workingDaysObj = data.get("workingDays");
        if (workingDaysObj instanceof List) {
            @SuppressWarnings("unchecked")
            List<String> workingDays = (List<String>) workingDaysObj;
            doctor.setWorkingDays(workingDays);
        } else if (workingDaysObj instanceof String) {
            String workingDaysStr = (String) workingDaysObj;
            doctor.setWorkingDays(Arrays.asList(workingDaysStr.split(",")));
        }
        
        return doctorService.modifierMedecin(doctorId, doctor);
    }
    
    @DeleteMapping("/doctors/{doctorId}")
    @ResponseBody
    public Map<String, String> deleteDoctor(@PathVariable String doctorId) {
        doctorService.supprimerMedecin(doctorId);
        return Map.of("message", "Médecin supprimé avec succès");
    }
    
    // ========== APPOINTMENTS ==========
    
    @PutMapping("/appointments/{appointmentId}")
    @ResponseBody
    public Appointment updateAppointment(@PathVariable String appointmentId, @RequestBody Appointment appointment) {
        return appointmentService.modifierRendezVous(appointmentId, appointment);
    }
    
    @DeleteMapping("/appointments/{appointmentId}")
    @ResponseBody
    public Map<String, String> cancelAppointment(@PathVariable String appointmentId) {
        appointmentService.annulerRendezVous(appointmentId);
        return Map.of("message", "Rendez-vous annulé avec succès");
    }
    
    // ========== REPORTS ==========
    
    @GetMapping("/reports")
    public String reports(Model model) {
        model.addAttribute("title", "Rapports et Statistiques");
        return "reports";
    }
    
    @GetMapping("/doctor-dashboard")
    public String doctorDashboard(Model model) {
        model.addAttribute("title", "Tableau de Bord Médecin");
        return "doctor-dashboard";
    }
    
    @GetMapping("/patient-portal")
    public String patientPortal(Model model) {
        model.addAttribute("title", "Portail Patient");
        return "patient-portal";
    }
}

