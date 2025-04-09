package profile;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import profile.ProfileSettings;
import networking.ProfileDatabaseManager;
import networking.AbstractDatabaseManager;

public class ProfileSettingsTest {
/*
    private final int testPlayerId = 1001;
    private ProfileSettings profileSettings;
    private ProfileDatabaseManager dbManager;

    @BeforeEach
    public void setUp() {

        AbstractDatabaseManager.clearDatabase();

        int createResult = AbstractDatabaseManager.createNewProfile(testPlayerId);
        assertEquals(1, createResult, "Profile should be created successfully for testing.");

        profileSettings = new ProfileSettings();

        dbManager = new ProfileDatabaseManager();
    }

    @AfterEach
    public void tearDown() {

        AbstractDatabaseManager.clearDatabase();
    }

    @Test
    public void testEditBioValid() {
//        String userId = String.valueOf(testPlayerId);
        String validBio = "This is a valid bio with enough length.";

        boolean result = profileSettings.editBio(testPlayerId, validBio);
        assertTrue(result, "editBio should return true for a valid bio update");

        String updatedBio = dbManager.getBio(testPlayerId);
        assertEquals(validBio, updatedBio, "The bio should be updated in the database");
    }

    @Test
    public void testEditBioInvalidLength() {
//        String userId = String.valueOf(testPlayerId);
        String shortBio = "Too short";

        boolean result = profileSettings.editBio(testPlayerId, shortBio);
        assertFalse(result, "editBio should return false when the bio is too short");
    }

    @Test
    public void testEditUsernameValid() {
//        String userId = String.valueOf(testPlayerId);
        String validUsername = "UserTest123";

        boolean result = profileSettings.editUsername(testPlayerId, validUsername);
        assertTrue(result, "editUsername should return true for a valid username update");

        String updatedUsername = dbManager.getPlayerUsername(testPlayerId);
        assertEquals(validUsername, updatedUsername, "The username should be updated in the database");
    }

    @Test
    public void testEditUsernameInvalidFormat() {
//        String userId = String.valueOf(testPlayerId);
        String invalidUsername = "User-Name";

        boolean result = profileSettings.editUsername(testPlayerId, invalidUsername);
        assertFalse(result, "editUsername should return false when the username contains disallowed characters");
    }

    @Test
    public void testEditAvatarValid() {
//        String userId = String.valueOf(testPlayerId);
        String validAvatar = "3";

        boolean result = profileSettings.editAvatar(testPlayerId, validAvatar);
        assertTrue(result, "editAvatar should return true for a valid avatar update");

        int updatedAvatar = dbManager.getAvatar(testPlayerId);
        assertEquals(3, updatedAvatar, "The avatar should be updated to 3");
    }

    @Test
    public void testEditAvatarInvalid() {
//        String userId = String.valueOf(testPlayerId);
        String invalidAvatar = "10";

        boolean result = profileSettings.editAvatar(testPlayerId, invalidAvatar);
        assertFalse(result, "editAvatar should return false when the avatar number is invalid");
    }
*/
}
