package ma.clinic.grh.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import java.util.List;

@Document(collection = "doctors")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {
    
    @Id
    private String id;
    
    @Indexed(unique = true)
    @NotBlank(message = "L'identifiant médecin est obligatoire")
    private String doctorId;
    
    @NotBlank(message = "Le nom du médecin est obligatoire")
    private String name;
    
    @NotBlank(message = "La spécialité est obligatoire")
    private String specialization;
    
    @Email(message = "Format d'email invalide")
    @NotBlank(message = "L'email est obligatoire")
    private String email;
    
    @NotBlank(message = "Le numéro de téléphone est obligatoire")
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Format de téléphone invalide")
    private String phone;
    
    @NotEmpty(message = "Les jours de travail sont obligatoires")
    private List<String> workingDays; // Ex: ["Lundi", "Mardi", "Jeudi"]
}

