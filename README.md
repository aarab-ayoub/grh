# GRH - Gestionnaire de Rendez-vous Hospitaliers

Application complète de gestion des rendez-vous hospitaliers développée avec **Java**, **Spring Boot** et **MongoDB**.

## 📋 Table des matières

- [Description](#description)
- [Technologies utilisées](#technologies-utilisées)
- [Prérequis](#prérequis)
- [Installation](#installation)
- [Configuration](#configuration)
- [Utilisation](#utilisation)
- [API REST](#api-rest)
- [Structure du projet](#structure-du-projet)
- [Fonctionnalités](#fonctionnalités)

## 📝 Description

Le **Gestionnaire de Rendez-vous Hospitaliers (GRH)** est une application permettant de gérer efficacement les rendez-vous entre patients et médecins. Le système offre :

- **Gestion complète des patients** : Création, modification, suppression et recherche
- **Gestion des médecins** : Administration des médecins et de leurs spécialités
- **Gestion des rendez-vous** : Réservation avec vérification automatique de disponibilité
- **Rapports et statistiques** : Génération de rapports sur les rendez-vous

## 🛠 Technologies utilisées

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data MongoDB**
- **MongoDB** (NoSQL Database)
- **Maven** (Gestion des dépendances)
- **Lombok** (Réduction du code boilerplate)
- **Jakarta Validation** (Validation des données)

## 📦 Prérequis

Avant de commencer, assurez-vous d'avoir installé :

1. **Java JDK 17** ou supérieur
   ```bash
   java -version
   ```

2. **Maven 3.6+**
   ```bash
   mvn -version
   ```

3. **MongoDB** (version 4.4+)
   - **Option 1** : Installation locale (voir instructions ci-dessous)
   - **Option 2** : MongoDB Atlas (cloud) - **Recommandé pour débuter rapidement**
   - MongoDB doit être accessible sur le port 27017 par défaut (local) ou via une URI de connexion (Atlas)

## 🚀 Installation

### 1. Cloner ou télécharger le projet

```bash
cd /Users/ayoub/work/management
```

### 2. Installer les dépendances Maven

```bash
mvn clean install
```

### 3. Configurer MongoDB

#### Option A : MongoDB Atlas (Cloud) - ⭐ Recommandé pour débuter

1. **Créer un compte gratuit** sur [MongoDB Atlas](https://www.mongodb.com/cloud/atlas/register)
2. **Créer un cluster gratuit** (M0 - Free tier)
3. **Créer un utilisateur de base de données** :
   - Dans "Database Access", ajoutez un utilisateur avec un nom d'utilisateur et un mot de passe
4. **Configurer l'accès réseau** :
   - Dans "Network Access", ajoutez `0.0.0.0/0` pour autoriser toutes les IP (ou votre IP spécifique)
5. **Obtenir la chaîne de connexion** :
   - Cliquez sur "Connect" → "Connect your application"
   - Copiez la chaîne de connexion (format : `mongodb+srv://username:password@cluster.mongodb.net/`)
6. **Modifier `application.properties`** :
   ```properties
   # Commenter les lignes MongoDB local
   # spring.data.mongodb.host=localhost
   # spring.data.mongodb.port=27017
   # spring.data.mongodb.database=grh_db
   
   # Ajouter votre URI MongoDB Atlas
   spring.data.mongodb.uri=mongodb+srv://username:password@cluster.mongodb.net/grh_db?retryWrites=true&w=majority
   ```
   Remplacez `username`, `password`, et `cluster` par vos valeurs.

#### Option B : MongoDB local (Installation)

**Sur macOS avec Homebrew :**
```bash
# Ajouter le tap MongoDB (si pas déjà fait)
brew tap mongodb/brew

# Installer MongoDB Community Edition
brew install mongodb-community@8.0

# Démarrer MongoDB
brew services start mongodb-community@8.0

# Vérifier que MongoDB est en cours d'exécution
brew services list | grep mongodb
```

**Sur Linux :**
```bash
# Installation selon votre distribution
# Ubuntu/Debian
sudo apt-get install -y mongodb

# RedHat/CentOS
sudo yum install -y mongodb-org

# Démarrer MongoDB
sudo systemctl start mongod
sudo systemctl enable mongod
```

**Sur Windows :**
- Télécharger depuis [MongoDB Download Center](https://www.mongodb.com/try/download/community)
- Installer et démarrer le service MongoDB
- Ou utiliser : `net start MongoDB`

### 4. Lancer l'application

```bash
# Avec Java 17 (important sur macOS)
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
mvn spring-boot:run
```

Ou si vous avez compilé le projet :

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
java -jar target/gestionnaire-rendez-vous-hospitaliers-1.0.0.jar
```

L'application sera accessible sur : **http://localhost:8080**

> **Note importante :** Les collections MongoDB (`patients`, `doctors`, `appointments`) et la base de données `grh_db` sont créées **automatiquement** lors de la première insertion de données. Vous n'avez pas besoin de les créer manuellement.

## ⚙️ Configuration

### Configuration MongoDB

Modifiez le fichier `src/main/resources/application.properties` :

```properties
# MongoDB local
spring.data.mongodb.host=localhost
spring.data.mongodb.port=27017
spring.data.mongodb.database=grh_db

# Ou MongoDB Atlas (remplacer par votre chaîne de connexion)
# spring.data.mongodb.uri=mongodb+srv://username:password@cluster.mongodb.net/grh_db
```

### Port du serveur

Par défaut, l'application utilise le port **8080**. Pour le modifier :

```properties
server.port=8080
```

## 📖 Utilisation

### Interface API REST

L'application expose une API REST complète. Vous pouvez utiliser :

- **Postman** ou **Insomnia** pour tester les endpoints
- **curl** en ligne de commande
- **Swagger UI** (si configuré)

### Exemples avec curl

#### Créer un patient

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

#### Créer un médecin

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

#### Réserver un rendez-vous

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

## 🌐 API REST

### Patients

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/api/patients` | Lister tous les patients |
| GET | `/api/patients/{patientId}` | Obtenir un patient par ID |
| GET | `/api/patients/recherche?name=...` | Rechercher des patients par nom |
| POST | `/api/patients` | Créer un nouveau patient |
| PUT | `/api/patients/{patientId}` | Modifier un patient |
| DELETE | `/api/patients/{patientId}` | Supprimer un patient |

### Médecins

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/api/doctors` | Lister tous les médecins |
| GET | `/api/doctors/{doctorId}` | Obtenir un médecin par ID |
| GET | `/api/doctors/recherche/name?name=...` | Rechercher des médecins par nom |
| GET | `/api/doctors/recherche/specialite?specialization=...` | Rechercher par spécialité |
| POST | `/api/doctors` | Créer un nouveau médecin |
| PUT | `/api/doctors/{doctorId}` | Modifier un médecin |
| DELETE | `/api/doctors/{doctorId}` | Supprimer un médecin |

### Rendez-vous

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/api/appointments` | Lister tous les rendez-vous |
| GET | `/api/appointments/{appointmentId}` | Obtenir un rendez-vous par ID |
| GET | `/api/appointments/medecin/{doctorId}` | Rendez-vous d'un médecin |
| GET | `/api/appointments/date/{date}` | Rendez-vous d'une date (YYYY-MM-DD) |
| GET | `/api/appointments/patient/{patientId}` | Historique d'un patient |
| GET | `/api/appointments/creneaux-disponibles?doctorId=...&date=...` | Créneaux disponibles |
| POST | `/api/appointments` | Réserver un rendez-vous |
| PUT | `/api/appointments/{appointmentId}` | Modifier un rendez-vous |
| DELETE | `/api/appointments/{appointmentId}` | Annuler un rendez-vous |

### Rapports

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/api/reports/rendez-vous-jour?date=...` | Rendez-vous d'un jour |
| GET | `/api/reports/count/medecin/{doctorId}` | Nombre de rendez-vous par médecin |
| GET | `/api/reports/count/specialite?specialization=...` | Nombre de rendez-vous par spécialité |

## 📁 Structure du projet

```
management/
├── src/
│   ├── main/
│   │   ├── java/ma/clinic/grh/
│   │   │   ├── GrhApplication.java          # Point d'entrée
│   │   │   ├── config/
│   │   │   │   └── SchedulingConfig.java     # Configuration de planification
│   │   │   ├── controller/
│   │   │   │   ├── PatientController.java
│   │   │   │   ├── DoctorController.java
│   │   │   │   ├── AppointmentController.java
│   │   │   │   └── ReportController.java
│   │   │   ├── model/
│   │   │   │   ├── Patient.java
│   │   │   │   ├── Doctor.java
│   │   │   │   └── Appointment.java
│   │   │   ├── repository/
│   │   │   │   ├── PatientRepository.java
│   │   │   │   ├── DoctorRepository.java
│   │   │   │   └── AppointmentRepository.java
│   │   │   └── service/
│   │   │       ├── PatientService.java
│   │   │       ├── DoctorService.java
│   │   │       └── AppointmentService.java
│   │   └── resources/
│   │       └── application.properties       # Configuration
│   └── test/                                 # Tests unitaires (à implémenter)
├── pom.xml                                   # Configuration Maven
├── .gitignore
└── README.md
```

## ✨ Fonctionnalités

### ✅ Fonctionnalités implémentées

1. **Gestion des Patients (CRUD complet)**
   - Création avec validation
   - Recherche par ID ou nom
   - Modification et suppression

2. **Gestion des Médecins (CRUD complet)**
   - Création avec spécialité et jours de travail
   - Recherche par nom ou spécialité
   - Modification et suppression

3. **Gestion des Rendez-vous**
   - Réservation avec vérification de disponibilité
   - Prévention des doubles réservations
   - Vérification des jours de travail du médecin
   - Modification et annulation
   - Affichage par médecin ou par date
   - Recherche de créneaux disponibles

4. **Rapports et Statistiques**
   - Liste des rendez-vous par jour
   - Comptage par médecin ou spécialité
   - Historique des rendez-vous d'un patient

5. **Fonctionnalités automatiques**
   - Marquage automatique des rendez-vous passés comme "Terminés" (tâche planifiée quotidienne)

### 🔒 Sécurité et Validation

- Validation des entrées avec Jakarta Validation
- Vérification de l'unicité des identifiants
- Prévention des conflits de rendez-vous
- Gestion des erreurs avec messages explicites

## 🧪 Tests

Pour exécuter les tests (à implémenter) :

```bash
mvn test
```

## 📝 Notes importantes

1. **Format des dates** : Utilisez le format `YYYY-MM-DD` (ex: `2025-11-10`)
2. **Format des heures** : Utilisez le format `HH:MM` (ex: `10:30`)
3. **Jours de travail** : Utilisez les noms en français (Lundi, Mardi, etc.)
4. **Statuts des rendez-vous** : `Planifié`, `Terminé`, `Annulé`

## 🐛 Dépannage

### MongoDB ne démarre pas
- Vérifiez que MongoDB est installé et en cours d'exécution
- Vérifiez les logs MongoDB

### Port 8080 déjà utilisé
- Modifiez `server.port` dans `application.properties`
- Ou arrêtez l'application utilisant le port 8080

### Erreurs de connexion MongoDB
- Vérifiez que MongoDB est accessible
- Vérifiez les paramètres de connexion dans `application.properties`

## 📄 Licence

Ce projet est développé à des fins éducatives.

## 👤 Auteur

Développé pour le projet GRH - Gestionnaire de Rendez-vous Hospitaliers

---

**Bon développement ! 🚀**

