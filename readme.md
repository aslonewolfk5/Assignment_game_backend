# Game Backend Assignment

A RESTful backend service for mobile game that handles player management, progress tracking, score submission, and leaderboard functionality.

---

## Features

- Player registration with device ID and username
- Save and update player progression (level, rank, currency)
- Submit game scores
- Global leaderboard
- Country-specific leaderboards

---

## Tech Stack

- **Java**: 17
- **Framework**: Spring Boot 3.x
- **Database**: MySQL 8.x
- **Build Tool**: Gradle
- **ORM**: Spring Data JPA

---

## Project Structure

```
game_backend/
├── src/main/java/com/example/game_backend/
│   ├── entity/
│   │   ├── Player.java
│   │   ├── PlayerProgress.java
│   │   └── Score.java
│   ├── repository/
│   │   ├── PlayerRepository.java
│   │   ├── PlayerProgressRepository.java
│   │   └── ScoreRepository.java
│   ├── controller/
│   │   ├── PlayerController.java
│   │   └── LeaderboardController.java
│   └── GameBackendApplication.java
├── src/main/resources/
│   ├── application.properties
│   └── schema.sql
├── jar/
│   └── game_backend-0.0.1-SNAPSHOT.jar
├── build.gradle
└── settings.gradle
```

---

## Prerequisites

- **JDK 17** or higher
- **MySQL 8.x**
- **Gradle** 

---

## Setup & Installation

### 1. Clone the Repository

```bash
git clone https://github.com/aslonewolfk5/Assignment_game_backend.git
cd game_backend
```

### 2. Configure Database

Create a MySQL database:

```sql
CREATE DATABASE game_db;
```

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/game_db
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

### 3. Initialize Database

Run the provided `schema.sql`:

```bash
mysql -u root -p game_db < src/main/resources/schema.sql
```

---

## API Documentation

### Base URL
```
http://localhost:8080/api
```

### Endpoints

#### 1. Register Player
**POST** `/players/register`

**Request:**
```json
{
  "deviceId": "abc123",
  "username": "player1",
  "platform": "Android"
}
```

**Response:**
```json
{
  "id": 1,
  "deviceId": "abc123",
  "username": "player1",
  "platform": "Android"
}
```

---

#### 2. Save Player Progression
**POST** `/players/progression`

**Request:**
```json
{
  "userId": 1,
  "level": 5,
  "rank": 10,
  "gold": 100,
  "cash": 50,
  "gem": 3,
  "country": "IN"
}
```

---

#### 3. Submit Score
**POST** `/leaderboard/submit`

**Request:**
```json
{
  "userId": 1,
  "gameId": 10,
  "score": 2000,
  "country": "IN"
}
```

---

#### 4. Get Global Leaderboard
**GET** `/leaderboard/top?gameId=10`

**Response:**
```json
[
  {
    "userId": 1,
    "username": "player1",
    "score": 2000,
    "country": "IN"
  },
  {
    "userId": 2,
    "username": "player2",
    "score": 1800,
    "country": "US"
  }
]
```

---

#### 5. Get Country-Specific Leaderboard
**GET** `/leaderboard/top/country?gameId=10&country=IN`

**Response:**
```json
[
  {
    "userId": 1,
    "username": "player1",
    "score": 2000,
    "country": "IN"
  }
]
```

---

## Database Schema

### players
```sql
CREATE TABLE players (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_id VARCHAR(255) UNIQUE NOT NULL,
    username VARCHAR(255) NOT NULL,
    platform VARCHAR(50)
);
```

### player_progress
```sql
CREATE TABLE player_progress (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    level INT DEFAULT 0,
    rank INT DEFAULT 0,
    gold INT DEFAULT 0,
    cash INT DEFAULT 0,
    gem INT DEFAULT 0,
    country VARCHAR(10),
    FOREIGN KEY (user_id) REFERENCES players(id)
);
```

### scores
```sql
CREATE TABLE scores (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    game_id INT NOT NULL,
    score INT NOT NULL,
    country VARCHAR(10),
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES players(id)
);
```

---

## Running the Application

### Using Pre-built JAR

```bash
java -jar jar/game_backend-0.0.1-SNAPSHOT.jar
```


The application will start on **http://localhost:8080**

---

## Testing the APIs

Use **Postman** or **cURL**.

Example cURL:

```bash
curl -X POST http://localhost:8080/api/players/register \
  -H "Content-Type: application/json" \
  -d '{"deviceId":"test123","username":"testuser","platform":"Android"}'
```