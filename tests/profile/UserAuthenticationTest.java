package profile;

import networking.ProfileDatabaseManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserAuthenticationTest {

    @Mock
    private ProfileDatabaseManager profileDatabaseManager;

    @Mock
    private PasswordManager passwordManager;

    @Mock
    private EmailManager emailManager;

    String email, user, password, confirmPass;

    @BeforeEach
    void setUp() throws NoSuchFieldException, IllegalAccessException {
        MockitoAnnotations.openMocks(this);
        // Reset fields using reflection
        resetField("loginAttempts", new HashMap<String, Integer>());
        resetField("timeoutTracker", new HashMap<String, LocalDateTime>());
        resetField("verificationCodes", new HashMap<String, String>());
        setField("profileDatabaseManager", profileDatabaseManager); // Inject mock
        email = "user23@email.com";
        user = "user23";
        password = "GoodP4ssword!";
        confirmPass = "GoodP4ssword!";
    }

    @AfterEach
    void tearDown() {
        email = null;
        user = null;
        password = null;
        confirmPass = null;
    }

    @Test
    void loginSuccessTest() throws Exception {
        int userId = 1;
        when(profileDatabaseManager.getPlayerIDFromUsername(user)).thenReturn(userId);
        when(profileDatabaseManager.playerExists(userId)).thenReturn(true);
        when(profileDatabaseManager.getPlayerPass(userId)).thenReturn("hashedPass");
        when(profileDatabaseManager.getPlayerSalt(userId)).thenReturn("salt");
        when(PasswordManager.verifyPassword("hashedPass", password, "salt")).thenReturn(true);

        assertTrue(UserAuthentication.login(user, password), "Login succeeds with valid credentials");
    }

    @Test
    void loginUserNotExistsTest() {
        int userId = -1;
        when(profileDatabaseManager.getPlayerIDFromUsername(user)).thenReturn(userId);
        when(profileDatabaseManager.playerExists(userId)).thenReturn(false);

        assertFalse(UserAuthentication.login(user, password), "Login fails when user does not exist");
    }

    @Test
    void loginMaxAttemptsTest() throws Exception {
        int userId = 1;
        when(profileDatabaseManager.getPlayerIDFromUsername(user)).thenReturn(userId);
        when(profileDatabaseManager.playerExists(userId)).thenReturn(true);
        when(profileDatabaseManager.getPlayerPass(userId)).thenReturn("hashedPass");
        when(profileDatabaseManager.getPlayerSalt(userId)).thenReturn("salt");
        when(PasswordManager.verifyPassword(anyString(), anyString(), anyString())).thenReturn(false);

        for (int i = 0; i < 5; i++) {
            assertFalse(UserAuthentication.login(user, "wrongPass"), "Login fails with wrong password");
        }
        assertFalse(UserAuthentication.login(user, password), "Login fails after max attempts due to timeout");
    }

    @Test
    void loginTimeoutActiveTest() throws NoSuchFieldException, IllegalAccessException {
        HashMap<String, LocalDateTime> timeoutTracker = getFieldValue("timeoutTracker");
        timeoutTracker.put(user, LocalDateTime.now().plusMinutes(10));
        assertFalse(UserAuthentication.login(user, password), "Login fails when account is timed out");
    }

    @Test
    void loginTimeoutExpiredTest() throws Exception {
        HashMap<String, LocalDateTime> timeoutTracker = getFieldValue("timeoutTracker");
        timeoutTracker.put(user, LocalDateTime.now().minusMinutes(20));
        int userId = 1;
        when(profileDatabaseManager.getPlayerIDFromUsername(user)).thenReturn(userId);
        when(profileDatabaseManager.playerExists(userId)).thenReturn(true);
        when(profileDatabaseManager.getPlayerPass(userId)).thenReturn("hashedPass");
        when(profileDatabaseManager.getPlayerSalt(userId)).thenReturn("salt");
        when(PasswordManager.verifyPassword(anyString(), anyString(), anyString())).thenReturn(true);

        assertTrue(UserAuthentication.login(user, password), "Login succeeds after timeout expires");
    }

    @Test
    void loginNullInputsTest() {
        assertFalse(UserAuthentication.login(null, password), "Login fails with null username");
        assertFalse(UserAuthentication.login(user, null), "Login fails with null password");
    }

    @Test
    void loginExceptionThrownTest() {
        int userId = 1;
        when(profileDatabaseManager.getPlayerIDFromUsername(user)).thenReturn(userId);
        when(profileDatabaseManager.playerExists(userId)).thenReturn(true);
        when(profileDatabaseManager.getPlayerPass(userId)).thenThrow(new RuntimeException("DB error"));

        assertFalse(UserAuthentication.login(user, password), "Login fails when exception is thrown");
    }

    @Test
    void verify2FASuccessTest() throws NoSuchFieldException, IllegalAccessException {
        String code = "123456";
        HashMap<String, String> verificationCodes = getFieldValue("verificationCodes");
        verificationCodes.put(user, code);
        assertTrue(UserAuthentication.verify2FA(user, code), "2FA succeeds with correct code");
    }

    @Test
    void verify2FAFailTest() throws NoSuchFieldException, IllegalAccessException {
        String code = "123456";
        HashMap<String, String> verificationCodes = getFieldValue("verificationCodes");
        verificationCodes.put(user, "654321");
        assertFalse(UserAuthentication.verify2FA(user, code), "2FA fails with incorrect code");
    }

    @Test
    void verify2FANoCodeTest() {
        assertFalse(UserAuthentication.verify2FA(user, "123456"), "2FA fails when no code exists");
    }

    @Test
    void verify2FANullInputsTest() {
        assertFalse(UserAuthentication.verify2FA(null, "123456"), "2FA fails with null username");
        assertFalse(UserAuthentication.verify2FA(user, null), "2FA fails with null code");
    }

    @Test
    void signupInvalidCharacterUserTest() {
        String badUser = "user~";
        Exception thrown = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(email, password, badUser, confirmPass)
        );
        assertTrue(thrown.getMessage().contains("Invalid character in use: '~'"), "Database cannot store '~'");
    }

    @Test
    void signupInvalidCharacterPassTest() {
        String badPass = "Pa4ssword!~";
        Exception thrown = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(email, badPass, user, badPass)
        );
        assertTrue(thrown.getMessage().contains("Invalid character in use: '~'"), "Database cannot store '~'");
    }

    @Test
    void signupInvalidCharacterEmailTest() {
        String badEmail = "email~bad@outlook.ca";
        Exception thrown = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(badEmail, password, user, confirmPass)
        );
        assertTrue(thrown.getMessage().contains("Invalid character in use: '~'"), "Database cannot store '~'");
    }

    @Test
    void signupInvalidEmailTest() {
        String invalidEmail = "@gmail.com";
        when(EmailManager.validateEmail(invalidEmail)).thenReturn(false);
        Exception thrown = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(invalidEmail, password, user, confirmPass)
        );
        assertTrue(thrown.getMessage().contains("Invalid email address"), "Invalid email entered");
    }

    @Test
    void signupWeakPasswordTest() {
        String weakPass = "pa2s";
        when(EmailManager.validateEmail(email)).thenReturn(true);
        when(PasswordManager.checkPasswordStrength(weakPass)).thenReturn(false);
        Exception thrown = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(email, weakPass, user, weakPass)
        );
        assertTrue(thrown.getMessage().contains("Password strength weak"), "Password does not meet security requirements");
    }

    @Test
    void signupDifferentPasswordsTest() {
        when(EmailManager.validateEmail(email)).thenReturn(true);
        when(PasswordManager.checkPasswordStrength(password)).thenReturn(true);
        Exception thrown = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(email, password, user, "differentPass1.")
        );
        assertTrue(thrown.getMessage().contains("Passwords do not match!"), "Passwords entered are different");
    }

    @Test
    void signupUserExistsTest() throws Exception {
        when(EmailManager.validateEmail(email)).thenReturn(true);
        when(PasswordManager.checkPasswordStrength(password)).thenReturn(true);
        when(profileDatabaseManager.getAllUsernames()).thenReturn(new String[]{user});
        when(profileDatabaseManager.getAllEmails()).thenReturn(new String[]{});

        Exception thrown = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(email, password, user, confirmPass)
        );
        assertTrue(thrown.getMessage().contains("Username or email already exists!"), "Username is taken");
    }

    @Test
    void signupEmailExistsTest() throws Exception {
        when(EmailManager.validateEmail(email)).thenReturn(true);
        when(PasswordManager.checkPasswordStrength(password)).thenReturn(true);
        when(profileDatabaseManager.getAllUsernames()).thenReturn(new String[]{});
        when(profileDatabaseManager.getAllEmails()).thenReturn(new String[]{email});

        Exception thrown = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(email, password, user, confirmPass)
        );
        assertTrue(thrown.getMessage().contains("Username or email already exists!"), "Email is taken");
    }

    @Test
    void signupNullInputsTest() {
        Exception thrown1 = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(null, password, user, confirmPass)
        );
        assertTrue(thrown1.getMessage().contains("Invalid"), "Null email fails");

        Exception thrown2 = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(email, null, user, confirmPass)
        );
        assertTrue(thrown2.getMessage().contains("Invalid"), "Null password fails");

        Exception thrown3 = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(email, password, null, confirmPass)
        );
        assertTrue(thrown3.getMessage().contains("Invalid"), "Null username fails");
    }

    @Test
    void signupSuccessTest() throws Exception {
        when(EmailManager.validateEmail(email)).thenReturn(true);
        when(PasswordManager.checkPasswordStrength(password)).thenReturn(true);
        when(profileDatabaseManager.getAllUsernames()).thenReturn(new String[]{});
        when(profileDatabaseManager.getAllEmails()).thenReturn(new String[]{});

        assertTrue(UserAuthentication.signup(email, password, user, confirmPass), "Signup is successful");
    }

    @Test
    void verifySignupSuccessTest() throws NoSuchFieldException, IllegalAccessException {
        String code = "123456";
        HashMap<String, String> verificationCodes = getFieldValue("verificationCodes");
        verificationCodes.put(user, code);
        when(PasswordManager.createSalt()).thenReturn("salt");
        when(PasswordManager.hashPassword(password, "salt")).thenReturn("hashedPass");

        assertTrue(UserAuthentication.verifySignup(code, user, password, email), "Signup verification succeeds with correct code");
    }

    @Test
    void verifySignupFailTest() throws NoSuchFieldException, IllegalAccessException {
        HashMap<String, String> verificationCodes = getFieldValue("verificationCodes");
        verificationCodes.put(user, "123456");
        assertFalse(UserAuthentication.verifySignup("wrongCode", user, password, email), "Signup verification fails with wrong code");
    }

    @Test
    void containsTest() {
        String[] list = new String[]{"in", "over", "under"};
        String in = "in";
        String out = "out";

        assertTrue(UserAuthentication.contains(list, in), "List contains String argument");
        assertFalse(UserAuthentication.contains(list, out), "List does not contain String argument");
    }

    @Test
    void forgotPasswordSuccessTest() {
        int userId = 1;
        when(profileDatabaseManager.playerExists(userId)).thenReturn(true);
        when(profileDatabaseManager.getPlayerUsername(userId)).thenReturn(user);
        when(profileDatabaseManager.getEmail(userId)).thenReturn(email);

        assertTrue(UserAuthentication.forgotPassword(userId), "Forgot password succeeds for existing user");
    }

    @Test
    void forgotPasswordUserNotExistsTest() {
        int invalidUserId = -1;
        when(profileDatabaseManager.playerExists(invalidUserId)).thenReturn(false);

        assertFalse(UserAuthentication.forgotPassword(invalidUserId), "Forgot password fails for non-existent user");
    }

    @Test
    void resetPasswordSuccessTest() throws NoSuchFieldException, IllegalAccessException {
        String code = "123456";
        int userId = 1;
        when(profileDatabaseManager.getPlayerIDFromUsername(user)).thenReturn(userId);
        when(profileDatabaseManager.playerExists(userId)).thenReturn(true);
        when(profileDatabaseManager.getPlayerUsername(userId)).thenReturn(user);
        HashMap<String, String> verificationCodes = getFieldValue("verificationCodes");
        verificationCodes.put(user, code);
        when(PasswordManager.checkPasswordStrength("NewP4ssword!")).thenReturn(true);
        when(PasswordManager.createSalt()).thenReturn("newSalt");
        when(PasswordManager.hashPassword("NewP4ssword!", "newSalt")).thenReturn("newHashedPass");

        assertTrue(UserAuthentication.resetPassword(user, code, "NewP4ssword!"), "Password reset succeeds with valid code");
    }

    @Test
    void resetPasswordInvalidCodeTest() throws NoSuchFieldException, IllegalAccessException {
        int userId = 1;
        when(profileDatabaseManager.getPlayerIDFromUsername(user)).thenReturn(userId);
        when(profileDatabaseManager.playerExists(userId)).thenReturn(true);
        when(profileDatabaseManager.getPlayerUsername(userId)).thenReturn(user);
        HashMap<String, String> verificationCodes = getFieldValue("verificationCodes");
        verificationCodes.put(user, "123456");

        assertFalse(UserAuthentication.resetPassword(user, "wrongCode", "NewP4ssword!"), "Password reset fails with invalid code");
    }

    @Test
    void resetPasswordUserNotExistsTest() {
        int userId = -1;
        when(profileDatabaseManager.getPlayerIDFromUsername(user)).thenReturn(userId);
        when(profileDatabaseManager.playerExists(userId)).thenReturn(false);

        assertFalse(UserAuthentication.resetPassword(user, "123456", "NewP4ssword!"), "Password reset fails when user does not exist");
    }

    @Test
    void resetPasswordWeakPasswordTest() throws NoSuchFieldException, IllegalAccessException {
        String code = "123456";
        int userId = 1;
        when(profileDatabaseManager.getPlayerIDFromUsername(user)).thenReturn(userId);
        when(profileDatabaseManager.playerExists(userId)).thenReturn(true);
        when(profileDatabaseManager.getPlayerUsername(userId)).thenReturn(user);
        HashMap<String, String> verificationCodes = getFieldValue("verificationCodes");
        verificationCodes.put(user, code);
        when(PasswordManager.checkPasswordStrength("weak")).thenReturn(false);

        assertFalse(UserAuthentication.resetPassword(user, code, "weak"), "Password reset fails with weak password");
    }

    @Test
    void resetPasswordNullInputsTest() throws NoSuchFieldException, IllegalAccessException {
        String code = "123456";
        HashMap<String, String> verificationCodes = getFieldValue("verificationCodes");
        verificationCodes.put(user, code);

        assertFalse(UserAuthentication.resetPassword(null, code, "NewP4ssword!"), "Password reset fails with null username");
        assertFalse(UserAuthentication.resetPassword(user, null, "NewP4ssword!"), "Password reset fails with null code");
        assertFalse(UserAuthentication.resetPassword(user, code, null), "Password reset fails with null password");
    }

    // Reflection helper methods
    private void resetField(String fieldName, Object value) throws NoSuchFieldException, IllegalAccessException {
        Field field = UserAuthentication.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        Field modifiersField = Field.class.getDeclaredField("modifiers");
        modifiersField.setAccessible(true);
        modifiersField.setInt(field, field.getModifiers() & ~java.lang.reflect.Modifier.FINAL);
        field.set(null, value);
    }

    private void setField(String fieldName, Object value) throws NoSuchFieldException, IllegalAccessException {
        Field field = UserAuthentication.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        Field modifiersField = Field.class.getDeclaredField("modifiers");
        modifiersField.setAccessible(true);
        modifiersField.setInt(field, field.getModifiers() & ~java.lang.reflect.Modifier.FINAL);
        field.set(null, value);
    }

    private <T> T getFieldValue(String fieldName) throws NoSuchFieldException, IllegalAccessException {
        Field field = UserAuthentication.class.getDeclaredField(fieldName);
        field.setAccessible(true);
        return (T) field.get(null);
    }
}