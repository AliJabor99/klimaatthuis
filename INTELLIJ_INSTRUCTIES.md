# IntelliJ IDEA Instructies

## Applicatie Starten

### Optie 1: Via Maven (Aanbevolen)
1. Open de Terminal in IntelliJ (onderaan)
2. Voer uit:

**PowerShell:**
```powershell
.\mvnw clean javafx:run
```

**CMD:**
```cmd
mvnw clean javafx:run
```

**Git Bash / Linux / Mac:**
```bash
./mvnw clean javafx:run
```

### Optie 2: Via IntelliJ Run Configuration
1. Klik rechtsboven op de run configuratie dropdown
2. Selecteer "Klimaat-Thuis"
3. Klik op de groene play knop

### Optie 3: Via Launcher klasse
1. Open `src/main/java/com/klimaat/app/Launcher.java`
2. Klik op de groene play knop naast de main methode
3. Selecteer "Run 'Launcher.main()'"

## Problemen Oplossen

### Probleem: "Cannot access class com.example.klimaatthuisprototype.HelloApplication"
**Oplossing**: De oude bestanden zijn verwijderd. Gebruik een van de bovenstaande opties.

### Probleem: "Error: JavaFX runtime components are missing"
**Oplossing**: 
1. Gebruik Maven: `mvnw clean javafx:run`
2. Of voeg VM options toe aan je run configuratie:
```
--module-path "PATH_TO_JAVAFX_SDK/lib" --add-modules javafx.controls,javafx.fxml
```

### Probleem: "Module not found" of "Package does not exist"
**Oplossing**:
1. Klik op File → Invalidate Caches → Invalidate and Restart
2. Wacht tot IntelliJ opnieuw indexeert
3. Voer uit: `mvnw clean install`

### Probleem: Database connectie mislukt
**Oplossing**: Zie DATABASE_INSTRUCTIES.md

## Project Structuur Vernieuwen

Als IntelliJ de nieuwe structuur niet herkent:
1. Klik rechts op `pom.xml`
2. Selecteer "Maven" → "Reload Project"
3. Of klik op het Maven icoon rechts → Reload All Maven Projects

## Java Versie Controleren

Zorg dat je Java 17 of hoger gebruikt:
1. File → Project Structure → Project
2. Controleer "SDK": moet Java 17+ zijn
3. Controleer "Language level": moet 17 zijn

## Maven Dependencies Downloaden

Als dependencies ontbreken:
1. Open Maven tool window (rechts)
2. Klik op het refresh icoon
3. Of voer uit in PowerShell: `.\mvnw clean install`

## Console Output

Bij het starten zie je:
```
=== Database Connectie Test ===
Database connectie succesvol!
================================
```

Als je een foutmelding ziet, controleer dan:
- MySQL server draait
- Database 'klimaat_thuis' bestaat
- Credentials in Database.java kloppen

## Sneltoetsen

- **Run**: Shift + F10
- **Debug**: Shift + F9
- **Stop**: Ctrl + F2
- **Terminal**: Alt + F12
