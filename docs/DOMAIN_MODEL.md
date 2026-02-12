# DOMAIN_MODEL

# 📚 Modèle de Domaine – Application Mini-Jeux

---

# 1️⃣ Acteurs & Cas d’usage (Résumé)

## 🎭 Acteurs

### 👤 Visiteur
- S’inscrire
- Se connecter
- Consulter les règles

### 🎮 Joueur (authentifié)
- Lancer une partie
- Choisir mode solo ou multijoueur
- Rejoindre une session
- Mettre en pause
- Consulter leaderboard
- Voir historique
- Modifier profil
- Supprimer compte

### 🛠️ Manager
- Lister utilisateurs
- Bannir / débannir
- Réinitialiser mot de passe

### ⚙️ Administrateur
- Activer / désactiver un jeu
- Configurer nombre maximal de joueurs
- Configurer durée maximale
- Consulter statistiques globales

### 💼 Sponsor
- Fournir des publicités
- Consulter analytics

---

# 2️⃣ Liste des entités

- **User**
- **UserStats**
- **Game**
- **GameSession**
- **SessionPlayer**
- **Score**
- **Bonus**
- **UserBonus**

---

# 3️⃣ Attributs & Types

---

## 👤 User

| Attribut | Type | Contraintes |
|----------|------|------------|
| id | UUID | PK |
| pseudo | VARCHAR(50) | UNIQUE, NOT NULL |
| email | VARCHAR(255) | UNIQUE, NOT NULL |
| password_hash | VARCHAR(255) | NOT NULL |
| role | ENUM('PLAYER','MANAGER','ADMIN') | DEFAULT 'PLAYER' |
| isBanned | BOOLEAN | DEFAULT TRUE |
| image | VARCHAR(255) | NULL |
| created_at | TIMESTAMP | NOT NULL |
| last_login | TIMESTAMP | NULL |

---

## 📊 UserStats

| Attribut | Type | Contraintes |
|----------|------|------------|
| id | UUID | PK |
| user_id | UUID | FK → User (UNIQUE) |
| total_games | INT | DEFAULT 0 |
| total_score | INT | DEFAULT 0 |
| updated_at | TIMESTAMP | |

Relation 1–1 avec User.

---

## 🎮 Game

| Attribut | Type | Contraintes |
|----------|------|------------|
| id | UUID | PK |
| name | VARCHAR(100) | NOT NULL |
| description | TEXT | |
| is_active | BOOLEAN | DEFAULT TRUE |
| nombre_joueur_max | INT | NOT NULL |
| duree_max_secondes | INT | NOT NULL |
| created_at | TIMESTAMP | |

### 🔹 Rôle des attributs

- `nombre_joueur_max` → nombre maximal de joueurs par session
- `duree_max_secondes` → durée maximale d’une session pour ce jeu

Exemple :
- Pong → 180 secondes
- SpeedGame → 60 secondes
- BattleGame → 900 secondes

---

## 🎯 GameSession

| Attribut | Type | Contraintes |
|----------|------|------------|
| id | UUID | PK |
| game_id | UUID | FK → Game |
| started_at | TIMESTAMP | |
| ended_at | TIMESTAMP | |
| status | ENUM('WAITING','PAUSED','RUNNING','COMPLETED','ABORTED') | |
| adversaire_ia | BOOLEAN | DEFAULT TRUE |

### 🔹 Fonctionnement

- `adversaire_ia = true` → mode solo
- `adversaire_ia = false` → mode multijoueur

---

## 🔗 SessionPlayer (Association N–N)

| Attribut | Type | Contraintes |
|----------|------|------------|
| session_id | UUID | FK → GameSession |
| user_id | UUID | FK → User |
| joined_at | TIMESTAMP | |
| is_winner | BOOLEAN | |
| score_temp | INT | |

**PK composite : (session_id, user_id)**

Permet :
- Plusieurs joueurs par session
- Un joueur dans plusieurs sessions
- Identifier le gagnant

---

## 🏆 Score

| Attribut | Type |
|----------|------|
| id | UUID |
| game_id | UUID (FK → Game) |
| user_id | UUID (FK → User) |
| score | INT |
| achieved_at | TIMESTAMP |

Le score est lié à :
- un joueur
- une session

---

## 🎁 Bonus

| Attribut | Type |
|----------|------|
| id | UUID |
| game_id | UUID (FK) |
| description | VARCHAR(255) |

---

## 🔗 UserBonus

| Attribut | Type |
|----------|------|
| user_id | UUID (FK) |
| bonus_id | UUID (FK) |
| granted_at | TIMESTAMP |

PK composite : (user_id, bonus_id)

---

# 4️⃣ Relations & Cardinalités

---

## User — UserStats
(1,1) — (1,1)

---

## User — GameSession
Relation N–N via **SessionPlayer**

- Un User peut participer à 0..N sessions
- Une GameSession contient 1..N users

---

## Game — GameSession
(1,1) — (0,N)

- Un Game peut avoir plusieurs sessions
- Une session appartient à un seul jeu

---

## Game— Score
(1,N)

- Un jeu contient 1..N scores
- Un score appartient à un jeu

---

## User — Score
(1,N)

- Un user peut avoir plusieurs scores
- Un score appartient à un user

---

## Game — Bonus
(1,N)

---

## User — Bonus
Relation N–N via UserBonus

---

# 5️⃣ Règles Métier

---

## 🎮 Gestion des Sessions

### Mode Solo
- `adversaire_ia = true`
- Maximum 1 joueur humain
- L’IA occupe le second slot

### Mode Multijoueur
- `adversaire_ia = false`
- Nombre de joueurs ≤ `Game.nombre_joueur_max`
- La session démarre quand conditions atteintes
- La session status = `Waiting` jusqu'à ce qu'elle démarre

---

## ⏱️ Durée des parties

- La durée maximale dépend du jeu :
  `Game.duree_max_secondes`
- Une session passe automatiquement en `FINISHED` si :
  - Temps écoulé ≥ `Game.duree_max_secondes`
  - OU condition de victoire spécifique atteinte

---

## ⚠️ Invariants

- Une session ne peut pas dépasser `Game.nombre_joueur_max`
- Une session RUNNING ne peut plus accepter de joueurs
- Une session FINISHED doit avoir :
  - `ended_at NOT NULL`
  - Durée ≤ `Game.duree_max_secondes`
- Un joueur ne peut pas rejoindre deux sessions RUNNING du même jeu simultanément

---

## 🏆 Score

- Score ≥ 0
- Un score doit correspondre à un joueur inscrit dans la session
- Anti-cheat : score cohérent avec :
  - durée réelle
  - durée max du jeu

---

## 🔐 Sécurité

- Email unique
- Username unique
- JWT (Token) obligatoire pour rejoindre session
- User `active = false` interdit de session

---

## ⚙️ Administration

- Seul ADMIN peut modifier :
  - `nombre_joueur_max`
  - `duree_max_secondes`
  - `is_active`
- MANAGER ou ADMIN peut bannir

---

# 6️⃣ Diagramme de classes – Mermaid

```mermaid
classDiagram

%% =========================
%% ENTITES PRINCIPALES
%% =========================

class User {
  UUID id
  String username
  String email
  String password_hash
  Role role
  Boolean active
  String image
  Timestamp created_at
  Timestamp last_login
}

class UserStats {
  UUID id
  UUID user_id
  int total_games
  int total_score
  Timestamp updated_at
}

class Game {
  UUID id
  String name
  String description
  Boolean is_active
  int nombre_joueur_max
  int duree_max_secondes
  Timestamp created_at
}

class GameSession {
  UUID id
  UUID game_id
  Timestamp started_at
  Timestamp ended_at
  SessionStatus status
  Boolean adversaire_ia
}

class SessionPlayer {
  UUID session_id
  UUID user_id
  Timestamp joined_at
  Boolean is_winner
}

class Score {
  UUID id
  UUID session_id
  UUID user_id
  int score
  Timestamp achieved_at
}

class Bonus {
  UUID id
  UUID game_id
  String description
}

class UserBonus {
  UUID user_id
  UUID bonus_id
  Timestamp granted_at
}

%% =========================
%% ENUMS
%% =========================

class Role {
  <<enumeration>>
  PLAYER
  MANAGER
  ADMIN
}

class SessionStatus {
  <<enumeration>>
  WAITING
  RUNNING
  FINISHED
  CANCELLED
}

%% =========================
%% RELATIONS
%% =========================

User "1" -- "1" UserStats : possède

User "1" -- "0..*" SessionPlayer : participe
GameSession "1" -- "1..*" SessionPlayer : contient

Game "1" -- "0..*" GameSession : génère

GameSession "1" -- "1..*" Score : produit
User "1" -- "0..*" Score : obtient

Game "1" -- "0..*" Bonus : propose
User "1" -- "0..*" UserBonus : reçoit
Bonus "1" -- "0..*" UserBonus : attribué

SessionPlayer "1" --> "1" User
SessionPlayer "1" --> "1" GameSession

Score "1" --> "1" GameSession
Score "1" --> "1" User
```
# Diagramme de Classes

```plantuml
@startuml
skinparam classAttributeIconSize 0
skinparam monochrome true
hide circle

package "com.pong.domain.model" {

    enum Role {
        VISITOR
        PLAYER
        MANAGER
        ADMIN
    }

    enum GameStatus {
        WAITING
        IN_PROGRESS
        COMPLETED
        ABORTED
        PAUSED
    }

    enum GameMode {
        PVE
        PVP
    }

    class User {
        - UUID id
        - String email
        - String pseudo
        - String passwordHash
        - String avatarUrl
        - Role role
        - Boolean isBanned
        + register()
        + login()
        + updateProfile()
    }

    class Game {
        - UUID id
        - String name
        - Boolean isActive
        - String config
        + activate()
        + deactivate()
    }

    class GameSession {
        - UUID id
        - String accessCode
        - GameMode mode
        - DateTime startedAt
        - DateTime endedAt
        - Integer durationSeconds
        - String difficulty
        - Integer scorePlayer1
        - Integer scorePlayer2
        - GameStatus status
        + createPvE()
        + createPvP(accessCode?)
        + join(User player)
        + end()
    }

    class Score {
        - UUID id
        - Integer value
        - DateTime recordedAt
    }
}

User "1" --> "0..*" GameSession : plays as P1 >
User "0..1" --> "0..*" GameSession : plays as P2 >
Game "1" --> "0..*" GameSession : defines >
User "1" --> "0..*" Score : owns >
Game "1" --> "0..*" Score : associated to >
GameSession "1" --> "0..2" Score : generates >

User .. Role
GameSession .. GameStatus
GameSession .. GameMode

@enduml



```

# Diagramme de Séquence (Game Flow)

Ce diagramme illustre le flux d'une partie. Notez que l'enregistrement en base ne se fait qu'à la fin pour optimiser les performances.

```plantuml
@startuml
skinparam monochrome true
actor Player
participant "Client (Frontend)" as Client
participant "API Gateway" as API
participant "Game Service" as Game
database "Database" as DB

== Game Initialization ==
Player -> Client: Clicks "Play (PvIA)"
Client -> API: POST /api/games/session
activate API
API -> Game: Create Session
activate Game
note right of Game
  No DB insert at start.
  Return signed token or
  in-memory session ID.
  (Risque de perte de données en cas de redémarrage serveur assumé pour le MVP)
end note
Game --> API: Session Token (contains StartTime, Difficulty)
deactivate Game
API --> Client: 201 Created (Token)
deactivate API

== Game Loop (Frontend) ==
Client -> Client: Start Game Loop
loop every frame (60fps)
    Client -> Client: Update Physics (Ball, Paddles)
    Client -> Client: Draw Scene
    alt Game Over Condition
        Client -> Client: Stop Loop
    end
end
Player -> Client: Controls Paddle (Input)

== End of Game ==
Client -> API: POST /api/games/scores
activate API
note right of Client
  Payload: {
    token: JWT,
    scorePlayer: 11,
    scoreAI: 5,
    duration: 124s
  }
end note

API -> Game: Submit Score
activate Game
Game -> Game: Verify Token & Calculate Duration
alt Validation Success
    Game -> DB: INSERT INTO game_sessions (user, scores, duration, dates, status=COMPLETED)
    activate DB
    DB --> Game: OK
    deactivate DB
    Game -> DB: INSERT INTO scores
    activate DB
    DB --> Game: OK
    deactivate DB
    Game --> API: Score Saved
else Validation Failed
    Game --> API: Error (Invalid/Cheating)
end

deactivate Game
API --> Client: 200 OK (Leaderboard Updated)
deactivate API
Client -> Player: Show "Game Over" Screen
@enduml
```

## Modèle Conceptuel de Données (MCD)

<!-- Placez votre image du MCD ci-dessous -->
<div align="center">
    <img src="diagrams/MCD_base.jpg" alt="Modèle Conceptuel de Données" width="800"/>
    <p><i>Figure: Modèle Conceptuel de Données (MCD)</i></p>
</div>
