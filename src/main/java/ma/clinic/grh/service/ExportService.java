package ma.clinic.grh.service;

import ma.clinic.grh.model.Appointment;
import ma.clinic.grh.model.Doctor;
import ma.clinic.grh.model.Patient;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

/**
 * Service d'export de rapports (Excel)
 */
@Service
public class ExportService {
    
    @Autowired
    private PatientService patientService;
    
    @Autowired
    private DoctorService doctorService;
    
    /**
     * Exporter la liste des rendez-vous en Excel
     */
    public byte[] exporterRendezVousExcel(List<Appointment> appointments) throws IOException {
        try (Workbook workbook = new XSSFWorkbook(); 
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            
            Sheet sheet = workbook.createSheet("Rendez-vous");
            
            // Style pour l'en-tête
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setFontHeightInPoints((short) 12);
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            
            // Créer l'en-tête
            Row headerRow = sheet.createRow(0);
            String[] columns = {"ID", "Patient", "Médecin", "Spécialité", "Date", "Heure", "Statut", "Remarques"};
            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(headerStyle);
            }
            
            // Remplir les données
            int rowNum = 1;
            for (Appointment appointment : appointments) {
                Row row = sheet.createRow(rowNum++);
                
                row.createCell(0).setCellValue(appointment.getAppointmentId());
                
                // Récupérer le nom du patient
                Patient patient = patientService.rechercherPatientParId(appointment.getPatientId()).orElse(null);
                row.createCell(1).setCellValue(patient != null ? patient.getName() : appointment.getPatientId());
                
                // Récupérer le nom et la spécialité du médecin
                Doctor doctor = doctorService.rechercherMedecinParId(appointment.getDoctorId()).orElse(null);
                row.createCell(2).setCellValue(doctor != null ? doctor.getName() : appointment.getDoctorId());
                row.createCell(3).setCellValue(doctor != null ? doctor.getSpecialization() : "N/A");
                
                row.createCell(4).setCellValue(appointment.getDate());
                row.createCell(5).setCellValue(appointment.getTime());
                row.createCell(6).setCellValue(appointment.getStatus());
                row.createCell(7).setCellValue(appointment.getRemarks() != null ? appointment.getRemarks() : "");
            }
            
            // Auto-size les colonnes
            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }
            
            workbook.write(out);
            return out.toByteArray();
        }
    }
    
    /**
     * Exporter la liste des patients en Excel
     */
    public byte[] exporterPatientsExcel(List<Patient> patients) throws IOException {
        try (Workbook workbook = new XSSFWorkbook(); 
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            
            Sheet sheet = workbook.createSheet("Patients");
            
            // Style pour l'en-tête
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            
            // Créer l'en-tête
            Row headerRow = sheet.createRow(0);
            String[] columns = {"ID", "Nom", "Date de naissance", "Sexe", "Téléphone", "Email", "Adresse"};
            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(headerStyle);
            }
            
            // Remplir les données
            int rowNum = 1;
            for (Patient patient : patients) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(patient.getPatientId());
                row.createCell(1).setCellValue(patient.getName());
                row.createCell(2).setCellValue(patient.getDob());
                row.createCell(3).setCellValue(patient.getGender());
                row.createCell(4).setCellValue(patient.getPhone());
                row.createCell(5).setCellValue(patient.getEmail());
                row.createCell(6).setCellValue(patient.getAddress());
            }
            
            // Auto-size les colonnes
            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }
            
            workbook.write(out);
            return out.toByteArray();
        }
    }
    
    /**
     * Exporter la liste des médecins en Excel
     */
    public byte[] exporterMedecinsExcel(List<Doctor> doctors) throws IOException {
        try (Workbook workbook = new XSSFWorkbook(); 
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            
            Sheet sheet = workbook.createSheet("Médecins");
            
            // Style pour l'en-tête
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(IndexedColors.LIGHT_ORANGE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            
            // Créer l'en-tête
            Row headerRow = sheet.createRow(0);
            String[] columns = {"ID", "Nom", "Spécialité", "Email", "Téléphone", "Jours de travail"};
            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(headerStyle);
            }
            
            // Remplir les données
            int rowNum = 1;
            for (Doctor doctor : doctors) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(doctor.getDoctorId());
                row.createCell(1).setCellValue(doctor.getName());
                row.createCell(2).setCellValue(doctor.getSpecialization());
                row.createCell(3).setCellValue(doctor.getEmail());
                row.createCell(4).setCellValue(doctor.getPhone());
                row.createCell(5).setCellValue(doctor.getWorkingDays() != null ? String.join(", ", doctor.getWorkingDays()) : "");
            }
            
            // Auto-size les colonnes
            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }
            
            workbook.write(out);
            return out.toByteArray();
        }
    }
}
