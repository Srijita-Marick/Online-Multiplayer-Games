package profile;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserAuthenticationTest {
    String email, user, password, confirmPass;

    @BeforeEach
    void setUp() {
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
    void login() {
        
    }

    @Test
    void verify2FASuccessTest() {
        String code = "123456";
    }

    @Test
    void verify2FAFailTest() {
        String code = "123456";
        assertFalse(UserAuthentication.verify2FA(user, code), "2FA fails as user does not have a code");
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
        Exception thrown = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(invalidEmail, password, user, confirmPass)
        );
        assertTrue(thrown.getMessage().contains("Invalid email address"), "Invalid email entered");
    }

    @Test
    void signupWeakPasswordTest() {
        String weakPass = "pa2s";
        Exception thrown = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(email, weakPass, user, confirmPass)
        );
        assertTrue(thrown.getMessage().contains("Password strength weak"), "Password does not meet security requirements");
    }

    @Test
    void signupDifferentPasswordsTest() {
        Exception thrown = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(email, password, user, "differentPass1.")
        );
        assertTrue(thrown.getMessage().contains("Passwords do not match!"), "Passwords entered are different");
    }

    /*
    @Test
    void signupUserExistsTest() throws Exception {
        UserAuthentication.signup(email, password, user, confirmPass);

        String takenUser = "user23";
        Exception thrown = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup("email@email.com", password, takenUser, confirmPass)
        );
        assertTrue(thrown.getMessage().contains("Username or email already exists!"), "Username is taken");
    }


    @Test
    void signupEmailExistsTest() throws Exception {
        UserAuthentication.signup(email, password, user, confirmPass);

        String takenEmail = "user23@email.com";
        Exception thrown = assertThrows(
                Exception.class,
                () -> UserAuthentication.signup(takenEmail, password, "different_user", confirmPass)
        );
        assertTrue(thrown.getMessage().contains("Username or email already exists!"), "Email is taken");
    }
    */

    @Test
    void signupSuccessTest() throws Exception {
        assertTrue(UserAuthentication.signup(email, password, user, confirmPass), "Signup is successful");
    }

    @Test
    void contains() {
        String[] list = new String[]{"in", "over", "under"};
        String in = "in";
        String out = "out";

        assertTrue(UserAuthentication.contains(list, in), "List contains String argument");
        assertFalse(UserAuthentication.contains(list, out), "List does not contain String argument");
    }

    @Test
    void forgotPassword() {
    }

    @Test
    void resetPassword() {
    }
}