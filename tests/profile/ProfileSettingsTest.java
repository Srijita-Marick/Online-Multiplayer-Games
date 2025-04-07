import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.Arrays;

import profile.ProfileSettings;
import networking.ProfileDatabaseManager;
import networking.AbstractDatabaseManager;
import profile.EmailManager;
import profile.PasswordManager;

public class ProfileSettingsTest {

    private ProfileSettings profileSettings;
    private ProfileDatabaseManager mockDatabaseManager;
    private MockedStatic<AbstractDatabaseManager> abstractDBMock;
    private MockedStatic<EmailManager> emailManagerMock;
    private MockedStatic<PasswordManager> passwordManagerMock;

    @BeforeEach
    public void setUp() {
        profileSettings = new ProfileSettings();
        // Create a Mockito mock for ProfileDatabaseManager.
        mockDatabaseManager = Mockito.mock(ProfileDatabaseManager.class);

        // Use reflection to inject our mock into the private field.
        try {
            java.lang.reflect.Field field = ProfileSettings.class.getDeclaredField("profileDatabaseManager");
            field.setAccessible(true);
            field.set(profileSettings, mockDatabaseManager);
        } catch (Exception e) {
            fail("Failed to inject mock database manager: " + e.getMessage());
        }

        // Prepare static mocks.
        abstractDBMock = Mockito.mockStatic(AbstractDatabaseManager.class);
        emailManagerMock = Mockito.mockStatic(EmailManager.class);
        passwordManagerMock = Mockito.mockStatic(PasswordManager.class);
    }

    @AfterEach
    public void tearDown() {
        // Close static mocks.
        abstractDBMock.close();
        emailManagerMock.close();
        passwordManagerMock.close();
    }

    @Test
    public void testEditBioValid() {
        String userId = "1";
        String newBio = "This is a valid bio text.";
        // Simulate a successful update by returning a non -1 value.
        Mockito.when(mockDatabaseManager.setBio(1, newBio)).thenReturn(1);

        boolean result = profileSettings.editBio(userId, newBio);
        assertTrue(result, "editBio should return true for a valid bio update");
    }

    @Test
    public void testEditBioInvalidLength() {
        String userId = "1";
        String newBio = "Too short";  // less than 10 characters
        boolean result = profileSettings.editBio(userId, newBio);
        assertFalse(result, "editBio should return false when bio length is invalid");
    }

    @Test
    public void testEditUsernameValid() {
        String userId = "2";
        String newUsername = "User123";
        // Stub the uniqueness check (static method) to return true.
        abstractDBMock.when(() -> AbstractDatabaseManager.isUsernameUnique(2, newUsername))
                .thenReturn(true);
        Mockito.when(mockDatabaseManager.setPlayerUsername(2, newUsername)).thenReturn(1);

        boolean result = profileSettings.editUsername(userId, newUsername);
        assertTrue(result, "editUsername should return true for valid username update");
    }

    @Test
    public void testEditUsernameInvalidCharacters() {
        String userId = "2";
        String newUsername = "User-123"; // contains a dash, which is not allowed
        boolean result = profileSettings.editUsername(userId, newUsername);
        assertFalse(result, "editUsername should return false if username contains disallowed characters");
    }

    @Test
    public void testChangeEmailWithoutVerificationCode() {
        String userId = "3";
        String newEmail = "user@example.com";
        // Stub uniqueness check to return true.
        abstractDBMock.when(() -> AbstractDatabaseManager.isEmailUnique(3, newEmail))
                .thenReturn(true);
        // Call changeEmail with an empty verification code.
        boolean result = profileSettings.changeEmail(userId, newEmail, "");
        assertFalse(result, "changeEmail should return false when verification is pending");
        // Verify that the EmailManager.sendEmail method was called.
        emailManagerMock.verify(() -> EmailManager.sendEmail(
                newEmail, "Email Verification", Mockito.anyString()), Mockito.times(1));
    }

    @Test
    public void testChangeEmailWithCorrectVerificationCode() {
        String userId = "3";
        String newEmail = "user@example.com";
        String verificationCode = "123456";
        // Stub uniqueness check.
        abstractDBMock.when(() -> AbstractDatabaseManager.isEmailUnique(3, newEmail))
                .thenReturn(true);
        // Manually set the lastVerificationCode in profileSettings using reflection.
        try {
            java.lang.reflect.Field field = ProfileSettings.class.getDeclaredField("lastVerificationCode");
            field.setAccessible(true);
            field.set(profileSettings, verificationCode);
        } catch (Exception e) {
            fail("Failed to set verification code: " + e.getMessage());
        }
        // Simulate successful email update.
        Mockito.when(mockDatabaseManager.setEmail(3, newEmail)).thenReturn(1);

        boolean result = profileSettings.changeEmail(userId, newEmail, verificationCode);
        assertTrue(result, "changeEmail should return true when the correct verification code is provided");
    }

    @Test
    public void testChangePasswordSuccessful() throws Exception {
        String userId = "4";
        String currentPassword = "oldPass";
        String newPassword = "NewPass123";
        String retypeNewPassword = "NewPass123";

        String storedHashedPassword = "hashedOld";
        String storedSalt = "saltOld";
        Mockito.when(mockDatabaseManager.getPlayerPass(4)).thenReturn(storedHashedPassword);
        Mockito.when(mockDatabaseManager.getPlayerSalt(4)).thenReturn(storedSalt);

        // Simulate that the current password is correct.
        passwordManagerMock.when(() -> PasswordManager.verifyPassword(storedHashedPassword, currentPassword, storedSalt))
                .thenReturn(true);
        // Simulate that the new password meets strength requirements.
        passwordManagerMock.when(() -> PasswordManager.checkPasswordStrength(newPassword))
                .thenReturn(true);
        // Simulate generating a new salt and hashed password.
        String newSalt = "newSalt";
        String newHashedPassword = "hashedNew";
        passwordManagerMock.when(() -> PasswordManager.createSalt()).thenReturn(newSalt);
        passwordManagerMock.when(() -> PasswordManager.hashPassword(newPassword, newSalt)).thenReturn(newHashedPassword);
        // Simulate successful database updates.
        Mockito.when(mockDatabaseManager.setPlayerPass(4, newHashedPassword)).thenReturn(1);
        Mockito.when(mockDatabaseManager.setPlayerSalt(4, newSalt)).thenReturn(1);

        boolean result = profileSettings.changePassword(userId, currentPassword, newPassword, retypeNewPassword);
        assertTrue(result, "changePassword should succeed with correct credentials and a strong new password");
    }

    @Test
    public void testChangePasswordIncorrectCurrent() throws Exception {
        String userId = "4";
        String currentPassword = "wrongPass";
        String newPassword = "NewPass123";
        String retypeNewPassword = "NewPass123";

        String storedHashedPassword = "hashedOld";
        String storedSalt = "saltOld";
        Mockito.when(mockDatabaseManager.getPlayerPass(4)).thenReturn(storedHashedPassword);
        Mockito.when(mockDatabaseManager.getPlayerSalt(4)).thenReturn(storedSalt);

        // Simulate incorrect current password.
        passwordManagerMock.when(() -> PasswordManager.verifyPassword(storedHashedPassword, currentPassword, storedSalt))
                .thenReturn(false);

        boolean result = profileSettings.changePassword(userId, currentPassword, newPassword, retypeNewPassword);
        assertFalse(result, "changePassword should fail when the current password is incorrect");
    }

    @Test
    public void testDeleteProfileSuccessful() {
        int userId = 5;
        String currentPassword = "correctPass";
        String storedHashedPassword = "hashedCorrect";
        String storedSalt = "saltCorrect";
        Mockito.when(mockDatabaseManager.getPlayerPass(userId)).thenReturn(storedHashedPassword);
        Mockito.when(mockDatabaseManager.getPlayerSalt(userId)).thenReturn(storedSalt);

        // Simulate correct password verification.
        passwordManagerMock.when(() -> PasswordManager.verifyPassword(storedHashedPassword, currentPassword, storedSalt))
                .thenReturn(true);
        // Stub static method to simulate that the player exists.
        abstractDBMock.when(() -> AbstractDatabaseManager.playerExists(userId)).thenReturn(true);
        // Stub friend and blocked lists.
        Mockito.when(mockDatabaseManager.getFriendList(userId)).thenReturn(Arrays.asList(10, 11));
        Mockito.when(mockDatabaseManager.getBlockedBy(userId)).thenReturn(Arrays.asList(20));
        Mockito.when(mockDatabaseManager.getHasBlocked(userId)).thenReturn(Arrays.asList(30));

        boolean result = profileSettings.deleteProfile(userId, currentPassword);
        assertTrue(result, "deleteProfile should succeed when provided the correct password and the profile exists");
    }

    @Test
    public void testEditAvatarValid() {
        String userId = "6";
        String newAvatar = "3";
        Mockito.when(mockDatabaseManager.setAvatar(6, 3)).thenReturn(1);
        boolean result = profileSettings.editAvatar(userId, newAvatar);
        assertTrue(result, "editAvatar should succeed for a valid avatar number");
    }

    @Test
    public void testEditAvatarInvalidNumber() {
        String userId = "6";
        String newAvatar = "10";  // Out of valid range (1-5)
        boolean result = profileSettings.editAvatar(userId, newAvatar);
        assertFalse(result, "editAvatar should fail if the avatar number is out of the valid range");
    }
}
