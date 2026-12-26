# Hammamia-Maha — Gestion des projets (Spring Boot + Angular)

Projet unique du module DevOps (ESPRIT – UP ASI) : un seul dépôt, une seule branche (`main`),
un seul pipeline Jenkins pour le backend **et** le frontend.

## Structure

```
.
├── backend/                 # API Spring Boot (Java 17)
│   ├── src/                 # code + 65 tests unitaires (JUnit 5, Mockito)
│   ├── pom.xml              # Maven + JaCoCo + propriétés SonarQube
│   └── Dockerfile           # image alpine/java:17-jre, utilisateur non-root
├── frontend/                # Application Angular
│   ├── src/                 # code + 37 tests unitaires (Vitest)
│   ├── sonar-project.properties
│   ├── nginx.conf
│   └── Dockerfile           # build Node.js puis image Nginx
├── docker-compose.yml       # MySQL, SonarQube, backend, frontend
└── Jenkinsfile              # pipeline CI/CD unique (front + back)
```

## Pipeline Jenkins

Checkout → Infrastructure (MySQL + SonarQube) → Backend Build → Backend Tests → Frontend Tests
→ SonarQube Backend → Quality Gate Backend → SonarQube Frontend (+ Quality Gate) → Package Backend
→ Docker Build → Docker Push → Déploiement (docker compose) → Vérification

## Services (docker compose)

| Service | Image | Port |
|---|---|---|
| MySQL | mysql:8.0 | 3306 |
| SonarQube | sonarqube:community | 9000 |
| Backend | backend-app:latest | 8081 |
| Frontend | frontend-app:latest (Nginx) | 4200 |

## Qualité (SonarQube)

- Backend : couverture JaCoCo (`target/site/jacoco/jacoco.xml`)
- Frontend : couverture Vitest/v8 (`coverage/frontend/lcov.info`)
- Duplication réduite au frontend : service générique `CrudService` et classe de base `CrudPage`
  partagés par les 4 pages, styles communs dans `styles.css`.
