# Klimaat-Thuis JavaFX Applicatie

Een JavaFX applicatie voor het berekenen van CO₂-uitstoot op basis van klimaatgegevens.

## Projectstructuur

```
src/main/java/com/klimaat/app/
├── Main.java
├── controllers/
│   ├── LoginController.java
│   ├── RegisterController.java
│   ├── ForgotPasswordController.java
│   ├── HomeController.java
│   └── ResultController.java
└── models/
    ├── User.java
    ├── CO2Calculator.java
    └── Database.java

src/main/resources/com/klimaat/app/
├── login.fxml
├── register.fxml
├── forgotpassword.fxml
├── home.fxml
├── result.fxml
└── style.css
```

## Vereisten

- Java 17 of hoger
- Maven 3.6+
- MySQL 8.0+
- JavaFX 21

## Database Setup

1. Start MySQL server
2. Voer het SQL script uit:
```bash
mysql -u root -p < database_setup.sql
```

3. Pas indien nodig de database credentials aan in `Database.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/klimaat_thuis";
private static final String USER = "root";
private static final String PASSWORD = "";
```

## Installatie en Uitvoeren

### Via Command Line (Aanbevolen)
1. Clone het project
2. Installeer dependencies:

**PowerShell:**
```powershell
.\mvnw clean install
```

**CMD / Git Bash:**
```bash
mvnw clean install
```

3. Run de applicatie:

**PowerShell:**
```powershell
.\mvnw javafx:run
```

**CMD / Git Bash:**
```bash
mvnw javafx:run
```

### Via IntelliJ IDEA
Zie `INTELLIJ_INSTRUCTIES.md` voor gedetailleerde instructies.

**Snelle start**:
- Open Terminal in IntelliJ en voer uit: `.\mvnw javafx:run` (PowerShell) of `mvnw javafx:run` (CMD)
- Of run `Launcher.java` direct vanuit IntelliJ

## Functionaliteit

### 1. Login Scherm
- Inloggen met gebruikersnaam en wachtwoord
- Navigatie naar registratie
- Navigatie naar wachtwoord vergeten

### 2. Registratie Scherm
- Nieuw account aanmaken
- Wachtwoord validatie
- Opslaan in MySQL database

### 3. Wachtwoord Vergeten
- Wachtwoord resetten voor bestaande gebruiker
- Update in database

### 4. Home Scherm (Klimaatgegevens)
- Isolatie kwaliteit selecteren (Goed/Gemiddeld/Slecht)
- Ramen status (Open/Dicht)
- Binnen temperatuur invoeren
- Buiten temperatuur invoeren
- CO₂ berekening

### 5. Resultaat Scherm
- CO₂ uitstoot in kg per dag
- Equivalent in autokilometers
- Tops: wat goed gaat
- Tips: verbeterpunten

## CO₂ Berekening

De berekening gebruikt de volgende formule:
```
baseEmission = (insideTemp - outsideTemp) × isolationFactor × windowFactor
```

Isolatiefactoren:
- Goed: 0.5
- Gemiddeld: 1.0
- Slecht: 2.0

Window factor:
- Open: 1.5
- Dicht: 1.0

Conversie naar kilometers:
```
kmEquivalent = kgCO2 / 0.12
```

## Toekomstige Uitbreidingen

- Arduino/Microbit sensor integratie voor real-time temperatuur
- Wachtwoord encryptie (bcrypt)
- Gebruikersprofielen met geschiedenis
- Grafieken en statistieken
- Export functionaliteit

## Test Account

Gebruikersnaam: `test`  
Wachtwoord: `test123`

## Technologieën

- Java 17
- JavaFX 21
- Maven
- MySQL 8.0
- JDBC
- FXML + SceneBuilder
- CSS

## MVC Structuur

- **Model**: User, CO2Calculator, Database
- **View**: FXML bestanden
- **Controller**: LoginController, RegisterController, etc.
