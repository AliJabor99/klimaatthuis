-- Database Fix Script
-- Dit script lost het "Unknown column 'id'" probleem op

USE klimaat_thuis;

-- Stap 1: Backup huidige data
CREATE TABLE IF NOT EXISTS users_backup AS SELECT * FROM users;

-- Stap 2: Drop de oude tabel
DROP TABLE IF EXISTS users;

-- Stap 3: Maak nieuwe tabel met correcte structuur
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Stap 4: Kopieer data terug (als backup bestaat en kolommen matchen)
-- Uncomment de volgende regel als je data wilt terugzetten:
-- INSERT INTO users (username, password) SELECT username, password FROM users_backup;

-- Stap 5: Voeg test gebruiker toe
INSERT INTO users (username, password) VALUES ('test', 'test123');

-- Stap 6: Controleer resultaat
SELECT 'Nieuwe tabel structuur:' as info;
DESCRIBE users;

SELECT 'Gebruikers in tabel:' as info;
SELECT * FROM users;

-- Stap 7: Verwijder backup (optioneel)
-- DROP TABLE IF EXISTS users_backup;
