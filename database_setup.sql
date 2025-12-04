-- Database setup voor Klimaat-Thuis applicatie

-- Maak database aan
CREATE DATABASE IF NOT EXISTS klimaat_thuis;

-- Gebruik de database
USE klimaat_thuis;

-- Maak users tabel aan
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Voeg een test gebruiker toe (optioneel)
-- Gebruikersnaam: test, Wachtwoord: test123
INSERT INTO users (username, password) VALUES ('test', 'test123');

-- Toon alle gebruikers
SELECT * FROM users;
