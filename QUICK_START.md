# Guide de Démarrage Rapide - GRH

## ✅ Vérification des Prérequis

### 1. Java 17
```bash
java -version
# Doit afficher: openjdk version "17.x.x"
```

### 2. Maven
```bash
mvn -version
# Doit afficher: Apache Maven 3.x.x
```

### 3. MongoDB
**Option A : MongoDB Atlas (Recommandé - Plus simple)**
- Créer un compte gratuit sur [MongoDB Atlas](https://www.mongodb.com/cloud/atlas/register)
- Suivre les instructions dans le README.md

**Option B : MongoDB Local**
```bash
# Sur macOS
brew tap mongodb/brew
brew install mongodb-community@8.0
brew services start mongodb-community@8.0
```

## 🚀 Démarrage Rapide

### Étape 1 : Compiler le projet

**Important :** Utiliser Java 17 explicitement

```bash
cd /Users/ayoub/work/management

# Définir Java 17 (macOS)
export JAVA_HOME=$(/usr/libexec/java_home -v 17)

# Compiler
mvn clean install -DskipTests
```

### Étape 2 : Configurer MongoDB

**Si vous utilisez MongoDB Atlas :**
1. Modifier `src/main/resources/application.properties`
2. Commenter les lignes MongoDB local
3. Décommenter et remplir l'URI MongoDB Atlas

**Si vous utilisez MongoDB local :**
- Assurez-vous que MongoDB est démarré :
```bash
brew services list | grep mongodb
```

### Étape 3 : Lancer l'application

```bash
# Avec Java 17
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
mvn spring-boot:run
```

L'application sera accessible sur : **http://localhost:8080**

## 🧪 Tester l'API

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
    "email": "ali@example.com",
    "address": "Casablanca, Maroc"
  }'
```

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

### Réserver un rendez-vous
```bash
curl -X POST http://localhost:8080/api/appointments \
  -H "Content-Type: application/json" \
  -d '{
    "appointmentId": "A3001",
    "patientId": "P1001",
    "doctorId": "D2001",
    "date": "2025-11-15",
    "time": "10:30",
    "status": "Planifié",
    "remarks": "Contrôle dermatologique"
  }'
```

## 📝 Notes Importantes

1. **Java 17 requis** : Le projet doit être compilé avec Java 17. Si vous avez plusieurs versions de Java installées, utilisez `export JAVA_HOME=$(/usr/libexec/java_home -v 17)` avant de compiler.
 
2. **MongoDB** : 

   - MongoDB Atlas est plus simple pour débuter (pas d'installation locale nécessaire)
