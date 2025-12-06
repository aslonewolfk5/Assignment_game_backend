CREATE DATABASE IF NOT EXISTS game_db;
USE game_db;

-- PLAYER TABLE
CREATE TABLE `player` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `device_id` varchar(255) DEFAULT NULL,
  `platform` varchar(255) DEFAULT NULL,
  `username` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- PLAYER_PROGRESS TABLE
CREATE TABLE `player_progress` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `cash` int DEFAULT NULL,
  `country` varchar(255) DEFAULT NULL,
  `gem` int DEFAULT NULL,
  `gold` int DEFAULT NULL,
  `last_active_time` datetime(6) DEFAULT NULL,
  `level` int DEFAULT NULL,
  `player_rank` int DEFAULT NULL,
  `user_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK91stjivbhwljlhfmv2g31ijbi` (`user_id`),
  CONSTRAINT `FK91stjivbhwljlhfmv2g31ijbi` FOREIGN KEY (`user_id`) REFERENCES `player` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- SCORE TABLE
CREATE TABLE `score` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `country` varchar(255) DEFAULT NULL,
  `game_id` int DEFAULT NULL,
  `score` int DEFAULT NULL,
  `timestamp` datetime(6) DEFAULT NULL,
  `user_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKkk3rimvuokqfn3oet1c1i1jt5` (`user_id`),
  CONSTRAINT `FKkk3rimvuokqfn3oet1c1i1jt5` FOREIGN KEY (`user_id`) REFERENCES `player` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
