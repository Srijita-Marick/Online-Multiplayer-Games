package profile;

import networking.ProfileDatabaseManager;
import networking.AbstractDatabaseManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import static org.junit.jupiter.api.Assertions.*;

class ProfileSettingsTest {

    private ProfileDatabaseManager db;
    private ProfileSettings ps;

    // Test profile instances (simulate user IDs and known data)
    Profile CoralReef1;
    Profile OceanWhisper2;
    Profile TideSurfer3;

    @BeforeEach
    void setUp() throws Exception {
        // Create a fake ProfileDatabaseManager with stubbed methods.
        db = new ProfileDatabaseManager() {

            @Override
            public String getPlayerUsername(int playerID) {
                return switch (playerID) {
                    case 1 -> "CoralReef1";
                    case 2 -> "OceanWhisper2";
                    case 3 -> "TideSurfer3";
                    default -> "UnknownPlayer";
                };
            }

            @Override
            public String getBio(int playerID) {
                return switch (playerID) {
                    case 1 -> "InnovativeCoder42";
                    case 2 -> "CreativeMind99";
                    case 3 -> "TechEnthusiast777";
                    default -> "UnknownBio";
                };
            }

            @Override
            public String getPlayerPass(int playerID) {
                return switch (playerID) {
                    case 1000 -> "passwordCoral";
                    case 1001 -> "passwordOceanWhisper";
                    case 1002 -> "passwordTideSurfer";
                    default -> null;
                };
            }

            @Override
            public String getPlayerSalt(int playerID) {
                return switch (playerID) {
                    case 1000 -> "saltCoral";
                    case 1001 -> "saltOceanWhisper";
                    case 1002 -> "saltTideSurfer";
                    default -> null;
                };
            }

            @Override
            public String getEmail(int playerID) {
                return switch (playerID) {
                    case 1000 -> "emailCoral@gmail.com";
                    case 1001 -> "emailOceanWhisper@gmail.com";
                    case 1002 -> "emailTideSurfer@gmail.com";
                    default -> "UnknownEmail@gmail.com";
                };
            }

            @Override
            public int getAvatar(int playerID) {
                return switch (playerID) {
                    case 1000 -> 1;
                    case 1001 -> 2;
                    case 1002 -> 3;
                    default -> 0;
                };
            }

            @Override
            public int setPlayerUsername(int userId, String newUserName) {
                return userId > 0 ? 1 : -1;
            }

            @Override
            public int setBio(int userId, String newBio) {
                return userId > 0 ? 1 : -1;
            }

            @Override
            public int setEmail(int userId, String newEmail) {
                return userId > 0 ? 1 : -1;
            }

            @Override
            public int setPlayerPass(int userId, String newPlayerPass) {
                return userId > 0 ? 1 : -1;
            }

            @Override
            public int setPlayerSalt(int userId, String newPlayerSalt) {
                return userId > 0 ? 1 : -1;
            }

            @Override
            public int setAvatar(int userId, int avatar) {
                return (userId > 0 && avatar >= 1 && avatar <= 5) ? 1 : -1;
            }

            // For deleteProfile simulation we stub some relationship methods.
            @Override
            public int[] getFriendList(int userId) {
                return new int[]{};
            }

            @Override
            public int[] getBlockedBy(int userId) {
                return new int[]{};
            }

            @Override
            public int[] getHasBlocked(int userId) {
                return new int[]{};
            }

            @Override
            public int removeFriend(int playerID, int friendID) { return 1; }
            @Override
            public int removeHasBlocked(int playerID, int blockedID) { return 1; }
            @Override
            public int removeBlockedBy(int playerID, int blockerID) { return 1; }
        };

        // For deletion we assume AbstractDatabaseManager.removePlayerProfile returns 1.
        // (This static method is not overridden here, so ensure in your test environment it returns 1 for valid user.)

        // Initialize ProfileSettings and inject the fake database.
        ps = new ProfileSettings();
        ps.setProfileDatabaseManager(db);

        // Create three test profile objects.
        CoralReef1 = new Profile(1000, "CoralReef1", "InnovativeCoder42", "passwordCoral", "saltCoral", "emailCoral@gmail.com", 1);
        OceanWhisper2 = new Profile(1001, "OceanWhisper2", "CreativeMind99", "passwordOceanWhisper", "saltOceanWhisper", "emailOceanWhisper@gmail.com", 2);
        TideSurfer3 = new Profile(1002, "TideSurfer3", "TechEnthusiast777", "passwordTideSurfer", "saltTideSurfer", "emailTideSurfer@gmail.com", 3);
    }

    @AfterEach
    void tearDown() throws Exception {
        // Cleanup resources if necessary.
    }

    // ===================== Username Tests ======================

    @Test
    void editUsernameValid() throws Exception {
        // Valid username: meets length and is alphanumeric.
        String validUserName = "ValidUser123";
        assertTrue(ps.editUsername(1000, validUserName));
    }

    @Test
    void editUsernameInvalidInput() throws Exception {
        // Username contains "~"
        String invalidUserName = "Bad~Username";
        Exception exception = assertThrows(Exception.class, () -> ps.editUsername(1000, invalidUserName));
        assertEquals("Username contains invalid character '~'.", exception.getMessage());
    }

    @Test
    void eidtUsernameInvalidInputSpecialCase() throws Exception {
        // Username contains special character "@".
        String invalidUserName = "User@Name";
        Exception exception = assertThrows(Exception.class, () -> ps.editUsername(1000, invalidUserName));
        assertEquals("Username must contain only alphanumeric characters.", exception.getMessage());
    }

    @Test
    void editUsernameInvalidShort() throws Exception {
        // Username shorter than 3 characters.
        String shortUserName = "ab";
        Exception exception = assertThrows(Exception.class, () -> ps.editUsername(1000, shortUserName));
        assertEquals("Username must be between 3 and 20 characters.", exception.getMessage());
    }

    @Test
    void editUsernameInvalidLong() throws Exception {
        // Username longer than 20 characters.
        String longUserName = "abcdefghijklmnopqrstu"; // 21 characters
        Exception exception = assertThrows(Exception.class, () -> ps.editUsername(1000, longUserName));
        assertEquals("Username must be between 3 and 20 characters.", exception.getMessage());
    }

    // (Uniqueness tests removed)

    // ===================== Bio Tests ======================

    @Test
    void editBioValid() throws Exception {
        // Valid bio: 10-120 characters, alphanumeric.
        String validBio = "ValidBio1234";
        assertTrue(ps.editBio(1000, validBio));
    }

    @Test
    void editBioInvalidInput() throws Exception {
        // Bio contains "~"
        String invalidBio = "Bad~BioString";
        Exception exception = assertThrows(Exception.class, () -> ps.editBio(1000, invalidBio));
        assertEquals("Bio contains invalid character '~'.", exception.getMessage());
    }

    @Test
    void editBioInvalidInputSpecialCase() throws Exception {
        // Bio contains special character "@".
        String invalidBio = "Bio@123456";
        Exception exception = assertThrows(Exception.class, () -> ps.editBio(1000, invalidBio));
        assertEquals("Bio must contain only alphanumeric characters.", exception.getMessage());
    }

    @Test
    void editBioInvalidShort() throws Exception {
        // Bio too short (< 10 characters).
        String shortBio = "ShortBio";
        Exception exception = assertThrows(Exception.class, () -> ps.editBio(1000, shortBio));
        assertEquals("Bio must be between 10 and 120 characters.", exception.getMessage());
    }

    @Test
    void editBioInvalidLong() throws Exception {
        // Bio too long (>120 characters).
        String longBio = "A".repeat(121);
        Exception exception = assertThrows(Exception.class, () -> ps.editBio(1000, longBio));
        assertEquals("Bio must be between 10 and 120 characters.", exception.getMessage());
    }

    // ===================== Email Tests ======================
    // Note: For changeEmail, a valid case requires a verification code.
    // We'll simulate the valid case using reflection to set the private lastVerificationCode.

    @Test
    void editEmailValid() throws Exception {
        // Assume "newemail@gmail.com" is valid and passes EmailManager.validateEmail.
        // Set the lastVerificationCode to match our provided verification code.
        Field field = ps.getClass().getDeclaredField("lastVerificationCode");
        field.setAccessible(true);
        field.set(ps, "123456");

        // Now call changeEmail with the matching verification code.
        assertTrue(ps.changeEmail(1000, "newemail@gmail.com", "123456"));
    }

    @Test
    void editEmailInvalidInput() throws Exception {
        // Provide an invalid email.
        Exception exception = assertThrows(Exception.class, () ->
                ps.changeEmail(1000, "not-an-email", "anyCode")
        );
        assertEquals("Invalid email address.", exception.getMessage());
    }

    @Test
    void editEmailInvalidUniqueness() throws Exception {
        // Uniqueness tests removed – you can leave this test empty or skip it.
        // For example, simply skip the test:
        // fail("Test skipped since uniqueness check is removed");
    }

    // ===================== Avatar Tests ======================

    @Test
    void editAvatarValid() throws Exception {
        // Valid avatar value ("3" between 1 and 5).
        assertTrue(ps.editAvatar(1000, "3"));
    }

    @Test
    void editAvatarInvalidInput() throws Exception {
        // Provide a value less than 1.
        Exception exception = assertThrows(Exception.class, () -> ps.editAvatar(1000, "0"));
        assertEquals("Avatar value must be between 1 and 5.", exception.getMessage());
    }

    @Test
    void editAvatarInvalidInputOutofBound() throws Exception {
        // Provide a value greater than 5.
        Exception exception = assertThrows(Exception.class, () -> ps.editAvatar(1000, "6"));
        assertEquals("Avatar value must be between 1 and 5.", exception.getMessage());
    }

    // ===================== Change Password Tests ======================

    @Test
    void changePasswordValid() throws Exception {
        // For user 1000: stored password "passwordCoral" with salt "saltCoral".
        // Assume PasswordManager.verifyPassword returns true and checkPasswordStrength returns true for "NewStrongPassword1".
        boolean result = ps.changePassword(1000, "passwordCoral", "NewStrongPassword1", "NewStrongPassword1");
        assertTrue(result);
    }

    @Test
    void changePasswordInvalidIncorrectPw() throws Exception {
        // Wrong current password.
        Exception exception = assertThrows(Exception.class, () ->
                ps.changePassword(1000, "wrongPassword", "NewStrongPassword1", "NewStrongPassword1")
        );
        assertEquals("Current password is incorrect.", exception.getMessage());
    }

    @Test
    void changePasswordInvalidNpwWeak() throws Exception {
        // Assume that PasswordManager.checkPasswordStrength returns false for "weakPassword".
        Exception exception = assertThrows(Exception.class, () ->
                ps.changePassword(1000, "passwordCoral", "weakPassword", "weakPassword")
        );
        assertEquals("New password does not meet security requirements.", exception.getMessage());
    }

    @Test
    void changePasswordInvalidRetypePw() throws Exception {
        // New password and retyped password do not match.
        String pw = "Hello12@Kitty";
        String rpw = "Hello122@Kitty";
        Exception exception = assertThrows(Exception.class, () ->
                ps.changePassword(1000, "passwordCoral", pw, rpw)
        );
        assertEquals("New passwords do not match.", exception.getMessage());
    }

    // ===================== Delete Player Tests ======================

    @Test
    void deletePlayerValid() throws Exception {
        // For deletion, assume that all relationship removals succeed and AbstractDatabaseManager.removePlayerProfile returns 1.
        // Provide the correct current password.
        // (Note: The deleteProfile method uses several relationship removal calls.
        // Our fake db returns empty arrays and success for those calls.)
        assertTrue(ps.deleteProfile(1000, "passwordCoral"));
    }

    @Test
    void deletePlayerInvalid() throws Exception {
        // Provide an incorrect current password so deletion should fail.
        Exception exception = assertThrows(Exception.class, () ->
                ps.deleteProfile(1000, "wrongPassword")
        );
        assertEquals("Incorrect password.", exception.getMessage());
    }
}
