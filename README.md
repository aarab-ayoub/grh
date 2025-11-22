# GRH - Gestionnaire de Rendez-vous Hospitaliers

Application complète de gestion des rendez-vous hospitaliers développée avec **Java**, **Spring Boot** et **MongoDB**.

## �� Documentation

📘 **[GUIDE_COMPLET.md](GUIDE_COMPLET.md)** - Guide complet avec tout ce dont vous avez besoin

## 🚀 Démarrage Rapide

### Prérequis
- Java 17
- Maven 3.6+
- MongoDB 4.4+

### Installation & Lancement

```bash
# 1. Démarrer MongoDB
brew services start mongodb-community

# 2. Compiler le projet
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
mvn clean install -DskipTests

# 3. Lancer l'application
mvn spring-boot:run

# 4. Accéder à l'application
# Web UI: http://localhost:8080
# API REST: http://localhost:8080/api/\*
```

## �� Description

Application de gestion des rendez-vous hospitaliers avec:
- ✅ Gestion des patients, médecins et rendez-vous
- ✅ API REST complète (20+ endpoints)
- ✅ Interface web responsive
- ✅ Notifications email/SMS (mock)
- ✅ Export Excel
- ✅ Rapports et statistiques

## 🛠 Technologies

- **Java 17** + **Spring Boot 3.2.0**
- **MongoDB** (NoSQL)
- **Maven** (Build)
- **Thymeleaf** + **Tailwind CSS** (UI)
- **Apache POI** (Export Excel)

## 📚 Liens Utiles

- 📘 [Guide Complet](GUIDE_COMPLET.md) - Toute la documentation détaillée
- 🚀 [Scripts de Démarrage](start.sh) - Démarrage automatique
- 🧪 [Tests API](test-api.sh) - Tester tous les endpoints

---

**Bon développement ! 🚀**
