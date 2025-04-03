package profile;

// Import necessary classes for networking and I/O operations.
import networking.ClientHandler;
import networking.ProfileDatabaseManager;
import profile.EmailManager;
import profile.PasswordManager;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

/**
 * The ProfileSettings class provides methods to modify user profile details
 * such as bio, username, email, password, avatar and to delete the profile.
 * It also includes a logout method which closes the user's connection.
 * All operations interact with a CSV-based database via the ProfileDatabaseManager.
 *
 * <p>Note: All input values are passed from the networking layer .
 * The class uses a two-step email verification for email changes.</p>
 *
 * @author
 */
public class ProfileSettings {

    // Instance of ProfileDatabaseManager used for reading and writing profile data.
    private ProfileDatabaseManager profileDatabaseManager;

    // Constant representing the path to the CSV file holding profile information.
    private final String PROFILE_FILE = "src/networking/database/player_profile_info.csv";

    // Constant representing the temporary file used when updating or deleting profiles.
    private final String TEMP_FILE = "src/networking/database/temp_profile_info.csv";

    // Reference to the ClientHandler, which manages the user's connection.
    private ClientHandler clientHandler;

    /**
     * Field to store the last generated verification code for email updates.
     * This simulates a two-step email verification process.
     */
    private String lastVerificationCode;

    /**
     * Constructs a ProfileSettings instance.
     *
     * @param clientHandler a ClientHandler instance that manages the connection for this profile.
     */
    public ProfileSettings(ClientHandler clientHandler) {
        // Create a new ProfileDatabaseManager instance.
        this.profileDatabaseManager = new ProfileDatabaseManager();
        // Save the passed ClientHandler for later use (e.g., in logout).
        this.clientHandler = clientHandler;
    }

    /**
     * Helper method to check if a given new username is unique in the CSV database.
     *
     * @param currentPlayerID the player's current ID
     * @param newUserName the new username to be checked
     * @return true if the username is unique; false otherwise
     */
    private boolean isUsernameUnique(int currentPlayerID, String newUserName) {
        // Open the profile CSV file for reading using try-with-resources.
        try (BufferedReader br = new BufferedReader(new FileReader(PROFILE_FILE))) {
            String line;
            // Read the file line by line.
            while ((line = br.readLine()) != null) {
                // Split the CSV line into fields.
                String[] fields = line.split(",");
                // Ensure the record has the required number of fields.
                if (fields.length < ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    fields = Arrays.copyOf(fields, ProfileDatabaseManager.TOTAL_VALUES_PROFILE);
                }
                // If record is complete, check the username.
                if (fields.length == ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    int id = Integer.parseInt(fields[0]); // Player ID from CSV.
                    String username = fields[1];           // Username from CSV.
                    // If the id is not the current user's and the username matches (ignoring case), return false.
                    if (id != currentPlayerID && username.equalsIgnoreCase(newUserName)) {
                        return false;
                    }
                }
            }
        } catch (IOException e) {
            // If an error occurs during file reading, log it and return false.
            System.out.println("Error reading username for uniqueness check: " + e.getMessage());
            return false;
        }
        // If no matching username is found, return true.
        return true;
    }

    /**
     * Helper method to check if a given new email is unique in the CSV database.
     *
     * @param currentPlayerID the player's current ID
     * @param newEmail the new email to be checked
     * @return true if the email is unique; false otherwise
     */
    private boolean isEmailUnique(int currentPlayerID, String newEmail) {
        // Open the profile CSV file for reading.
        try (BufferedReader br = new BufferedReader(new FileReader(PROFILE_FILE))) {
            String line;
            // Read the CSV file line by line.
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",");
                // Ensure that we have the required number of fields.
                if (fields.length < ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    fields = Arrays.copyOf(fields, ProfileDatabaseManager.TOTAL_VALUES_PROFILE);
                }
                // Check the email field if record is complete.
                if (fields.length == ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    int id = Integer.parseInt(fields[0]);
                    String email = fields[3];
                    // If the id is not current and the email matches (ignoring case), return false.
                    if (id != currentPlayerID && email.equalsIgnoreCase(newEmail)) {
                        return false;
                    }
                }
            }
        } catch (IOException e) {
            // Print any IOException error message.
            System.out.println("Error reading email for uniqueness check: " + e.getMessage());
            return false;
        }
        // Return true if no duplicate email is found.
        return true;
    }

    /**
     * Helper method that deletes a profile record from the CSV file for a given player.
     *
     * @param playerID the ID of the player whose profile is to be deleted
     * @return true if the record is successfully deleted; false otherwise
     */
    private boolean deleteProfileRecord(int playerID) {
        // Flag to determine if the profile exists.
        boolean playerFound = false;
        // List to hold all lines that are not deleted.
        List<String> updatedLines = new ArrayList<>();

        // Read the existing CSV file.
        try (BufferedReader br = new BufferedReader(new FileReader(PROFILE_FILE))) {
            String line;
            // Process each line of the CSV.
            while ((line = br.readLine()) != null) {
                String[] fields = line.split("-");
                // Ensure each line has the required number of fields.
                if (fields.length < ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    fields = Arrays.copyOf(fields, ProfileDatabaseManager.TOTAL_VALUES_PROFILE);
                }
                // If the current line corresponds to the player to delete, mark found and skip it.
                if (Integer.parseInt(fields[0]) == playerID) {
                    playerFound = true;
                    continue;
                }
                // Otherwise, add the line to the updated list.
                updatedLines.add(String.join("-", fields));
            }
        } catch (IOException e) {
            System.out.println("Error reading file for deletion: " + e.getMessage());
            return false;
        }

        // If the player was not found, print a message and return false.
        if (!playerFound) {
            System.out.println("User not found.");
            return false;
        }

        // Write the updated lines into a temporary file.
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TEMP_FILE))) {
            for (String updatedLine : updatedLines) {
                bw.write(updatedLine); // Write each updated record.
                bw.newLine();          // Write a newline after each record.
            }
        } catch (IOException e) {
            System.out.println("Error writing temporary file during deletion: " + e.getMessage());
            return false;
        }

        // Replace the original file with the temporary file.
        File originalFile = new File(PROFILE_FILE);
        File tempFile = new File(TEMP_FILE);
        if (originalFile.delete() && tempFile.renameTo(originalFile)) {
            return true;
        } else {
            System.out.println("Error finalizing profile deletion.");
            return false;
        }
    }

    /**
     * Method 1: Edit Bio – Validates and updates the user's bio.
     * The bio cannot contain '-' characters and must be between 10 and 120 characters long.
     *
     * @param userId the user ID as a string
     * @param newBio the new bio text
     * @return true if the bio was updated successfully; false otherwise
     */
    public boolean editBio(String userId, String newBio) {
        int playerID;
        try {
            // Convert userId string to an integer.
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            return false;
        }
        // Check if the bio contains a dash (which is not allowed).
        if (newBio.contains("-")) {
            return false;
        }
        // Check if the bio's length is within acceptable bounds.
        if (newBio.length() < 10 || newBio.length() > 120) {
            return false;
        }
        // Update the bio in the database; return true if the update is successful.
        return profileDatabaseManager.setBio(playerID, newBio) != -1;
    }

    /**
     * Method 2: Edit Username – Validates and updates the user's username.
     * The username must be alphanumeric, not contain dashes, be between 3 and 20 characters,
     * and must be unique.
     *
     * @param userId the user ID as a string
     * @param newUserName the new username
     * @return true if the username was updated successfully; false otherwise
     */
    public boolean editUsername(String userId, String newUserName) {
        int playerID;
        try {
            // Convert the provided userId to an integer.
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            return false;
        }
        // Validate that the username does not contain dashes.
        if (newUserName.contains("-")) {
            return false;
        }
        // Validate the length of the username.
        if (newUserName.length() < 3 || newUserName.length() > 20) {
            return false;
        }
        // Ensure the username consists of only alphanumeric characters.
        if (!newUserName.matches("^[a-zA-Z0-9]+$")) {
            return false;
        }
        // Check if the new username is unique.
        if (!isUsernameUnique(playerID, newUserName)) {
            return false;
        }
        // Update the username in the database and return the success status.
        return profileDatabaseManager.setPlayerUsername(playerID, newUserName) != -1;
    }

    /**
     * Method 3: Change Email – Validates the new email and manages a two-step verification process.
     * If no verification code is provided, a code is generated and sent via email.
     * If a verification code is provided, it is checked against the stored code.
     *
     * @param userId the user ID as a string
     * @param newEmail the new email address
     * @param verificationCodeProvided the verification code provided by the user (can be null or empty)
     * @return true if the email was updated successfully after verification; false otherwise
     */
    public boolean changeEmail(String userId, String newEmail, String verificationCodeProvided) {
        int playerID;
        try {
            // Parse the userId string to an integer.
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            return false;
        }
        // Validate the new email format using EmailManager.
        if (newEmail == null || !EmailManager.validateEmail(newEmail)) {
            return false;
        }
        // Check if the email is unique.
        if (!isEmailUnique(playerID, newEmail)) {
            return false;
        }
        // If no verification code is provided, generate one and send it.
        if (verificationCodeProvided == null || verificationCodeProvided.isEmpty()) {
            lastVerificationCode = generateVerificationCode();
            EmailManager.sendEmail(newEmail, "Email Verification", "Your verification code is: " + lastVerificationCode);
            // Return false to indicate that verification is pending.
            return false;
        } else {
            // If a code is provided, verify it.
            if (lastVerificationCode != null && lastVerificationCode.equals(verificationCodeProvided)) {
                // Clear the stored verification code after successful verification.
                lastVerificationCode = null;
                // Update the email in the database.
                return profileDatabaseManager.setEmail(playerID, newEmail) != -1;
            } else {
                // Provided code did not match.
                return false;
            }
        }
    }

    /**
     * Method 4: Change Password – Verifies the current password and updates it to a new password.
     *
     * @param userId the user ID as a string
     * @param currentPassword the user's current password
     * @param newPassword the new password to be set
     * @param retypeNewPassword the new password retyped for confirmation
     * @return true if the password was changed successfully; false otherwise
     * @throws Exception if there is an error retrieving stored credentials
     */
    public boolean changePassword(String userId, String currentPassword, String newPassword, String retypeNewPassword) throws Exception {
        int playerID;
        try {
            // Convert the userId string to an integer.
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid user ID.");
            return false;
        }
        String storedHashedPassword;
        String storedSalt;
        try {
            // Retrieve the stored hashed password and salt from the database.
            storedHashedPassword = profileDatabaseManager.getPlayerPass(playerID);
            storedSalt = profileDatabaseManager.getPlayerSalt(playerID);
        } catch (Exception e) {
            System.out.println("Error retrieving stored password or salt: " + e.getMessage());
            return false;
        }
        // Verify that the provided current password matches the stored one.
        if (!PasswordManager.verifyPassword(storedHashedPassword, currentPassword, storedSalt)) {
            System.out.println("Current password is incorrect.");
            return false;
        }
        // Check that the new password and its retyped version match.
        if (!newPassword.equals(retypeNewPassword)) {
            System.out.println("New passwords do not match.");
            return false;
        }
        // Verify that the new password meets the required strength.
        if (!PasswordManager.checkPasswordStrength(newPassword)) {
            System.out.println("New password does not meet security requirements.");
            return false;
        }
        // Generate a new salt and hash the new password.
        String newSalt = PasswordManager.createSalt();
        String newHashedPassword = PasswordManager.hashPassword(newPassword, newSalt);
        // Update the password and salt in the database.
        int passUpdated = profileDatabaseManager.setPlayerPass(playerID, newHashedPassword);
        int saltUpdated = profileDatabaseManager.setPlayerSalt(playerID, newSalt);
        if (passUpdated == -1 || saltUpdated == -1) {
            System.out.println("Failed to update password.");
            return false;
        } else {
            System.out.println("Password changed successfully.");
            return true;
        }
    }

    /**
     * Method 5: Delete Profile – Verifies the current password, deletes the profile record, and logs out.
     *
     * @param userId the user ID as a string
     * @param currentPassword the user's current password for verification
     * @return true if the profile was deleted successfully; false otherwise
     */
    public boolean deleteProfile(String userId, String currentPassword) {
        int playerID;
        try {
            // Convert the userId to an integer.
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid user ID.");
            return false;
        }
        String storedHashedPassword;
        String storedSalt;
        try {
            // Retrieve the stored password and salt.
            storedHashedPassword = profileDatabaseManager.getPlayerPass(playerID);
            storedSalt = profileDatabaseManager.getPlayerSalt(playerID);
        } catch (Exception e) {
            System.out.println("Error retrieving stored password: " + e.getMessage());
            return false;
        }
        // Verify the current password.
        if (!PasswordManager.verifyPassword(storedHashedPassword, currentPassword, storedSalt)) {
            System.out.println("Incorrect password.");
            return false;
        }
        // Delete the profile record and, if successful, log out.
        if (deleteProfileRecord(playerID)) {
            logout(); // Call logout to close the connection.
            System.out.println("Profile deleted successfully.");
            return true;
        } else {
            System.out.println("Failed to delete profile.");
            return false;
        }
    }

    /**
     * Method 6: Edit Avatar – Validates and updates the user's avatar selection.
     * The avatar value must be a number between 1 and 5.
     *
     * @param userId the user ID as a string
     * @param newAvatar the new avatar value as a string
     * @return true if the avatar was updated successfully; false otherwise
     */
    public boolean editAvatar(String userId, String newAvatar) {
        int playerID;
        try {
            // Convert userId to an integer.
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            return false;
        }
        int avatar;
        try {
            // Convert the newAvatar string to an integer.
            avatar = Integer.parseInt(newAvatar);
        } catch (NumberFormatException e) {
            return false;
        }
        // Validate that the avatar number is within the allowed range.
        if (avatar < 1 || avatar > 5) {
            return false;
        }
        // Update the avatar in the database.
        return profileDatabaseManager.setAvatar(playerID, avatar) != -1;
    }

    /**
     * Method 7: Logout – Closes the user's connection using the ClientHandler's closeEverything() method.
     */
    public void logout() {
        // Call the ClientHandler's closeEverything method, passing its Socket, BufferedReader, and BufferedWriter.
        clientHandler.closeEverything(clientHandler.getSocket(),
                clientHandler.getBufferedReader(),
                clientHandler.getBufferedWriter());
        System.out.println("User logged out successfully.");
    }

    /**
     * Helper method to generate a random 6-digit verification code.
     *
     * @return a string representing a 6-digit number, padded with zeros if necessary
     */
    private String generateVerificationCode() {
        // Create a new Random object.
        Random random = new Random();
        // Generate a random integer less than 1,000,000 and format it as a 6-digit string.
        return String.format("%06d", random.nextInt(1000000));
    }
}
