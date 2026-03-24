# projet-si-java-groupe1

## Context

**Project IS in JAVA** :Construct a clean API backend
Creation of a platform for playing minigame in 1v1 with score management

## Project Overview
A web-based platform featuring 1v1 mini-games designed for instant entertainment and social engagement.  

**The Problem**: Addressing social downtime by providing a seamless, fast-paced gaming solution that eliminates boredom.  

**Target Audience**: A cross-generational demographic, ranging from competitive youth seeking reflex-based challenges to nostalgic users looking to revisit arcade classics.  

**Core Features**: The application enables real-time multiplayer interaction where two players can connect instantly via a unique session code or be paired with a random opponent through a matchmaking system.

## Objective

- create Git repository
- Implement a MVP
- Respect a clean architecture 
- Add unit tests
- make doc (README + BACKLOG)

## Team

GROUP 1:

- **PO** : Paul LEBLANC
- **LeadDEV** : Aymeric BARRETO
- **DEV** : Raphael BRETON
- **QA** : Kanisvaran KANAGALINGAM

## Stack

- Java 17/21
- Gradle (wrapper)
- JUnit 5
- (à venir) Spring Boot, DB, Docker

## prerequest

- JAVA 21
- GIT

## INSTALLATION

## RUN & TESTS

### Test

```bash
./gradlew test
```

## Workflows GIT

- **main** : stable
- **prod** : production services
- **develop** : intégration
- **feature/*** : 1 user story = 1 branche
- PR obligatoire vers develop

## Link Backlog

[BACKLOG.md](BACKLOG.md)

<!-- link : https://mtbinds.github.io/SI-JAVA-PROJECT-ESIEE/ -->

## 🚀 Configuration et Lancement (Spring Boot + PostgreSQL + Docker)

Ce projet utilise **PostgreSQL** comme base de données, hébergée dans un conteneur **Docker** pour simplifier l'environnement de développement. 



Il est important de comprendre comment les trois éléments de notre architecture interagissent :
1. **L'Hébergement (Docker) :** Fait tourner le serveur de base de données de manière isolée sur le port `5433`.
2. **La Communication (Gradle) :** L'application utilise le pilote JDBC PostgreSQL (`org.postgresql:postgresql` dans le `build.gradle`) pour savoir comment "parler" à la base de données.
3. **La Configuration (`application.yml`) :** Fait le lien entre l'application et Docker en fournissant les identifiants et l'adresse de connexion.

### 1. Démarrer la base de données (Docker)

Assurez-vous d'avoir [Docker](https://www.docker.com/) installé. À la racine du projet, exécutez la commande suivante pour lancer l'instance PostgreSQL en arrière-plan :

```bash
docker-compose up -d
```