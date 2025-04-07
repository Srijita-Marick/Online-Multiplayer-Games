package profile;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordManagerTest {

    @BeforeEach
    void setUp() {
        password = "Password1.";
        salt = PasswordManager.createSalt();
        hashedPassword = PasswordManager.hashPassword(password, salt);
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void hashPasswordTest() {
    }

    @Test
    void createSaltTest() {
        assertNotNull(PasswordManager.createSalt(), "Valid non-null salt should be created");
        assertEquals(32, salt.length(), "Salt should have fixed length of 32 bytes")
    }
    @Test
    void verifyPasswordSuccessTest() {
        assertTrue(PasswordManager.verifyPassword(hashedPassword, password, salt), "Returns true as passwords match");
    }
    @Test
    void verifyPasswordFailTest() {
        assertFalse(PasswordManager.verifyPassword(hashedPassword, "Diff3rentPass!", salt), "Returns false as passwords are different");
    }

    @Test
    void checkPasswordStrengthSuccessTest() {
        assertTrue(PasswordManager.checkPasswordStrength("PasswordIsG00d!"), "Password fulfills all requirements");
    }

    @Test
    void checkPasswordStrengthFailTest() {
        assertFalse(PasswordManagerTest.checkPasswordStrength("passwordisb4d!"), "Password does not contain an uppercase letter");
        assertFalse(PasswordManagerTest.checkPasswordStrength("PASSISB4D!"), "Password does not contain a lowercase letter");
        assertFalse(PasswordManagerTest.checkPasswordStrength("PasswordisBad!"), "Password does not contain a number (0-9)");
        assertFalse(PasswordManagerTest.checkPasswordStrength("passworDIsb4d"), "Password does not contain a special character");
        assertFalse(PasswordManagerTest.checkPasswordStrength("p4Ss1"), "Password is too short (need minimum of 8 characters)");
        assertFalse(PasswordManagerTest.checkPasswordStrength("123456789P123456789p123456789!123"), "Password is too long (exceeds 32 characters)");
    }
}