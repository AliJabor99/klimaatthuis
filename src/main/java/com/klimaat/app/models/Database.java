package com.klimaat.app.models;

import java.sql.*;

/**
 * Database klasse voor MySQL connectie en operaties
 * Bevat alle CRUD operaties voor gebruikersbeheer
 */
public class Database {
    
    // Database configuratie
    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DATABASE_NAME = "klimaat_thuis";
    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE_NAME 
                                    + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "Banan070!";
    
    // Timeout settings
    private static final int CONNECTION_TIMEOUT = 5000; // 5 seconden

    /**
     * Maakt connectie met de database
     * @return Connection object
     * @throws SQLException bij connectiefout
     */
    private static Connection getConnection() throws SQLException {
        try {
            // Laad MySQL driver expliciet (voor oudere Java versies)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL Driver niet gevonden: " + e.getMessage());
            throw new SQLException("MySQL Driver niet beschikbaar", e);
        }
        
        // Maak connectie met timeout
        DriverManager.setLoginTimeout(CONNECTION_TIMEOUT / 1000);
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    /**
     * Test de database connectie en database structuur
     * @return true als connectie en structuur correct zijn
     */
    public static boolean testConnection() {
        System.out.println("Database URL: " + URL);
        System.out.println("Database User: " + USER);
        
        try (Connection conn = getConnection()) {
            System.out.println("✓ Database connectie succesvol!");
            
            // Test of de users tabel bestaat
            DatabaseMetaData metaData = conn.getMetaData();
            ResultSet tables = metaData.getTables(DATABASE_NAME, null, "users", null);
            
            if (tables.next()) {
                System.out.println("✓ Tabel 'users' gevonden");
                
                // Toon aantal gebruikers
                try (Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as count FROM users")) {
                    if (rs.next()) {
                        System.out.println("✓ Aantal gebruikers in database: " + rs.getInt("count"));
                    }
                }
                return true;
            } else {
                System.err.println("✗ Tabel 'users' niet gevonden!");
                System.err.println("  Voer database_setup.sql uit om de tabel aan te maken.");
                return false;
            }
            
        } catch (SQLException e) {
            System.err.println("✗ Database connectie mislukt!");
            System.err.println("  Error: " + e.getMessage());
            System.err.println("  SQL State: " + e.getSQLState());
            System.err.println("  Error Code: " + e.getErrorCode());
            
            // Geef specifieke hulp op basis van error
            if (e.getMessage().contains("Access denied")) {
                System.err.println("\n  → Controleer username en password in Database.java");
            } else if (e.getMessage().contains("Unknown database")) {
                System.err.println("\n  → Database 'klimaat_thuis' bestaat niet");
                System.err.println("  → Voer uit: CREATE DATABASE klimaat_thuis;");
            } else if (e.getMessage().contains("Communications link failure")) {
                System.err.println("\n  → MySQL server draait niet");
                System.err.println("  → Start MySQL service");
            }
            
            return false;
        }
    }

    /**
     * Registreert een nieuwe gebruiker
     * @param username gebruikersnaam (niet null, niet leeg)
     * @param password wachtwoord (niet null, niet leeg)
     * @return true als registratie succesvol is
     */
    public static boolean registerUser(String username, String password) {
        // Input validatie
        if (username == null || username.trim().isEmpty()) {
            System.err.println("Registratie mislukt: gebruikersnaam is leeg");
            return false;
        }
        if (password == null || password.isEmpty()) {
            System.err.println("Registratie mislukt: wachtwoord is leeg");
            return false;
        }
        
        // Check of gebruiker al bestaat
        if (userExists(username)) {
            System.out.println("Registratie mislukt: gebruiker '" + username + "' bestaat al");
            return false;
        }
        
        String query = "INSERT INTO users (username, password) VALUES (?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, username.trim());
            stmt.setString(2, password);
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                // Haal de gegenereerde ID op
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int userId = generatedKeys.getInt(1);
                        System.out.println("✓ Gebruiker geregistreerd: '" + username + "' (ID: " + userId + ")");
                        return true;
                    }
                }
            }
            
            System.err.println("✗ Registratie mislukt: geen rijen toegevoegd");
            return false;
            
        } catch (SQLException e) {
            System.err.println("✗ Database fout bij registreren: " + e.getMessage());
            
            // Specifieke error handling
            if (e.getErrorCode() == 1062) { // Duplicate entry
                System.err.println("  → Gebruikersnaam bestaat al");
            }
            
            return false;
        }
    }

    /**
     * Valideert login credentials
     * @param username gebruikersnaam
     * @param password wachtwoord
     * @return true als credentials correct zijn
     */
    public static boolean validateLogin(String username, String password) {
        // Input validatie
        if (username == null || username.trim().isEmpty() || password == null || password.isEmpty()) {
            System.err.println("Login validatie mislukt: lege credentials");
            return false;
        }
        
        String query = "SELECT id, username FROM users WHERE username = ? AND password = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, username.trim());
            stmt.setString(2, password);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int userId = rs.getInt("id");
                    String dbUsername = rs.getString("username");
                    System.out.println("✓ Login succesvol: '" + dbUsername + "' (ID: " + userId + ")");
                    return true;
                } else {
                    System.out.println("✗ Login mislukt: ongeldige credentials voor '" + username + "'");
                    return false;
                }
            }
            
        } catch (SQLException e) {
            System.err.println("✗ Database fout bij login: " + e.getMessage());
            return false;
        }
    }

    /**
     * Update het wachtwoord van een gebruiker
     * @param username gebruikersnaam
     * @param newPassword nieuw wachtwoord
     * @return true als update succesvol is
     */
    public static boolean updatePassword(String username, String newPassword) {
        // Input validatie
        if (username == null || username.trim().isEmpty()) {
            System.err.println("Wachtwoord update mislukt: gebruikersnaam is leeg");
            return false;
        }
        if (newPassword == null || newPassword.isEmpty()) {
            System.err.println("Wachtwoord update mislukt: nieuw wachtwoord is leeg");
            return false;
        }
        
        // Check of gebruiker bestaat
        if (!userExists(username)) {
            System.out.println("Wachtwoord update mislukt: gebruiker '" + username + "' bestaat niet");
            return false;
        }
        
        String query = "UPDATE users SET password = ? WHERE username = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, newPassword);
            stmt.setString(2, username.trim());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                System.out.println("✓ Wachtwoord geupdate voor '" + username + "'");
                return true;
            } else {
                System.err.println("✗ Wachtwoord update mislukt: geen rijen gewijzigd");
                return false;
            }
            
        } catch (SQLException e) {
            System.err.println("✗ Database fout bij wachtwoord update: " + e.getMessage());
            return false;
        }
    }

    /**
     * Controleert of een gebruiker bestaat
     * @param username gebruikersnaam
     * @return true als gebruiker bestaat
     */
    public static boolean userExists(String username) {
        // Input validatie
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        
        String query = "SELECT COUNT(*) as count FROM users WHERE username = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, username.trim());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    boolean exists = rs.getInt("count") > 0;
                    System.out.println("Gebruiker '" + username + "' bestaat: " + exists);
                    return exists;
                }
            }
            
            return false;
            
        } catch (SQLException e) {
            System.err.println("✗ Database fout bij userExists check: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Haalt gebruikersinformatie op (zonder wachtwoord)
     * @param username gebruikersnaam
     * @return User object of null als niet gevonden
     */
    public static User getUser(String username) {
        if (username == null || username.trim().isEmpty()) {
            return null;
        }
        
        String query = "SELECT id, username FROM users WHERE username = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            
            stmt.setString(1, username.trim());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setId(rs.getInt("id"));
                    user.setUsername(rs.getString("username"));
                    return user;
                }
            }
            
            return null;
            
        } catch (SQLException e) {
            System.err.println("✗ Database fout bij getUser: " + e.getMessage());
            return null;
        }
    }
}
