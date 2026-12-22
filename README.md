# TP SonarQube — Student_class

## 1. Prérequis
Java 17 ou supérieur, Maven 3.9+, Docker Desktop (ou Docker Engine et Compose) et un IDE.
Ce projet Java Maven calcule les moyennes et les mentions des étudiants. Les tests JUnit 5 vérifient les cas normaux, les limites et les données invalides. JaCoCo produit le rapport de couverture XML consommé par SonarQube.

## 2. Démarrer SonarQube
Depuis la racine du projet, au choix :

```powershell
docker compose up -d
docker compose ps
docker compose logs -f sonarqube
```

Ou, sans Compose (ne pas exécuter les deux méthodes simultanément) :

```powershell
docker volume create sonarqube_data
docker volume create sonarqube_logs
docker volume create sonarqube_extensions
docker run -d --name sonarqube -p 127.0.0.1:9000:9000 -v sonarqube_data:/opt/sonarqube/data -v sonarqube_logs:/opt/sonarqube/logs -v sonarqube_extensions:/opt/sonarqube/extensions sonarqube:lts-community
```

Attendre que le serveur soit prêt, puis ouvrir http://localhost:9000.
La première connexion utilise admin / admin ; changer immédiatement le mot de passe.
Le tag est celui demandé dans l'énoncé. Si Docker ne peut pas le télécharger, vérifier les tags disponibles de l'image officielle et sélectionner une version Community compatible.
Cette configuration locale est destinée au TP, pas à la production.

## 3. Créer le projet
Dans Projects, choisir Create Project → Manually (ou Local project, selon la version).
- Project display name : Student_class
- Project key : Student_class
- Main branch : main (si demandé)

Choisir Locally pour la méthode d'analyse. Générer un token de projet avec une durée d'expiration de 30 jours (si disponible). Ne jamais publier le token.

## 4. Compiler et tester
Dans le dossier contenant pom.xml :

```powershell
mvn clean verify
```

Vérifier les résultats JUnit dans target/surefire-reports et ouvrir target/site/jacoco/index.html pour la couverture.

## 5. Analyser le projet

Sous Windows PowerShell :

```powershell
$secret = Read-Host "Token SonarQube" -AsSecureString
$env:SONAR_TOKEN = [System.Net.NetworkCredential]::new("", $secret).Password
try {
    mvn clean verify sonar:sonar "-Dsonar.projectKey=Student_class" "-Dsonar.host.url=http://localhost:9000"
} finally {
    Remove-Item Env:SONAR_TOKEN -ErrorAction SilentlyContinue
    Remove-Variable secret -ErrorAction SilentlyContinue
}
```

Sous Linux / macOS (Bash) :

```bash
read -rsp 'Token SonarQube: ' SONAR_TOKEN
echo
export SONAR_TOKEN
mvn clean verify sonar:sonar -Dsonar.projectKey=Student_class -Dsonar.host.url=http://localhost:9000
unset SONAR_TOKEN
```

Le scanner utilise SONAR_TOKEN pour l'authentification. Aucun token n'est enregistré dans les fichiers.
Si le port hôte a été changé, adapter sonar.host.url.

## 6. Interpréter les résultats
Ouvrir Student_class dans SonarQube après traitement de l'analyse.

- Overview : statut Quality Gate et synthèse.
- Issues : erreurs de fiabilité, sécurité et maintenabilité.
- Security Hotspots : points à examiner manuellement.
- Measures : couverture, duplications, complexité.
- Code : détails par fichier.
- Activity : historique des analyses.

Le résultat de Quality Gate dépend des règles actives et du périmètre de nouveau code. Un BUILD SUCCESS Maven ne garantit pas un Quality Gate Passed.

Pour comparer : après une première analyse, modifier une méthode ou ajouter une méthode non testée, puis relancer l'analyse. Observer les nouvelles métriques ; ajouter ensuite un test et comparer. Un échec du Quality Gate n'est pas garanti : il dépend du profil et du seuil de couverture configurés.

## 7. Tableau à compléter avec les résultats réels

| Indicateur | Avant amélioration | Après amélioration |
|---|---|---|
| Quality Gate | | |
| Bugs / fiabilité | | |
| Vulnérabilités / sécurité | | |
| Code smells / maintenabilité | | |
| Security Hotspots | | |
| Couverture (%) | | |
| Duplications (%) | | |

## 8. Dépannage
- Connection refused : vérifier que SonarQube est prêt et que le port correspond.
- 401 : vérifier les droits, le token et son expiration.
- Projet introuvable : vérifier Student_class.
- Erreur Elasticsearch sur Linux : consulter les prérequis système de la version de SonarQube.
- Port occupé : remplacer la publication 9000:9000 par 9001:9000 et modifier sonar.host.url.
- Couverture à 0 % : lancer verify avec les tests et vérifier target/site/jacoco/jacoco.xml.

Arrêt sans supprimer les volumes : `docker compose down`.
Ne pas utiliser `docker compose down -v` si vous souhaitez conserver vos données.

## 9. Vérification réalisée sur ce projet
Compilation Maven 3.9.9 sur Java 21, ciblant Java 17 (options source/target adaptées au compilateur de cet environnement) : BUILD SUCCESS, 13 tests réussis, 0 échec, 0 erreur.
Le dossier verification contient le journal réel et le rapport JaCoCo généré. Couverture mesurée :

- INSTRUCTION: 119/119 (100.0 %)
- BRANCH: 22/22 (100.0 %)
- LINE: 27/27 (100.0 %)
- COMPLEXITY: 16/16 (100.0 %)
- METHOD: 5/5 (100.0 %)
- CLASS: 2/2 (100.0 %)

SonarQube n’a pas été démarré dans cet environnement (Docker indisponible). Les résultats Quality Gate, issues et autres métriques SonarQube restent à vérifier localement.
