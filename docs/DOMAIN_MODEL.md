# Domain Model - Projet SI

## Acteurs
- **Visiteur** : Utilisateur non connecté, découvre la plateforme.
- **Joueur** : Utilisateur connecté, joue et suit sa progression.
- **Manager** : Modérateur, gère les utilisateurs.
- **Administrateur** : Super-utilisateur, gère la configuration globale.
- **Sponsor** : Partenaire externe pour la publicité.

## Cas d’usage (résumé)
- **UC-01 Jouer au Pong (PvE)** : Lancer une partie contre l'IA si aucun joueur n'est disponible.
- **UC-01b Jouer au Pong (PvP)** : Rejoindre une partie via un code ou via matchmaking automatique.
- **UC-02 S'inscrire** : Création de compte avec email/pseudo unique.
- **UC-03 Se connecter** : Authentification sécurisée pour accéder au profil.
- **UC-04 Consulter Leaderboard** : Voir les 10 meilleurs scores.
- **UC-05 Gérer Profil** : Modifier pseudo/avatar, voir historique, supprimer compte.
- **UC-06 Administration** : Bannir utilisateur, Activer/Désactiver jeux.

## Entités

### User
- **Attributs** : id (UUID), email (String), pseudo (String), password (String), avatar (String), isBanned (Boolean)
- **Règles** :
    - Email unique, Pseudo unique.
    - **Sécurité** : Le mot de passe haché ne doit jamais transiter vers le frontend. L'API doit utiliser des DTO (Data Transfer Objects) pour renvoyer les données utilisateur sans le hash.

### Game
- **Attributs** : id (UUID), name (String), isActive (Boolean), config (JSON)
- **Règles** : Un seul jeu "Pong" actif pour le MVP.

### GameSession
- **Attributs** : id (UUID), accessCode (String, Optionnel), mode (GameMode), startedAt (DateTime), endedAt (DateTime), scorePlayer1 (Int), scorePlayer2 (Int), difficulty (String)
- **Règles** :
    - En mode **PvP**, attend un second joueur (`WAITING_FOR_PLAYER`) avant de passer `IN_PROGRESS`.
    - Si un code est fourni, la partie est privée. Sinon, publique (matchmaking).
    - Durée max 3 minutes.

### Score
- **Attributs** : id (UUID), value (Int), recordedAt (DateTime)
- **Règles** : Positif uniquement. En PvP, deux scores peuvent être générés (un par joueur).

## Relations (cardinalités)
- User 1..N GameSession (Un joueur joue plusieurs parties, soit en P1 soit en P2)
- User 1..N Score (Un joueur a plusieurs scores)
- Game 1..N GameSession (Un jeu a plusieurs sessions)
- GameSession 0..2 Score (Une session *terminée* produit un score pour chaque participant humain)

## Enums
- **Role** : VISITOR, PLAYER, MANAGER, ADMIN
- **GameStatus** : WAITING_FOR_PLAYER, IN_PROGRESS, COMPLETED, ABORTED, PAUSED
- **GameMode** : PVE (Contre IA), PVP (Contre Joueur)
- **Difficulty** : EASY, HARD

## Règles métier
- **R1** : Un utilisateur banni ne peut pas se connecter.
- **R2** : Une partie ne peut pas durer plus de 3 minutes (limite hard) pour le PONG.
- **R3** : Le score est validé uniquement si la session est terminée correctement (COMPLETED).
- **R4** : Les managers ne peuvent pas modifier la configuration des jeux (réservé Admin).
- **R5 (Matchmaking)** : Si un joueur cherche une partie (PvP Public) et qu'aucune n'est disponible, il peut choisir d'attendre ou de jouer contre l'IA (PvE).

## Diagramme de Classes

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
        WAITING_FOR_PLAYER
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

## Diagramme de Séquence (Game Flow)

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
    <img src="diagrams/MCD_base.png" alt="Modèle Conceptuel de Données" width="800"/>
    <p><i>Figure: Modèle Conceptuel de Données (MCD)</i></p>
</div>
