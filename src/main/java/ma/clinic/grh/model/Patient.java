package ma.clinic.grh.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Document(collection = "patients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient {
    
    @Id
    private String id;
    
    @Indexed(unique = true)
    @NotBlank(message = "L'identifiant patient est obligatoire")
    private String patientId;
    
    @NotBlank(message = "Le nom complet est obligatoire")
    private String name;
    
    @NotBlank(message = "La date de naissance est obligatoire")
    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "Format de date invalide (YYYY-MM-DD)")
    private String dob; // Date of birth au format YYYY-MM-DD
    
    @NotBlank(message = "Le sexe est obligatoire")
    private String gender; // Homme, Femme
    
    @NotBlank(message = "Le numéro de téléphone est obligatoire")
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Format de téléphone invalide")
    private String phone;
    
    @Email(message = "Format d'email invalide")
    @NotBlank(message = "L'email est obligatoire")
    private String email;
    
    @NotBlank(message = "L'adresse est obligatoire")
    private String address;
}

