# 🚀 Snelstart Gids - Klimaat-Thuis

## Stap 1: Database Setup (Eenmalig)

### MySQL Starten
Zorg dat MySQL draait op je computer.

### Database Aanmaken
Open MySQL Command Line of MySQL Workbench en voer uit:

```sql
CREATE DATABASE klimaat_thuis;
USE klimaat_thuis;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Test gebruiker aanmaken
INSERT INTO users (username, password) VALUES ('test', 'test123');
```

### Database Credentials Controleren
Open `src/main/java/com/klimaat/app/models/Database.java` en controleer:
```java
private static final String USER = "root";
private static final String PASSWORD = "Banan070!";  // ← Pas aan naar jouw wachtwoord
```

## Stap 2: Applicatie Starten

### In PowerShell (IntelliJ Terminal):
```powershell
.\mvnw clean javafx:run
```

### In CMD:
```cmd
mvnw clean javafx:run
```

### Of via IntelliJ:
1. Open `src/main/java/com/klimaat/app/Launcher.java`
2. Klik op de groene play knop naast `public static void main`
3. Selecteer "Run 'Launcher.main()'"

## Stap 3: Inloggen

Bij het starten zie je in de console:
```
=== Database Connectie Test ===
Database URL: jdbc:mysql://localhost:3306/klimaat_thuis
Database User: root
✓ Database connectie succesvol!
✓ Tabel 'users' gevonden
✓ Aantal gebruikers in database: 1
================================
```

### Test Account:
- **Gebruikersnaam**: `test`
- **Wachtwoord**: `test123`

### Of maak een nieuw account:
1. Klik op "Account aanmaken"
2. Vul een gebruikersnaam in (minimaal 3 tekens)
3. Vul een wachtwoord in (minimaal 4 tekens)
4. Herhaal het wachtwoord
5. Klik op "Registreren"

## Stap 4: CO₂ Berekenen

1. Selecteer isolatie kwaliteit (Goed/Gemiddeld/Slecht)
2. Kies ramen status (Open/Dicht)
3. Vul binnen temperatuur in (bijv. 21.0)
4. Vul buiten temperatuur in (bijv. 5.0)
5. Klik op "Bereken CO₂"

Je krijgt nu:
- CO₂ uitstoot in kg per dag
- Equivalent in autokilometers
- Tops: wat je goed doet
- Tips: wat je kunt verbeteren

## ⚠️ Veelvoorkomende Problemen

### "mvnw is not recognized"
**Oplossing**: Gebruik `.\mvnw` in PowerShell of `mvnw` in CMD

### "Database connectie mislukt"
**Oplossing**: 
1. Controleer of MySQL draait
2. Controleer wachtwoord in `Database.java`
3. Voer database setup SQL uit

### "Tabel 'users' niet gevonden"
**Oplossing**: Voer de CREATE TABLE query uit (zie Stap 1)

### "Access denied for user"
**Oplossing**: Pas het wachtwoord aan in `Database.java` regel 17

### "Ongeldige gebruikersnaam of wachtwoord"
**Oplossing**: 
1. Check console output voor debug info
2. Controleer of gebruiker in database staat: `SELECT * FROM users;`
3. Probeer een nieuw account aan te maken

## 📝 Console Output Begrijpen

Bij elke actie zie je debug output:

```
Gebruiker 'test' bestaat: true
✓ Login succesvol: 'test' (ID: 1)
```

Of bij fouten:
```
✗ Login mislukt: ongeldige credentials voor 'jan'
```

Dit helpt je om te zien wat er gebeurt!

## 🎯 Volgende Stappen

- Experimenteer met verschillende isolatie waarden
- Test met verschillende temperaturen
- Bekijk de tips voor energiebesparing
- Maak meerdere accounts aan om het systeem te testen

## 📚 Meer Informatie

- **Database details**: Zie `DATABASE_INSTRUCTIES.md`
- **IntelliJ specifiek**: Zie `INTELLIJ_INSTRUCTIES.md`
- **Volledige documentatie**: Zie `README.md`
