#!/bin/bash

# Script pour peupler la base de données avec des données de test
# Plus de 10 entrées pour chaque entité (patients, médecins, rendez-vous)

API_URL="http://localhost:8080/api"

echo "🚀 Démarrage du peuplement de la base de données..."
echo "================================================"

# Couleurs pour les messages
GREEN='\033[0;32m'
RED='\033[0;31m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Fonction pour afficher les messages de succès
success() {
    echo -e "${GREEN}✓${NC} $1"
}

# Fonction pour afficher les messages d'erreur
error() {
    echo -e "${RED}✗${NC} $1"
}

# Fonction pour afficher les messages d'information
info() {
    echo -e "${BLUE}ℹ${NC} $1"
}

# Vérifier si l'application est en cours d'exécution
info "Vérification de la connexion à l'API..."
if ! curl -s "$API_URL/patients" > /dev/null 2>&1; then
    error "L'application ne semble pas être en cours d'exécution sur http://localhost:8080"
    error "Veuillez démarrer l'application avec: mvn spring-boot:run"
    exit 1
fi
success "Connexion à l'API établie"
echo ""

# ==========================================
# 1. CRÉATION DES PATIENTS (15 patients)
# ==========================================
info "Création de 15 patients..."

patients=(
    '{"patientId":"P1001","name":"Ali Ben Omar","dob":"1990-08-21","gender":"Homme","phone":"+212600123456","email":"ali.benomar@example.com","address":"Casablanca, Maroc"}'
    '{"patientId":"P1002","name":"Fatima Zahra El Amrani","dob":"1985-03-15","gender":"Femme","phone":"+212611234567","email":"fatima.elamrani@example.com","address":"Rabat, Maroc"}'
    '{"patientId":"P1003","name":"Mohammed Tazi","dob":"1978-12-03","gender":"Homme","phone":"+212622345678","email":"mohammed.tazi@example.com","address":"Marrakech, Maroc"}'
    '{"patientId":"P1004","name":"Amina Berrada","dob":"1992-06-28","gender":"Femme","phone":"+212633456789","email":"amina.berrada@example.com","address":"Fès, Maroc"}'
    '{"patientId":"P1005","name":"Youssef Alaoui","dob":"1988-09-17","gender":"Homme","phone":"+212644567890","email":"youssef.alaoui@example.com","address":"Tanger, Maroc"}'
    '{"patientId":"P1006","name":"Khadija Mansouri","dob":"1995-01-22","gender":"Femme","phone":"+212655678901","email":"khadija.mansouri@example.com","address":"Agadir, Maroc"}'
    '{"patientId":"P1007","name":"Hassan Idrissi","dob":"1982-07-09","gender":"Homme","phone":"+212666789012","email":"hassan.idrissi@example.com","address":"Meknès, Maroc"}'
    '{"patientId":"P1008","name":"Salma Bennani","dob":"1993-11-30","gender":"Femme","phone":"+212677890123","email":"salma.bennani@example.com","address":"Oujda, Maroc"}'
    '{"patientId":"P1009","name":"Rachid Chakir","dob":"1975-04-14","gender":"Homme","phone":"+212688901234","email":"rachid.chakir@example.com","address":"Kenitra, Maroc"}'
    '{"patientId":"P1010","name":"Najat El Fassi","dob":"1991-10-25","gender":"Femme","phone":"+212699012345","email":"najat.elfassi@example.com","address":"Tétouan, Maroc"}'
    '{"patientId":"P1011","name":"Omar Benjelloun","dob":"1987-02-19","gender":"Homme","phone":"+212600111222","email":"omar.benjelloun@example.com","address":"Casablanca, Maroc"}'
    '{"patientId":"P1012","name":"Samira Azizi","dob":"1994-08-07","gender":"Femme","phone":"+212611222333","email":"samira.azizi@example.com","address":"Rabat, Maroc"}'
    '{"patientId":"P1013","name":"Karim Lahlou","dob":"1980-05-12","gender":"Homme","phone":"+212622333444","email":"karim.lahlou@example.com","address":"Marrakech, Maroc"}'
    '{"patientId":"P1014","name":"Meriem Kadiri","dob":"1996-12-01","gender":"Femme","phone":"+212633444555","email":"meriem.kadiri@example.com","address":"Fès, Maroc"}'
    '{"patientId":"P1015","name":"Amine Saber","dob":"1989-03-24","gender":"Homme","phone":"+212644555666","email":"amine.saber@example.com","address":"Tanger, Maroc"}'
)

for patient in "${patients[@]}"; do
    if curl -s -X POST "$API_URL/patients" \
        -H "Content-Type: application/json" \
        -d "$patient" > /dev/null 2>&1; then
        success "Patient créé: $(echo $patient | grep -o '"name":"[^"]*"' | cut -d'"' -f4)"
    else
        error "Erreur lors de la création du patient"
    fi
done
echo ""

# ==========================================
# 2. CRÉATION DES MÉDECINS (12 médecins)
# ==========================================
info "Création de 12 médecins..."

doctors=(
    '{"doctorId":"D2001","name":"Dr. Laila Kharraz","specialization":"Dermatologie","email":"lkharraz@clinic.ma","phone":"+212612345678","workingDays":["Lundi","Mardi","Jeudi"]}'
    '{"doctorId":"D2002","name":"Dr. Ahmed Bennis","specialization":"Cardiologie","email":"abennis@clinic.ma","phone":"+212623456789","workingDays":["Lundi","Mercredi","Vendredi"]}'
    '{"doctorId":"D2003","name":"Dr. Sarah El Khattabi","specialization":"Pédiatrie","email":"selkhattabi@clinic.ma","phone":"+212634567890","workingDays":["Mardi","Jeudi","Samedi"]}'
    '{"doctorId":"D2004","name":"Dr. Mehdi Alami","specialization":"Orthopédie","email":"malami@clinic.ma","phone":"+212645678901","workingDays":["Lundi","Mercredi","Jeudi"]}'
    '{"doctorId":"D2005","name":"Dr. Zineb Tounsi","specialization":"Gynécologie","email":"ztounsi@clinic.ma","phone":"+212656789012","workingDays":["Mardi","Mercredi","Vendredi"]}'
    '{"doctorId":"D2006","name":"Dr. Hicham Berrada","specialization":"ORL","email":"hberrada@clinic.ma","phone":"+212667890123","workingDays":["Lundi","Jeudi","Samedi"]}'
    '{"doctorId":"D2007","name":"Dr. Nadia Filali","specialization":"Ophtalmologie","email":"nfilali@clinic.ma","phone":"+212678901234","workingDays":["Mardi","Mercredi","Jeudi"]}'
    '{"doctorId":"D2008","name":"Dr. Kamal Zouaoui","specialization":"Neurologie","email":"kzouaoui@clinic.ma","phone":"+212689012345","workingDays":["Lundi","Mercredi","Vendredi"]}'
    '{"doctorId":"D2009","name":"Dr. Imane Chraibi","specialization":"Psychiatrie","email":"ichraibi@clinic.ma","phone":"+212690123456","workingDays":["Mardi","Jeudi","Samedi"]}'
    '{"doctorId":"D2010","name":"Dr. Youssef Ouazzani","specialization":"Radiologie","email":"youazzani@clinic.ma","phone":"+212601234567","workingDays":["Lundi","Mardi","Mercredi"]}'
    '{"doctorId":"D2011","name":"Dr. Houda Benjelloun","specialization":"Dentiste","email":"hbenjelloun@clinic.ma","phone":"+212612345670","workingDays":["Jeudi","Vendredi","Samedi"]}'
    '{"doctorId":"D2012","name":"Dr. Tarik Mansouri","specialization":"Médecine générale","email":"tmansouri@clinic.ma","phone":"+212623456781","workingDays":["Lundi","Mardi","Mercredi","Jeudi","Vendredi"]}'
)

for doctor in "${doctors[@]}"; do
    if curl -s -X POST "$API_URL/doctors" \
        -H "Content-Type: application/json" \
        -d "$doctor" > /dev/null 2>&1; then
        success "Médecin créé: $(echo $doctor | grep -o '"name":"[^"]*"' | cut -d'"' -f4)"
    else
        error "Erreur lors de la création du médecin"
    fi
done
echo ""

# ==========================================
# 3. CRÉATION DES RENDEZ-VOUS (20 rendez-vous)
# ==========================================
info "Création de 20 rendez-vous..."

appointments=(
    '{"appointmentId":"A3001","patientId":"P1001","doctorId":"D2001","date":"2025-11-24","time":"09:00","status":"Planifié","remarks":"Consultation dermatologique"}'
    '{"appointmentId":"A3002","patientId":"P1002","doctorId":"D2002","date":"2025-11-24","time":"10:00","status":"Planifié","remarks":"Contrôle cardiaque"}'
    '{"appointmentId":"A3003","patientId":"P1003","doctorId":"D2003","date":"2025-11-25","time":"09:30","status":"Planifié","remarks":"Vaccination enfant"}'
    '{"appointmentId":"A3004","patientId":"P1004","doctorId":"D2004","date":"2025-11-25","time":"11:00","status":"Planifié","remarks":"Douleur au genou"}'
    '{"appointmentId":"A3005","patientId":"P1005","doctorId":"D2005","date":"2025-11-26","time":"14:00","status":"Planifié","remarks":"Consultation prénatale"}'
    '{"appointmentId":"A3006","patientId":"P1006","doctorId":"D2006","date":"2025-11-26","time":"10:30","status":"Planifié","remarks":"Problème auditif"}'
    '{"appointmentId":"A3007","patientId":"P1007","doctorId":"D2007","date":"2025-11-27","time":"09:00","status":"Planifié","remarks":"Examen de la vue"}'
    '{"appointmentId":"A3008","patientId":"P1008","doctorId":"D2008","date":"2025-11-27","time":"15:30","status":"Planifié","remarks":"Migraines fréquentes"}'
    '{"appointmentId":"A3009","patientId":"P1009","doctorId":"D2009","date":"2025-11-28","time":"11:00","status":"Planifié","remarks":"Suivi psychologique"}'
    '{"appointmentId":"A3010","patientId":"P1010","doctorId":"D2010","date":"2025-11-28","time":"14:30","status":"Planifié","remarks":"Radio thoracique"}'
    '{"appointmentId":"A3011","patientId":"P1011","doctorId":"D2011","date":"2025-11-29","time":"09:30","status":"Planifié","remarks":"Détartrage dentaire"}'
    '{"appointmentId":"A3012","patientId":"P1012","doctorId":"D2012","date":"2025-11-29","time":"10:00","status":"Planifié","remarks":"Consultation générale"}'
    '{"appointmentId":"A3013","patientId":"P1013","doctorId":"D2001","date":"2025-11-25","time":"14:00","status":"Planifié","remarks":"Traitement acné"}'
    '{"appointmentId":"A3014","patientId":"P1014","doctorId":"D2002","date":"2025-11-26","time":"09:00","status":"Planifié","remarks":"ECG de contrôle"}'
    '{"appointmentId":"A3015","patientId":"P1015","doctorId":"D2003","date":"2025-11-27","time":"10:30","status":"Planifié","remarks":"Consultation pédiatrique"}'
    '{"appointmentId":"A3016","patientId":"P1001","doctorId":"D2004","date":"2025-11-28","time":"09:00","status":"Planifié","remarks":"Douleur dorsale"}'
    '{"appointmentId":"A3017","patientId":"P1002","doctorId":"D2005","date":"2025-11-29","time":"15:00","status":"Planifié","remarks":"Suivi gynécologique"}'
    '{"appointmentId":"A3018","patientId":"P1003","doctorId":"D2012","date":"2025-11-25","time":"11:30","status":"Planifié","remarks":"Grippe et fatigue"}'
    '{"appointmentId":"A3019","patientId":"P1004","doctorId":"D2007","date":"2025-11-26","time":"16:00","status":"Planifié","remarks":"Lunettes de vue"}'
    '{"appointmentId":"A3020","patientId":"P1005","doctorId":"D2008","date":"2025-11-27","time":"13:00","status":"Planifié","remarks":"Consultation neurologique"}'
)

for appointment in "${appointments[@]}"; do
    if curl -s -X POST "$API_URL/appointments" \
        -H "Content-Type: application/json" \
        -d "$appointment" > /dev/null 2>&1; then
        success "Rendez-vous créé: $(echo $appointment | grep -o '"appointmentId":"[^"]*"' | cut -d'"' -f4)"
    else
        error "Erreur lors de la création du rendez-vous"
    fi
done
echo ""

# ==========================================
# RÉSUMÉ
# ==========================================
echo "done"