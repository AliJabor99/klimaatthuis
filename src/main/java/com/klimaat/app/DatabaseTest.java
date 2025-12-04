package com.klimaat.app;

import com.klimaat.app.models.Database;

/**
 * Test utility om database connectie en data te controleren
 */
public class DatabaseTest {
    
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("DATABASE TEST UTILITY");
        System.out.println("=================================\n");
        
        // Test 1: Connectie
        System.out.println("TEST 1: Database Connectie");
        System.out.println("---------------------------------");
        boolean connected = Database.testConnection();
        System.out.println();
        
        if (!connected) {
            System.err.println("❌ Database connectie mislukt!");
            System.err.println("   Fix de connectie eerst voordat je verder gaat.");
            return;
        }
        
        // Test 2: Check of test gebruiker bestaat
        System.out.println("TEST 2: Test Gebruiker Check");
        System.out.println("---------------------------------");
        boolean testUserExists = Database.userExists("test");
        System.out.println();
        
        // Test 3: Probeer in te loggen met test account
        System.out.println("TEST 3: Login Test met 'test' / 'test123'");
        System.out.println("---------------------------------");
        boolean loginSuccess = Database.validateLogin("test", "test123");
        System.out.println();
        
        // Test 4: Probeer een nieuwe gebruiker aan te maken
        System.out.println("TEST 4: Nieuwe Gebruiker Aanmaken");
        System.out.println("---------------------------------");
        String testUsername = "testuser_" + System.currentTimeMillis();
        boolean registerSuccess = Database.registerUser(testUsername, "password123");
        System.out.println();
        
        if (registerSuccess) {
            // Test 5: Login met nieuwe gebruiker
            System.out.println("TEST 5: Login met Nieuwe Gebruiker");
            System.out.println("---------------------------------");
            boolean newUserLogin = Database.validateLogin(testUsername, "password123");
            System.out.println();
        }
        
        // Samenvatting
        System.out.println("=================================");
        System.out.println("SAMENVATTING");
        System.out.println("=================================");
        System.out.println("Database connectie:     " + (connected ? "✓ OK" : "✗ FOUT"));
        System.out.println("Test user bestaat:      " + (testUserExists ? "✓ JA" : "✗ NEE"));
        System.out.println("Test login werkt:       " + (loginSuccess ? "✓ OK" : "✗ FOUT"));
        System.out.println("Registratie werkt:      " + (registerSuccess ? "✓ OK" : "✗ FOUT"));
        System.out.println("=================================\n");
        
        if (!testUserExists) {
            System.out.println("⚠️  ACTIE VEREIST:");
            System.out.println("   De test gebruiker bestaat niet in de database.");
            System.out.println("   Voer dit uit in MySQL:");
            System.out.println("   INSERT INTO klimaat_thuis.users (username, password) VALUES ('test', 'test123');");
        }
        
        if (!loginSuccess && testUserExists) {
            System.out.println("⚠️  WAARSCHUWING:");
            System.out.println("   Test gebruiker bestaat, maar login werkt niet.");
            System.out.println("   Mogelijk is het wachtwoord anders.");
            System.out.println("   Check met: SELECT * FROM klimaat_thuis.users WHERE username='test';");
        }
    }
}
