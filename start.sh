#!/bin/bash
# Script pour démarrer l'application GRH

echo "=========================================="
echo "Démarrage de GRH - Gestionnaire de Rendez-vous Hospitaliers"
echo "=========================================="

# Définir Java 17
export JAVA_HOME=$(/usr/libexec/java_home -v 17)

# Vérifier que MongoDB est accessible
echo "Vérification de MongoDB..."
if mongosh --eval "db.adminCommand('ping')" > /dev/null 2>&1; then
    echo "✓ MongoDB est accessible"
else
    echo "✗ MongoDB n'est pas accessible. Assurez-vous que MongoDB est démarré."
    exit 1
fi

# Lancer l'application
echo ""
echo "Lancement de l'application..."
echo "L'API sera disponible sur: http://localhost:8080"
echo ""
mvn spring-boot:run

