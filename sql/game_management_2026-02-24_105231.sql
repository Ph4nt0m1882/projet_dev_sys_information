-- MySQL dump 10.13  Distrib 8.0.33, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: game_management
-- ------------------------------------------------------
-- Server version	9.6.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ 'c63869f7-1095-11f1-9c53-3e3707b61959:1-110';

--
-- Table structure for table `Game`
--

DROP TABLE IF EXISTS `Game`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Game` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'Primary Key',
  `name` varchar(255) NOT NULL COMMENT 'Game name',
  `nbr_players_max` int NOT NULL DEFAULT '2' COMMENT 'Maximum number of players',
  `duration_max` int NOT NULL DEFAULT '-1' COMMENT 'Maximum duration of the game in minutes (-1 = infinity)',
  `description` text COMMENT 'Game description',
  `is_active` tinyint(1) NOT NULL DEFAULT '1' COMMENT 'Indicates if the game is available for play',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Timestamp of when the game was created',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='Table to store game information';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `Game_sessions`
--

DROP TABLE IF EXISTS `Game_sessions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Game_sessions` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'Primary Key',
  `game_id` int NOT NULL COMMENT 'Foreign Key to games table',
  `started_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Timestamp when the game session started',
  `ended_at` datetime DEFAULT NULL COMMENT 'Timestamp when the game session ended',
  `AI_opponent` tinyint(1) NOT NULL DEFAULT '0' COMMENT 'Indicates if the opponent is an AI',
  `status` enum('not started','active','completed','abandoned','cancelled') NOT NULL DEFAULT 'not started' COMMENT 'Status of the game session',
  PRIMARY KEY (`id`),
  KEY `fk_game_session` (`game_id`),
  CONSTRAINT `fk_game_session` FOREIGN KEY (`game_id`) REFERENCES `Game` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='Table to store game session information';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `Score`
--

DROP TABLE IF EXISTS `Score`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Score` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'Primary Key',
  `user_id` int NOT NULL COMMENT 'User ID',
  `session_id` int NOT NULL COMMENT 'Session ID',
  `score` int DEFAULT NULL COMMENT 'Score',
  `achieved_at` datetime DEFAULT NULL COMMENT 'Time when the score was achieved',
  PRIMARY KEY (`id`),
  KEY `fk_user_score` (`user_id`),
  KEY `fk_session_score` (`session_id`),
  CONSTRAINT `fk_session_score` FOREIGN KEY (`session_id`) REFERENCES `Game_sessions` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_user_score` FOREIGN KEY (`user_id`) REFERENCES `User` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `Session_player`
--

DROP TABLE IF EXISTS `Session_player`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Session_player` (
  `session_id` int NOT NULL,
  `player_id` int NOT NULL,
  `joined_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `score_temp` int NOT NULL DEFAULT '0',
  `is_winner` tinyint(1) NOT NULL DEFAULT '0',
  PRIMARY KEY (`session_id`,`player_id`),
  KEY `fk_player` (`player_id`),
  CONSTRAINT `fk_player` FOREIGN KEY (`player_id`) REFERENCES `User` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_session` FOREIGN KEY (`session_id`) REFERENCES `Game_sessions` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `User`
--

DROP TABLE IF EXISTS `User`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `User` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'Primary Key',
  `pseudo` varchar(255) NOT NULL COMMENT 'User pseudonym',
  `email` varchar(255) NOT NULL COMMENT 'User email address',
  `image` varchar(255) NOT NULL DEFAULT 'identicon' COMMENT 'User profile image URL, by default set to identicon',
  `role` enum('admin','user') NOT NULL DEFAULT 'user' COMMENT 'User role, either admin or user',
  `is_banned` tinyint(1) NOT NULL DEFAULT '0' COMMENT 'Indicates if the user is banned',
  `password_hash` varchar(255) NOT NULL COMMENT 'Hashed password for user authentication',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT 'Timestamp of when the user was created',
  `last_login` timestamp NULL DEFAULT NULL COMMENT 'Timestamp of the user''s last login',
  PRIMARY KEY (`id`),
  UNIQUE KEY `email` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `User_stats`
--

DROP TABLE IF EXISTS `User_stats`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `User_stats` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'Primary Key',
  `user_id` int NOT NULL COMMENT 'Foreign Key to User table',
  `total_logins` int NOT NULL DEFAULT '0' COMMENT 'Total number of logins',
  `total_games_played` int NOT NULL DEFAULT '0' COMMENT 'Total number of games played',
  `total_wins` int NOT NULL DEFAULT '0' COMMENT 'Total number of wins',
  `total_losses` int NOT NULL DEFAULT '0' COMMENT 'Total number of losses',
  `total_score` int NOT NULL DEFAULT '0' COMMENT 'Total score accumulated',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Record update timestamp',
  PRIMARY KEY (`id`),
  KEY `fk_user_stats` (`user_id`),
  CONSTRAINT `fk_user_stats` FOREIGN KEY (`user_id`) REFERENCES `User` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping routines for database 'game_management'
--
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-02-24 10:53:09
