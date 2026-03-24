-- Suppression des tables existantes (ordre respectant les clés étrangères)
DROP TABLE IF EXISTS "User_stats" CASCADE;
DROP TABLE IF EXISTS "Session_player" CASCADE;
DROP TABLE IF EXISTS "Score" CASCADE;
DROP TABLE IF EXISTS "Game_sessions" CASCADE;
DROP TABLE IF EXISTS "Game" CASCADE;
DROP TABLE IF EXISTS "User" CASCADE;

-- Création des types ENUM (Postgres utilise des types dédiés)
CREATE TYPE session_status AS ENUM ('not started', 'active', 'completed', 'abandoned', 'cancelled');
CREATE TYPE user_role AS ENUM ('admin', 'user');

-- Table User
CREATE TABLE "User" (
  "id" SERIAL PRIMARY KEY,
  "pseudo" varchar(255) NOT NULL,
  "email" varchar(255) NOT NULL UNIQUE,
  "image" varchar(255) NOT NULL DEFAULT 'identicon',
  "role" user_role NOT NULL DEFAULT 'user',
  "is_banned" boolean NOT NULL DEFAULT false,
  "password_hash" varchar(255) NOT NULL,
  "created_at" timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  "last_login" timestamp DEFAULT NULL
);

-- Table Game
CREATE TABLE "Game" (
  "id" SERIAL PRIMARY KEY,
  "name" varchar(255) NOT NULL,
  "nbr_players_max" int NOT NULL DEFAULT 2,
  "duration_max" int NOT NULL DEFAULT -1,
  "description" text,
  "is_active" boolean NOT NULL DEFAULT true,
  "created_at" timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Table Game_sessions
CREATE TABLE "Game_sessions" (
  "id" SERIAL PRIMARY KEY,
  "game_id" int NOT NULL,
  "started_at" timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  "ended_at" timestamp DEFAULT NULL,
  "AI_opponent" boolean NOT NULL DEFAULT false,
  "status" session_status NOT NULL DEFAULT 'not started',
  CONSTRAINT "fk_game_session" FOREIGN KEY ("game_id") REFERENCES "Game" ("id") ON DELETE CASCADE ON UPDATE CASCADE
);

-- Table Score
CREATE TABLE "Score" (
  "id" SERIAL PRIMARY KEY,
  "user_id" int NOT NULL,
  "session_id" int NOT NULL,
  "score" int DEFAULT NULL,
  "achieved_at" timestamp DEFAULT NULL,
  CONSTRAINT "fk_session_score" FOREIGN KEY ("session_id") REFERENCES "Game_sessions" ("id") ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT "fk_user_score" FOREIGN KEY ("user_id") REFERENCES "User" ("id") ON DELETE CASCADE ON UPDATE CASCADE
);

-- Table Session_player
CREATE TABLE "Session_player" (
  "session_id" int NOT NULL,
  "player_id" int NOT NULL,
  "joined_at" timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  "score_temp" int NOT NULL DEFAULT 0,
  "is_winner" boolean NOT NULL DEFAULT false,
  PRIMARY KEY ("session_id", "player_id"),
  CONSTRAINT "fk_player" FOREIGN KEY ("player_id") REFERENCES "User" ("id") ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT "fk_session" FOREIGN KEY ("session_id") REFERENCES "Game_sessions" ("id") ON DELETE CASCADE ON UPDATE CASCADE
);

-- Table User_stats
CREATE TABLE "User_stats" (
  "id" SERIAL PRIMARY KEY,
  "user_id" int NOT NULL UNIQUE,
  "total_logins" int NOT NULL DEFAULT 0,
  "total_games_played" int NOT NULL DEFAULT 0,
  "total_wins" int NOT NULL DEFAULT 0,
  "total_losses" int NOT NULL DEFAULT 0,
  "total_score" int NOT NULL DEFAULT 0,
  "updated_at" timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT "fk_user_stats" FOREIGN KEY ("user_id") REFERENCES "User" ("id") ON DELETE CASCADE ON UPDATE CASCADE
);

-- Trigger pour mettre à jour 'updated_at' sur User_stats (Postgres n'a pas de "ON UPDATE CURRENT_TIMESTAMP" natif)
CREATE OR REPLACE FUNCTION update_modified_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = now();
    RETURN NEW;
END;
$$ language 'plpgsql';

CREATE TRIGGER update_user_stats_modtime
    BEFORE UPDATE ON "User_stats"
    FOR EACH ROW
    EXECUTE PROCEDURE update_modified_column();