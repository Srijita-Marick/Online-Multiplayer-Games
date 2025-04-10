package profile;

import networking.AbstractDatabaseManager;
import networking.ProfileDatabaseManager;
import java.util.Random;

/**
 * The ProfileSettings class provides methods to modify a user's profile.
 * Exceptions are thrown when an error occurs rather than just returning false.
 */
public class ProfileSettings {

    private ProfileDatabaseManager profileDatabaseManager;
    private String lastVerificationCode;

    /**
     * Edits the bio of the user.
     *
     * @param userId the user's ID whose bio is to be updated.
     * @param newBio the new bio string.
     * @return True if the bio is updated successfully.
     * @throws Exception if validation fails or the database update fails.
     */
    public boolean editBio(int userId, String newBio) throws Exception {
        // Disallow bio with '~' character.
        if (newBio.contains("~")) {
            throw new Exception("Bio contains invalid character '~'.");
        }
        // Validate bio length.
        if (newBio.length() < 10 || newBio.length() > 120) {
            throw new Exception("Bio must be between 10 and 120 characters.");
        }
        // Validate that the bio contains only alphanumeric characters.
        if (!newBio.matches("^[a-zA-Z0-9]+$")) {
            throw new Exception("Bio must contain only alphanumeric characters.");
        }
        // Update the bio in the database.
        int result = profileDatabaseManager.setBio(userId, newBio);
        if (result == -1) {
            throw new Exception("Database error: unable to update bio.");
        }
        return true;
    }

    /**
     * Edits the username of the user.
     *
     * @param userId the user's ID whose username is to be updated.
     * @param newUserName the new username.
     * @return True if the username was updated successfully.
     * @throws Exception if validation fails, username is not unique, or the update fails.
     */
    public boolean editUsername(int userId, String newUserName) throws Exception {
        // Disallow username with '~' character.
        if (newUserName.contains("~")) {
            throw new Exception("Username contains invalid character '~'.");
        }
        // Validate username length.
        if (newUserName.length() < 3 || newUserName.length() > 20) {
            throw new Exception("Username must be between 3 and 20 characters.");
        }
        // Validate that the username contains only alphanumeric characters.
        if (!newUserName.matches("^[a-zA-Z0-9]+$")) {
            throw new Exception("Username must contain only alphanumeric characters.");
        }
        // Check uniqueness of the username.
        if (!AbstractDatabaseManager.isUsernameUnique(newUserName)) {
            throw new Exception("Username is not unique.");
        }
        // Update the username in the database.
        int result = profileDatabaseManager.setPlayerUsername(userId, newUserName);
        if (result == -1) {
            throw new Exception("Database error: unable to update username.");
        }
        return true;
    }

    /**
     * Changes the email address for the user.
     *
     * @param userId the user's ID.
     * @param newEmail the new email address.
     * @param verificationCodeProvided the verification code provided by the user.
     * @return True if the email was successfully changed.
     * @throws Exception if email validation fails, uniqueness check fails, verification fails, or update fails.
     */
    public boolean changeEmail(int userId, String newEmail, String verificationCodeProvided) throws Exception {

        // Validate email.
        if (newEmail == null || !EmailManager.validateEmail(newEmail)) {
            throw new Exception("Invalid email address.");
        }
        // Check if email is unique.
        if (!AbstractDatabaseManager.isEmailUnique(newEmail)) {
            throw new Exception("Email address is already in use.");
        }
        // If no verification code is provided, generate one and send an email.
        if (verificationCodeProvided == null || verificationCodeProvided.isEmpty()) {
            lastVerificationCode = generateVerificationCode();
            EmailManager.sendEmail(newEmail, "Email Verification", "Your verification code is: " + lastVerificationCode);
            throw new Exception("Verification code required; verification email sent.");
        } else {
            // Compare provided verification code with the last generated code.
            if (lastVerificationCode != null && lastVerificationCode.equals(verificationCodeProvided)) {
                lastVerificationCode = null; // Invalidate the code after successful verification.
                // Update the email in the database.
                int result = profileDatabaseManager.setEmail(userId, newEmail);
                if (result == -1) {
                    throw new Exception("Database error: unable to update email.");
                }
                return true;
            } else {
                throw new Exception("Provided verification code did not match.");
            }
        }
    }

    /**
     * Changes the password of the user.
     *
     * @param userId the user's ID.
     * @param currentPassword the user's current password.
     * @param newPassword the new password.
     * @param retypeNewPassword retyped new password for confirmation.
     * @return True if the password was successfully changed.
     * @throws Exception if any of the password validations fail or if the update fails.
     */
    public boolean changePassword(int userId, String currentPassword, String newPassword, String retypeNewPassword) throws Exception {
        String storedHashedPassword;
        String storedSalt;
        try {
            // Retrieve the stored hashed password and salt.
            storedHashedPassword = profileDatabaseManager.getPlayerPass(userId);
            storedSalt = profileDatabaseManager.getPlayerSalt(userId);
        } catch (Exception e) {
            throw new Exception("Error retrieving stored password or salt: " + e.getMessage());
        }
        // Verify that the current password matches.
        if (!PasswordManager.verifyPassword(storedHashedPassword, currentPassword, storedSalt)) {
            throw new Exception("Current password is incorrect.");
        }
        // Ensure the new passwords match.
        if (!newPassword.equals(retypeNewPassword)) {
            throw new Exception("New passwords do not match.");
        }
        // Check that the new password meets the security requirements.
        if (!PasswordManager.checkPasswordStrength(newPassword)) {
            throw new Exception("New password does not meet security requirements.");
        }
        // Generate a new salt.
        String newSalt = PasswordManager.createSalt();
        String newHashedPassword;
        try {
            // Try to hash the new password. If any crypto-related error occurs, catch it and throw our custom message.
            newHashedPassword = PasswordManager.hashPassword(newPassword, newSalt);
        } catch (Exception e) {
            throw new Exception("New password does not meet security requirements.");
        }
        // Update the password and salt in the database.
        int passUpdated = profileDatabaseManager.setPlayerPass(userId, newHashedPassword);
        int saltUpdated = profileDatabaseManager.setPlayerSalt(userId, newSalt);
        if (passUpdated == -1 || saltUpdated == -1) {
            throw new Exception("Failed to update password in the database.");
        }
        return true;
    }

    /**
     * Deletes the profile of the user.
     *
     * @param userId the user's ID.
     * @param currentPassword the user's current password.
     * @return True if the profile was deleted successfully.
     * @throws Exception if the verification fails, relationship removals fail, or deletion fails.
     */
    public boolean deleteProfile(int userId, String currentPassword) throws Exception {
        String storedHashedPassword;
        String storedSalt;

        // Retrieve the stored password and salt.
        try {
            storedHashedPassword = profileDatabaseManager.getPlayerPass(userId);
            storedSalt = profileDatabaseManager.getPlayerSalt(userId);
        } catch (Exception e) {
            throw new Exception("Error retrieving stored password: " + e.getMessage());
        }

        // Verify the current password.
        if (!PasswordManager.verifyPassword(storedHashedPassword, currentPassword, storedSalt)) {
            throw new Exception("Incorrect password.");
        }

        // Check if the player exists.
        if (!AbstractDatabaseManager.playerExists(userId)) {
            throw new Exception("Player with id " + userId + " does not exist.");
        }

        // Remove friend and block relationships.
        try {
            // Remove friends related to the user.
            for (int friendId : profileDatabaseManager.getFriendList(userId)) {
                profileDatabaseManager.removeFriend(friendId, userId);
            }
            // Remove blocked relationships: both those blocking the user and those the user blocked.
            for (int blockId : profileDatabaseManager.getBlockedBy(userId)) {
                profileDatabaseManager.removeHasBlocked(blockId, userId);
            }
            for (int blockId : profileDatabaseManager.getHasBlocked(userId)) {
                profileDatabaseManager.removeBlockedBy(blockId, userId);
            }
        } catch (Exception e) {
            throw new Exception("Error while removing relationships: " + e.getMessage());
        }

        // Delete the player profile.
        int deletionResult = AbstractDatabaseManager.removePlayerProfile(userId);
        if (deletionResult != 1) {
            throw new Exception("Error: Failed to remove player profile from database.");
        }
        return true;
    }

    /**
     * Edits the avatar of the user.
     *
     * @param userId the user's ID.
     * @param newAvatar the new avatar as a string that should be convertible to an integer.
     * @return True if the avatar was updated successfully.
     * @throws Exception if parsing fails, validation fails, or the update fails.
     */
    public boolean editAvatar(int userId, int newAvatar) throws Exception {
        int playerID;
        try {
            // Convert userId to an integer.
            playerID = userId;
        } catch (NumberFormatException e) {
            return false;
        }
        int avatar;
        try {
            // Attempt to parse the avatar string to an integer.
            avatar = Integer.parseInt(newAvatar);
            // Convert the newAvatar string to an integer.
            avatar = newAvatar;
        } catch (NumberFormatException e) {
            throw new Exception("Invalid avatar format, expected an integer value.");
        }
        // Validate that the avatar integer is within the allowed range.
        if (avatar < 1 || avatar > 5) {
            throw new Exception("Avatar value must be between 1 and 5.");
        }
        // Update the avatar in the database.
        int result = profileDatabaseManager.setAvatar(userId, avatar);
        if (result == -1) {
            throw new Exception("Database error: unable to update avatar.");
        }
        return true;
    }

    /**
     * Generates a six-digit verification code as a String.
     *
     * @return a randomly generated six-digit verification code.
     */
    private String generateVerificationCode() {
        Random random = new Random();
        return String.format("%06d", random.nextInt(1000000));
    }

    // Setter to allow dependency injection of the ProfileDatabaseManager.
    public void setProfileDatabaseManager(ProfileDatabaseManager db) {
        this.profileDatabaseManager = db;
    }
}
