package profile;

import networking.AbstractDatabaseManager;
import networking.ProfileDatabaseManager;
import java.util.Random;

/**
 * The ProfileSettings class provides methods to modify a user's profile, including editing bio,
 * username, email, password, avatar, and deleting the profile. It validates inputs and interacts with
 * the underlying database via ProfileDatabaseManager and  AbstractDatabaseManager.
 */
public class ProfileSettings {

    private ProfileDatabaseManager profileDatabaseManager;
    private String lastVerificationCode;

    /**
     * Method edits the bio of the user.
     *
     * @param userId the user's ID whose bio is to be updated.
     * @param newBio the new bio string.
     * @return True if the bio is updated successfully, False otherwise.
     */
    public boolean editBio(int userId, String newBio) {
        // Disallow bio with '~' character.
        if (newBio.contains("~")) {
            return false;
        }
        // Validate bio length.
        if (newBio.length() < 10 || newBio.length() > 120) {
            return false;
        }
        // Validate that the bio contains only alphanumeric characters.
        if (!newBio.matches("^[a-zA-Z0-9]+$")) {
            return false;
        }
        // Update the bio in the database.
        return profileDatabaseManager.setBio(userId, newBio) != -1;
    }

    /**
     * Method edits the username of the user.
     *
     * @param userId the user's ID whose username is to be updated.
     * @param newUserName the new username.
     * @return True if the username was updated successfully, False otherwise.
     */
    public boolean editUsername(int userId, String newUserName) {
        // Disallow username with '~' character.
        if (newUserName.contains("~")) {
            return false;
        }
        // Validate username length.
        if (newUserName.length() < 3 || newUserName.length() > 20) {
            return false;
        }
        // Validate that the username contains only alphanumeric characters.
        if (!newUserName.matches("^[a-zA-Z0-9]+$")) {
            return false;
        }
        // Check uniqueness of the username.
        if (!AbstractDatabaseManager.isUsernameUnique(newUserName)) {
            return false;
        }
        // Update the username in the database.
        return profileDatabaseManager.setPlayerUsername(userId, newUserName) != -1;
    }

    /**
     * Method changes the email address for the user.
     * <p> If the provided email fails validation or isn't unique, the method returns false. If no
     * verification code is provided, a new code is generated, and an email is sent to the new address.
     * If a verification code is provided, it must match the generated code.</p>
     *
     * @param userId the user's ID.
     * @param newEmail the new email address.
     * @param verificationCodeProvided the verification code provided by the user.
     * @return True if the email was successfully changed, False otherwise.
     */
    public boolean changeEmail(int userId, String newEmail, String verificationCodeProvided) {

        // Validate email.
        if (newEmail == null || !EmailManager.validateEmail(newEmail)) {
            return false;
        }
        // Check if email is unique.
        if (!AbstractDatabaseManager.isEmailUnique(newEmail)) {
            return false;
        }
        // If no verification code is provided, generate one and send an email.
        if (verificationCodeProvided == null || verificationCodeProvided.isEmpty()) {
            lastVerificationCode = generateVerificationCode();
            EmailManager.sendEmail(newEmail, "Email Verification", "Your verification code is: " + lastVerificationCode);
            return false;
        } else {
            // Compare provided verification code with the last generated code.
            if (lastVerificationCode != null && lastVerificationCode.equals(verificationCodeProvided)) {
                lastVerificationCode = null; // Invalidate the code after successful verification.
                // Update the email in the database.
                return profileDatabaseManager.setEmail(userId, newEmail) != -1;
            } else {
                // Provided verification code did not match.
                return false;
            }
        }
    }

    /**
     * Method changes the password of the user.
     * <p>The method checks the current password for correctness, ensures the new passwords match and meet
     * security requirements, and then updates the hashed password and salt in the database.</p>
     *
     * @param userId the user's ID.
     * @param currentPassword the user's current password.
     * @param newPassword the new password.
     * @param retypeNewPassword retyped new password for confirmation.
     * @return True if the password was successfully changed, False otherwise.
     */
    public boolean changePassword(int userId, String currentPassword, String newPassword, String retypeNewPassword) {
        String storedHashedPassword;
        String storedSalt;
        try {
            // Retrieve the stored hashed password and salt.
            storedHashedPassword = profileDatabaseManager.getPlayerPass(userId);
            storedSalt = profileDatabaseManager.getPlayerSalt(userId);
        } catch (Exception e) {
            System.out.println("Error retrieving stored password or salt: " + e.getMessage());
            return false;
        }
        // Verify that the current password matches.
        if (!PasswordManager.verifyPassword(storedHashedPassword, currentPassword, storedSalt)) {
            System.out.println("Current password is incorrect.");
            return false;
        }
        // Ensure the new passwords match.
        if (!newPassword.equals(retypeNewPassword)) {
            System.out.println("New passwords do not match.");
            return false;
        }
        // Check that the new password meets the security requirements.
        if (!PasswordManager.checkPasswordStrength(newPassword)) {
            System.out.println("New password does not meet security requirements.");
            return false;
        }
        // Generate a new salt and hash the new password.
        String newSalt = PasswordManager.createSalt();
        String newHashedPassword = PasswordManager.hashPassword(newPassword, newSalt);

        // Update the password and salt in the database.
        int passUpdated = profileDatabaseManager.setPlayerPass(userId, newHashedPassword);
        int saltUpdated = profileDatabaseManager.setPlayerSalt(userId, newSalt);
        if (passUpdated == -1 || saltUpdated == -1) {
            System.out.println("Failed to update password.");
            return false;
        } else {
            System.out.println("Password changed successfully.");
            return true;
        }
    }

    /**
     * Method deletes the profile of the user.
     *
     * <p>This method verifies the user's current password, checks if the user exists, removes any friend
     * and block relationships, and then deletes the profile from the database.</p>
     *
     * @param userId the user's ID.
     * @param currentPassword the user's current password.
     * @return True if the profile was deleted successfully, False otherwise.
     */
    public boolean deleteProfile(int userId, String currentPassword) {
        String storedHashedPassword;
        String storedSalt;

        // Retrieve the stored password and salt.
        try {
            storedHashedPassword = profileDatabaseManager.getPlayerPass(userId);
            storedSalt = profileDatabaseManager.getPlayerSalt(userId);
        } catch (Exception e) {
            System.out.println("Error retrieving stored password: " + e.getMessage());
            return false;
        }

        // Verify the current password.
        if (!PasswordManager.verifyPassword(storedHashedPassword, currentPassword, storedSalt)) {
            System.out.println("Incorrect password.");
            return false;
        }

        // Check if the player exists.
        if (!AbstractDatabaseManager.playerExists(userId)) {
            System.out.println("Player with id " + userId + " does not exist.");
            return false;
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
            System.out.println("Error while removing relationships: " + e.getMessage());
            return false;
        }

        // Delete the player profile.
        int deletionResult = AbstractDatabaseManager.removePlayerProfile(userId);
        if (deletionResult == 1) {
            System.out.println("Profile successfully deleted.");
            return true;
        } else {
            System.out.println("Error: Failed to remove player profile from database.");
            return false;
        }
    }

    /**
     * Method edits the avatar of the user.
     *
     * @param userId the user's ID.
     * @param newAvatar the new avatar as a string that should be convertible to an integer.
     * @return True if the avatar was updated successfully, False otherwise.
     */
    public boolean editAvatar(int userId, String newAvatar) {
        int avatar;
        try {
            // Attempt to parse the avatar string to an integer.
            avatar = Integer.parseInt(newAvatar);
        } catch (NumberFormatException e) {
            return false;
        }
        // Validate that the avatar integer is within the allowed range.
        if (avatar < 1 || avatar > 5) {
            return false;
        }
        // Update the avatar in the database.
        return profileDatabaseManager.setAvatar(userId, avatar) != -1;
    }

    /**
     * Method Generates a six-digit verification code as a String.
     *
     * @return a randomly generated six-digit verification code.
     */
    private String generateVerificationCode() {
        // Create a new Random object.
        Random random = new Random();
        // Generate a random integer less than 1,000,000 and format it as a 6-digit string.
        return String.format("%06d", random.nextInt(1000000));
    }
}
