# Database Setup Instructies

## Stap 1: MySQL Installeren

Als je MySQL nog niet hebt geïnstalleerd:
- Download MySQL van: https://dev.mysql.com/downloads/mysql/
- Installeer MySQL Server
- Onthoud het root wachtwoord dat je instelt

## Stap 2: Database Aanmaken

### Optie A: Via MySQL Command Line

1. Open Command Prompt of Terminal
2. Log in op MySQL:
```bash
mysql -u root -p
```

3. Voer het wachtwoord in
4. Voer de volgende commando's uit:
```sql
CREATE DATABASE klimaat_thuis;
USE klimaat_thuis;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO users (username, password) VALUES ('test', 'test123');
```

### Optie B: Via SQL Script

1. Open Command Prompt in de project folder
2. Voer uit:
```bash
mysql -u root -p < database_setup.sql
```

## Stap 3: Database Credentials Aanpassen

Als je andere credentials gebruikt, pas deze aan in:
`src/main/java/com/klimaat/app/models/Database.java`

```java
private static final String URL = "jdbc:mysql://localhost:3306/klimaat_thuis";
private static final String USER = "test";  // Pas aan indien nodig
private static final String PASSWORD = "test123";  // Vul je wachtwoord in
```

## Stap 4: MySQL Connector Dependency

De MySQL connector is al toegevoegd aan pom.xml:
```xml
<dependency>
    <groupId>mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
    <version>8.0.33</version>
</dependency>
```

## Stap 5: Test de Connectie

1. Start de applicatie:
```bash
mvnw javafx:run
```

2. Probeer in te loggen met:
   - Gebruikersnaam: `test`
   - Wachtwoord: `test123`

## Veelvoorkomende Problemen

### Probleem: "Access denied for user"
**Oplossing**: Controleer username en password in Database.java

### Probleem: "Unknown database 'klimaat_thuis'"
**Oplossing**: Voer de CREATE DATABASE commando's opnieuw uit

### Probleem: "Communications link failure"
**Oplossing**: 
- Controleer of MySQL server draait
- Controleer of de poort 3306 correct is
- Controleer firewall instellingen

### Probleem: "No suitable driver found"
**Oplossing**: 
- Voer `mvnw clean install` uit
- Controleer of mysql-connector-java in pom.xml staat

## Database Structuur

### Tabel: users

| Kolom | Type | Beschrijving |
|-------|------|--------------|
| id | INT | Primary key, auto increment |
| username | VARCHAR(50) | Gebruikersnaam (uniek) |
| password | VARCHAR(100) | Wachtwoord (plain text) |
| created_at | TIMESTAMP | Aanmaakdatum |

**Let op**: In productie moet je wachtwoorden encrypten met bcrypt of een andere hash functie!

## Handige MySQL Commando's

```sql
-- Toon alle gebruikers
SELECT * FROM users;

-- Voeg een gebruiker toe
INSERT INTO users (username, password) VALUES ('jan', 'wachtwoord123');

-- Update wachtwoord
UPDATE users SET password = 'nieuw123' WHERE username = 'jan';

-- Verwijder gebruiker
DELETE FROM users WHERE username = 'jan';

-- Toon database structuur
DESCRIBE users;
```
