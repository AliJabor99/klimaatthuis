# 🔧 Troubleshooting Gids

## Probleem: "Ongeldige gebruikersnaam of wachtwoord"

### Stap 1: Run Database Test
Voer uit in PowerShell:
```powershell
.\mvnw compile exec:java -Dexec.mainClass="com.klimaat.app.DatabaseTest"
```

Of open `DatabaseTest.java` in IntelliJ en klik op de groene play knop.

Dit test automatisch:
- Database connectie
- Of test gebruiker bestaat
- Of login werkt
- Of registratie werkt

### Stap 2: Check Console Output
Wanneer je probeert in te loggen, zie je in de console:

```
=== LOGIN POGING ===
Username ingevoerd: 'test' (lengte: 4)
Password ingevoerd: 'test123' (lengte: 7)
Validatie starten...
Gebruiker 'test' bestaat: true
✓ Login succesvol: 'test' (ID: 1)
Login succesvol! Laden home scherm...
===================
```

Als je `✗ Login mislukt` ziet, ga dan naar Stap 3.

### Stap 3: Check Database Direct

Open MySQL Command Line of MySQL Workbench en voer uit:

```sql
USE klimaat_thuis;

-- Toon alle gebruikers
SELECT * FROM users;

-- Check specifiek de test gebruiker
SELECT * FROM users WHERE username = 'test';
```

**Verwachte output:**
```
+----+----------+----------+---------------------+
| id | username | password | created_at          |
+----+----------+----------+---------------------+
|  1 | test     | test123  | 2024-01-01 12:00:00 |
+----+----------+----------+---------------------+
```

### Stap 4: Mogelijke Oorzaken

#### A. Test gebruiker bestaat niet
**Symptoom**: Query retourneert 0 rijen

**Oplossing**: Voeg test gebruiker toe:
```sql
INSERT INTO klimaat_thuis.users (username, password) VALUES ('test', 'test123');
```

#### B. Wachtwoord is anders
**Symptoom**: Gebruiker bestaat, maar wachtwoord klopt niet

**Oplossing**: Update wachtwoord:
```sql
UPDATE klimaat_thuis.users SET password = 'test123' WHERE username = 'test';
```

#### C. Database naam is verkeerd
**Symptoom**: Console toont "Unknown database"

**Oplossing**: Maak database aan:
```sql
CREATE DATABASE klimaat_thuis;
```

#### D. Spaties in wachtwoord
**Symptoom**: Wachtwoord in database heeft spaties

**Oplossing**: Verwijder spaties:
```sql
UPDATE klimaat_thuis.users SET password = TRIM(password);
```

#### E. Hoofdlettergevoeligheid
**Symptoom**: Username is 'Test' in plaats van 'test'

**Oplossing**: MySQL is standaard niet hoofdlettergevoelig voor usernames, maar check:
```sql
SELECT * FROM users WHERE BINARY username = 'test';
```

### Stap 5: Fresh Start

Als niets werkt, reset de database:

```sql
USE klimaat_thuis;

-- Verwijder alle gebruikers
DELETE FROM users;

-- Voeg test gebruiker toe
INSERT INTO users (username, password) VALUES ('test', 'test123');

-- Controleer
SELECT * FROM users;
```

### Stap 6: Check Database Credentials

Open `src/main/java/com/klimaat/app/models/Database.java` en controleer:

```java
private static final String USER = "root";
private static final String PASSWORD = "Banan070!";  // ← Is dit correct?
```

Test de credentials in MySQL:
```bash
mysql -u root -p
# Voer wachtwoord in: Banan070!
```

Als dit niet werkt, pas het wachtwoord aan in `Database.java`.

## Probleem: "Gebruiker bestaat al" bij registratie

### Check of gebruiker echt bestaat:
```sql
SELECT * FROM klimaat_thuis.users WHERE username = 'jouw_username';
```

### Verwijder gebruiker als nodig:
```sql
DELETE FROM klimaat_thuis.users WHERE username = 'jouw_username';
```

## Probleem: Database connectie mislukt

### Check 1: MySQL draait
**Windows**: Open Services en zoek naar "MySQL"
**Status moet zijn**: Running

### Check 2: Poort 3306 is open
```powershell
netstat -an | findstr 3306
```

Moet tonen:
```
TCP    0.0.0.0:3306           0.0.0.0:0              LISTENING
```

### Check 3: Firewall
Zorg dat MySQL toegang heeft door de firewall.

## Debug Mode

Voor maximale debug output, voeg toe aan `Database.java`:

```java
static {
    // Enable JDBC logging
    DriverManager.setLogWriter(new PrintWriter(System.out));
}
```

## Nog steeds problemen?

1. **Check console output** - Alle debug info staat daar
2. **Run DatabaseTest** - Automatische diagnose
3. **Check database_check.sql** - Voer uit in MySQL
4. **Herstart alles** - Stop app, herstart MySQL, start app opnieuw

## Handige SQL Queries

```sql
-- Toon alle gebruikers met details
SELECT id, username, LENGTH(password) as pwd_length, created_at FROM users;

-- Verwijder alle gebruikers
TRUNCATE TABLE users;

-- Reset auto increment
ALTER TABLE users AUTO_INCREMENT = 1;

-- Voeg test data toe
INSERT INTO users (username, password) VALUES 
    ('test', 'test123'),
    ('admin', 'admin123'),
    ('user', 'password');

-- Update alle wachtwoorden
UPDATE users SET password = 'test123';
```
