# Exemples d'utilisation de l'API GRH

Ce document contient des exemples pratiques pour tester l'API REST du Gestionnaire de Rendez-vous Hospitaliers.

## Prérequis

- L'application doit être démarrée sur `http://localhost:8080`
- MongoDB doit être en cours d'exécution
- Utilisez `curl`, Postman, ou tout autre client HTTP

## 1. Gestion des Patients

### Créer un patient

```bash
curl -X POST http://localhost:8080/api/patients \
  -H "Content-Type: application/json" \
  -d '{
    "patientId": "P1001",
    "name": "Ali Ben Omar",
    "dob": "1990-08-21",
    "gender": "Homme",
    "phone": "+212600123456",
    "email": "ali.benomar@example.com",
    "address": "Casablanca, Maroc"
  }'
```

### Créer un autre patient

```bash
curl -X POST http://localhost:8080/api/patients \
  -H "Content-Type: application/json" \
  -d '{
    "patientId": "P1002",
    "name": "Fatima Alami",
    "dob": "1985-03-15",
    "gender": "Femme",
    "phone": "+212612345678",
    "email": "fatima.alami@example.com",
    "address": "Rabat, Maroc"
  }'
```

### Lister tous les patients

```bash
curl -X GET http://localhost:8080/api/patients
```

### Rechercher un patient par ID

```bash
curl -X GET http://localhost:8080/api/patients/P1001
```

### Rechercher des patients par nom

```bash
curl -X GET "http://localhost:8080/api/patients/recherche?name=Ali"
```

### Modifier un patient

```bash
curl -X PUT http://localhost:8080/api/patients/P1001 \
  -H "Content-Type: application/json" \
  -d '{
    "patientId": "P1001",
    "name": "Ali Ben Omar",
    "dob": "1990-08-21",
    "gender": "Homme",
    "phone": "+212600123999",
    "email": "ali.benomar.new@example.com",
    "address": "Casablanca, Maroc - Nouvelle adresse"
  }'
```

### Supprimer un patient

```bash
curl -X DELETE http://localhost:8080/api/patients/P1001
```

## 2. Gestion des Médecins

### Créer un médecin

```bash
curl -X POST http://localhost:8080/api/doctors \
  -H "Content-Type: application/json" \
  -d '{
    "doctorId": "D2001",
    "name": "Dr. Laila Kharraz",
    "specialization": "Dermatologie",
    "email": "lkharraz@clinic.ma",
    "phone": "+212612345678",
    "workingDays": ["Lundi", "Mardi", "Jeudi"]
  }'
```

### Créer un autre médecin

```bash
curl -X POST http://localhost:8080/api/doctors \
  -H "Content-Type: application/json" \
  -d '{
    "doctorId": "D2002",
    "name": "Dr. Ahmed Benali",
    "specialization": "Cardiologie",
    "email": "abenali@clinic.ma",
    "phone": "+212623456789",
    "workingDays": ["Lundi", "Mercredi", "Vendredi"]
  }'
```

### Lister tous les médecins

```bash
curl -X GET http://localhost:8080/api/doctors
```

### Rechercher un médecin par ID

```bash
curl -X GET http://localhost:8080/api/doctors/D2001
```

### Rechercher des médecins par nom

```bash
curl -X GET "http://localhost:8080/api/doctors/recherche/name?name=Laila"
```

### Rechercher des médecins par spécialité

```bash
curl -X GET "http://localhost:8080/api/doctors/recherche/specialite?specialization=Dermatologie"
```

### Modifier un médecin

```bash
curl -X PUT http://localhost:8080/api/doctors/D2001 \
  -H "Content-Type: application/json" \
  -d '{
    "doctorId": "D2001",
    "name": "Dr. Laila Kharraz",
    "specialization": "Dermatologie",
    "email": "lkharraz@clinic.ma",
    "phone": "+212612345999",
    "workingDays": ["Lundi", "Mardi", "Jeudi", "Vendredi"]
  }'
```

## 3. Gestion des Rendez-vous

### Vérifier les créneaux disponibles

Avant de réserver, vérifiez les créneaux disponibles :

```bash
curl -X GET "http://localhost:8080/api/appointments/creneaux-disponibles?doctorId=D2001&date=2025-11-10"
```

### Réserver un rendez-vous

```bash
curl -X POST http://localhost:8080/api/appointments \
  -H "Content-Type: application/json" \
  -d '{
    "appointmentId": "A3001",
    "patientId": "P1001",
    "doctorId": "D2001",
    "date": "2025-11-10",
    "time": "10:30",
    "status": "Planifié",
    "remarks": "Contrôle dermatologique"
  }'
```

### Réserver un autre rendez-vous

```bash
curl -X POST http://localhost:8080/api/appointments \
  -H "Content-Type: application/json" \
  -d '{
    "appointmentId": "A3002",
    "patientId": "P1002",
    "doctorId": "D2001",
    "date": "2025-11-10",
    "time": "11:00",
    "status": "Planifié",
    "remarks": "Consultation"
  }'
```

### Tenter de réserver un créneau déjà pris (doit échouer)

```bash
curl -X POST http://localhost:8080/api/appointments \
  -H "Content-Type: application/json" \
  -d '{
    "appointmentId": "A3003",
    "patientId": "P1002",
    "doctorId": "D2001",
    "date": "2025-11-10",
    "time": "10:30",
    "status": "Planifié",
    "remarks": "Tentative de double réservation"
  }'
```

### Lister tous les rendez-vous d'un médecin

```bash
curl -X GET http://localhost:8080/api/appointments/medecin/D2001
```

### Lister tous les rendez-vous d'une date

```bash
curl -X GET http://localhost:8080/api/appointments/date/2025-11-10
```

### Obtenir l'historique d'un patient

```bash
curl -X GET http://localhost:8080/api/appointments/patient/P1001
```

### Modifier un rendez-vous

```bash
curl -X PUT http://localhost:8080/api/appointments/A3001 \
  -H "Content-Type: application/json" \
  -d '{
    "appointmentId": "A3001",
    "patientId": "P1001",
    "doctorId": "D2001",
    "date": "2025-11-10",
    "time": "14:00",
    "status": "Planifié",
    "remarks": "Contrôle dermatologique - Horaire modifié"
  }'
```

### Annuler un rendez-vous

```bash
curl -X DELETE http://localhost:8080/api/appointments/A3001
```

## 4. Rapports et Statistiques

### Obtenir tous les rendez-vous d'un jour

```bash
curl -X GET "http://localhost:8080/api/reports/rendez-vous-jour?date=2025-11-10"
```

### Compter les rendez-vous d'un médecin

```bash
curl -X GET http://localhost:8080/api/reports/count/medecin/D2001
```

### Compter les rendez-vous par spécialité

```bash
curl -X GET "http://localhost:8080/api/reports/count/specialite?specialization=Dermatologie"
```

## 5. Scénario complet

Voici un scénario complet pour tester toutes les fonctionnalités :

```bash
# 1. Créer un patient
curl -X POST http://localhost:8080/api/patients \
  -H "Content-Type: application/json" \
  -d '{"patientId":"P1001","name":"Ali Ben Omar","dob":"1990-08-21","gender":"Homme","phone":"+212600123456","email":"ali@example.com","address":"Casablanca"}'

# 2. Créer un médecin
curl -X POST http://localhost:8080/api/doctors \
  -H "Content-Type: application/json" \
  -d '{"doctorId":"D2001","name":"Dr. Laila Kharraz","specialization":"Dermatologie","email":"lkharraz@clinic.ma","phone":"+212612345678","workingDays":["Lundi","Mardi","Jeudi"]}'

# 3. Vérifier les créneaux disponibles
curl -X GET "http://localhost:8080/api/appointments/creneaux-disponibles?doctorId=D2001&date=2025-11-10"

# 4. Réserver un rendez-vous
curl -X POST http://localhost:8080/api/appointments \
  -H "Content-Type: application/json" \
  -d '{"appointmentId":"A3001","patientId":"P1001","doctorId":"D2001","date":"2025-11-10","time":"10:30","status":"Planifié","remarks":"Contrôle"}'

# 5. Vérifier les rendez-vous du jour
curl -X GET "http://localhost:8080/api/reports/rendez-vous-jour?date=2025-11-10"

# 6. Obtenir les statistiques
curl -X GET http://localhost:8080/api/reports/count/medecin/D2001
```

## Notes importantes

- Les dates doivent être au format `YYYY-MM-DD` (ex: `2025-11-10`)
- Les heures doivent être au format `HH:MM` (ex: `10:30`)
- Les jours de travail doivent être en français : `Lundi`, `Mardi`, `Mercredi`, `Jeudi`, `Vendredi`, `Samedi`, `Dimanche`
- Les statuts des rendez-vous sont : `Planifié`, `Terminé`, `Annulé`
- Le système empêche automatiquement les doubles réservations

