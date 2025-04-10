package profile;

import networking.ProfileDatabaseManager;
import networking.AbstractDatabaseManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import org.junit.jupiter.api.extension.*;

class ProfileSettingsTest {

    private ProfileDatabaseManager db;
    private ProfileSettings ps;

    Profile CoralReef1;
    Profile OceanWhisper2;
    Profile TideSurfer3;

    @BeforeEach
    void setUp() throws Exception {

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
                    default -> "UnkownBio";
                };
            }

            @Override
            public String getPlayerPass(int playerID) {
                return switch (playerID){
                    case 1 -> "passwordCoral";
                    case 2 -> "passwordOceanWhisper";
                    case 3 -> "passwordTideSurfer";
                    default -> "UnkownPassword";
                };
            }

            @Override
            public String getPlayerSalt(int playerID) {
                return switch (playerID){
                    case 1 -> "saltCoral";
                    case 2 -> "saltOceanWhisper";
                    case 3 -> "saltTideSurfer";
                    default -> "UnkownSalt";
                    };
            }

            @Override
            public String getEmail(int playerID) {
                return switch (playerID){
                    case 1 -> "emailCoral@gmail.com";
                    case 2 -> "emailOceanWhisper@gmail.com";
                    case 3 -> "emailTideSurfer@gmail.com";
                    default -> "UnkownEmail@gmail.com";
                };
            }

            @Override
            public int getAvatar(int playerID) {
                return switch (playerID) {
                    case 1 -> 1;
                    case 2 -> 2;
                    case 3 -> 3;
                    default -> 0;
                };
            }
        };

        ProfileSettings ps = new ProfileSettings();
//        CoralReef1 = new Profile()
    }

    @AfterEach
    void tearDown() throws Exception {
    public void tearDown() {

        AbstractDatabaseManager.clearDatabase();
    }

    @Test
    public void testEditBioValid() {
        String validBio = "This is a valid bio with enough length.";

        boolean result = profileSettings.editBio(testPlayerId, validBio);
        assertTrue(result, "editBio should return true for a valid bio update");

        String updatedBio = dbManager.getBio(testPlayerId);
        assertEquals(validBio, updatedBio, "The bio should be updated in the database");
    }

    @Test
    public void testEditBioInvalidLength() {
        String shortBio = "Too short";

        boolean result = profileSettings.editBio(testPlayerId, shortBio);
        assertFalse(result, "editBio should return false when the bio is too short");
    }

    @Test
    public void testEditUsernameValid() {
        String validUsername = "UserTest123";

        boolean result = profileSettings.editUsername(testPlayerId, validUsername);
        assertTrue(result, "editUsername should return true for a valid username update");

        String updatedUsername = dbManager.getPlayerUsername(testPlayerId);
        assertEquals(validUsername, updatedUsername, "The username should be updated in the database");
    }

    @Test
    public void testEditUsernameInvalidFormat() {
        String invalidUsername = "User-Name";

        boolean result = profileSettings.editUsername(testPlayerId, invalidUsername);
        assertFalse(result, "editUsername should return false when the username contains disallowed characters");
    }

    @Test
    public void testEditAvatarValid() {
        int validAvatar = 3;

        boolean result = profileSettings.editAvatar(testPlayerId, validAvatar);
        assertTrue(result, "editAvatar should return true for a valid avatar update");

        int updatedAvatar = dbManager.getAvatar(testPlayerId);
        assertEquals(3, updatedAvatar, "The avatar should be updated to 3");
    }

    @Test
    public void testEditAvatarInvalid() {
        int invalidAvatar = 10;

        boolean result = profileSettings.editAvatar(testPlayerId, invalidAvatar);
        assertFalse(result, "editAvatar should return false when the avatar number is invalid");
    }

}