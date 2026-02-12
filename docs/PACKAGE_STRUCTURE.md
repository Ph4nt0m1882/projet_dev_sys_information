# 🏗 Architecture et Structure des Packages

Ce document définit l'organisation du code et les règles de dépendances du projet, conformément aux principes de la **Clean Architecture simplifiée** demandée pour le projet SI Java.

---

## 1. Vue d'ensemble de la structure (Modules & Couches)

Le projet est organisé en modules de haut niveau (`app`, `list`, `utilities`). À l'intérieur de chaque module métier, le code est découpé en quatre couches concentriques pour séparer les responsabilités techniques et métier :



```text
com.esiee.project
├── api/             # Couche Présentation (REST)
├── application/     # Couche Orchestration (Cas d'usage)
├── domain/          # Couche Coeur (Métier pur)
└── infrastructure/  # Couche Détails (Persistance/Config)
```

---

## 2. Rôle détaillé des packages

Suivant la proposition minimale alignée sur le syllabus :

### 📂 `domain` (Le Cœur)
C'est le package le plus critique, indépendant de tout framework (pas de Spring).
* **model** : Entités métier principales (User, Game, Score, GameSession).
* **enums** : Énumérations pour les statuts et rôles (GameStatus, Role).
* **valueobject** : Objets de valeur métier (ex: Email).
* **exception** : Exceptions métier spécifiques.

### 📂 `application` (L'Orchestration)
Elle contient la logique de pilotage des cas d'usage.
* **service** : Orchestration des flux métier (ex: `CreateGameService`).
* **port** : Interfaces pour l'inversion de dépendance.

### 📂 `api` (Le Point d'Entrée)
Responsable de l'exposition du système vers l'extérieur.
* **controller** : REST Controllers gérant les requêtes HTTP.
* **dto** : Objets de transfert de données (Request/Response) pour éviter d'exposer les entités.

### 📂 `infrastructure` (L'Implémentation)
Regroupe tout ce qui dépend d'outils ou de frameworks externes.
* **persistence** : Repositories JPA et entités liées à la base de données.
* **config** : Configuration technique (Sécurité, Beans Spring, etc.).

---

## 3. Règles d'accès et de dépendances (Constraints)

Le respect des dépendances est crucial pour maintenir l'architecture propre :

1.  **Isolation du Domaine** : Le package `domain` ne dépend de personne. Aucun import Spring ou framework externe ne doit s'y trouver.
2.  **Flux API -> Application** : La couche `api` peut dépendre de `application` (`Controller` -> `Service`).
3.  **Flux Application -> Domain** : La couche `application` peut dépendre de `domain`.
4.  **Infrastructure** : Dépend de `application` et `domain` pour implémenter les détails techniques.
5.  **Interdiction de Saut de Couche** : Un accès direct du `Controller` vers le `Repository` est **strictement interdit**.

---

## 4. Matrice de dépendances rapide

| De... | Vers... | Autorisé ? | Justification |
| :--- | :--- | :--- | :--- |
| `api` | `application` | ✅ | Appel des cas d'usage |
| `application` | `domain` | ✅ | Utilisation de la logique métier |
| **`api`** | **`infrastructure`** | ❌ | **INTERDIT** : Pas d'accès direct à la DB |
| **`domain`** | *tout* | ❌ | **INTERDIT** : Le domaine doit rester pur |

---
