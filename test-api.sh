#!/bin/bash
# Script de test de l'API GRH

echo "=========================================="
echo "Test de l'API GRH"
echo "=========================================="
echo ""

# 1. Créer un patient
echo "1. Création d'un patient..."
PATIENT_RESPONSE=$(curl -s -X POST http://localhost:8080/api/patients \
  -H "Content-Type: application/json" \
  -d '{
    "patientId": "P1001",
    "name": "Ali Ben Omar",
    "dob": "1990-08-21",
    "gender": "Homme",
    "phone": "+212600123456",
    "email": "ali@example.com",
    "address": "Casablanca, Maroc"
  }')

if echo "$PATIENT_RESPONSE" | grep -q "patientId"; then
    echo "✓ Patient créé avec succès"
    echo "$PATIENT_RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$PATIENT_RESPONSE"
else
    echo "✗ Erreur lors de la création du patient"
    echo "$PATIENT_RESPONSE"
fi

echo ""
echo "2. Création d'un médecin..."
DOCTOR_RESPONSE=$(curl -s -X POST http://localhost:8080/api/doctors \
  -H "Content-Type: application/json" \
  -d '{
    "doctorId": "D2001",
    "name": "Dr. Laila Kharraz",
    "specialization": "Dermatologie",
    "email": "lkharraz@clinic.ma",
    "phone": "+212612345678",
    "workingDays": ["Lundi", "Mardi", "Jeudi"]
  }')

if echo "$DOCTOR_RESPONSE" | grep -q "doctorId"; then
    echo "✓ Médecin créé avec succès"
    echo "$DOCTOR_RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$DOCTOR_RESPONSE"
else
    echo "✗ Erreur lors de la création du médecin"
    echo "$DOCTOR_RESPONSE"
fi

echo ""
echo "3. Vérification des créneaux disponibles..."
# Utiliser une date qui correspond à un jour de travail (Lundi, Mardi ou Jeudi)
# 2025-11-17 est un lundi
AVAILABLE_SLOTS=$(curl -s "http://localhost:8080/api/appointments/creneaux-disponibles?doctorId=D2001&date=2025-11-17")
echo "Créneaux disponibles: $AVAILABLE_SLOTS"

echo ""
echo "4. Réservation d'un rendez-vous..."
# Utiliser une date qui correspond à un jour de travail (Lundi, Mardi ou Jeudi)
# 2025-11-17 est un lundi
APPOINTMENT_RESPONSE=$(curl -s -X POST http://localhost:8080/api/appointments \
  -H "Content-Type: application/json" \
  -d '{
    "appointmentId": "A3001",
    "patientId": "P1001",
    "doctorId": "D2001",
    "date": "2025-11-17",
    "time": "10:30",
    "status": "Planifié",
    "remarks": "Contrôle dermatologique"
  }')

if echo "$APPOINTMENT_RESPONSE" | grep -q "appointmentId"; then
    echo "✓ Rendez-vous réservé avec succès"
    echo "$APPOINTMENT_RESPONSE" | python3 -m json.tool 2>/dev/null || echo "$APPOINTMENT_RESPONSE"
else
    echo "✗ Erreur lors de la réservation"
    echo "$APPOINTMENT_RESPONSE"
fi

echo ""
echo "=========================================="
echo "Test terminé !"
echo "=========================================="
echo ""
echo "Vous pouvez maintenant vérifier dans MongoDB :"
echo "  mongosh"
echo "  use grh_db"
echo "  show collections"
echo "  db.patients.find()"
echo "  db.doctors.find()"
echo "  db.appointments.find()"

