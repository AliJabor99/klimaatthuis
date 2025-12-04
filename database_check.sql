-- Database Check en Fix Script
-- Voer dit uit in MySQL om de database te controleren en te fixen

-- Selecteer de database
USE klimaat_thuis;

-- Toon alle gebruikers
SELECT 'Huidige gebruikers in database:' as info;
SELECT id, username, password, created_at FROM users;

-- Toon aantal gebruikers
SELECT 'Totaal aantal gebruikers:' as info;
SELECT COUNT(*) as aantal FROM users;

-- Check of test gebruiker bestaat
SELECT 'Test gebruiker check:' as info;
SELECT * FROM users WHERE username = 'test';

-- Als test gebruiker niet bestaat, voeg toe:
-- Uncomment de volgende regel als je de test gebruiker wilt toevoegen
-- INSERT INTO users (username, password) VALUES ('test', 'test123');

-- Als je alle gebruikers wilt verwijderen en opnieuw beginnen:
-- Uncomment de volgende regels
-- DELETE FROM users;
-- INSERT INTO users (username, password) VALUES ('test', 'test123');

-- Toon tabel structuur
SELECT 'Tabel structuur:' as info;
DESCRIBE users;
