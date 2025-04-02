package profile;

import networking.ProfileDatabaseManager;
import java.io.*;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProfileSettings {

    private final String PROFILE_FILE = "src/networking/database/player_profile_info.csv";
    private final String TEMP_FILE = "src/networking/database/temp_profile_info.csv";

    private Scanner scanner = new Scanner(System.in);

    /**
     * General helper to update any field for a given playerID.
     * The record is identified by the value in field index 0.
     *
     * @param playerID   The player's ID (integer).
     * @param fieldIndex The index of the field to update.
     * @param newValue   The new value to set.
     * @return true if update succeeded, false otherwise.
     */
    private boolean updateFieldInDatabase(int playerID, int fieldIndex, String newValue) {
        boolean playerFound = false;
        List<String> updatedLines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(PROFILE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",");
                // Ensure record has exactly TOTAL_VALUES_PROFILE fields.
                if (fields.length < ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    fields = Arrays.copyOf(fields, ProfileDatabaseManager.TOTAL_VALUES_PROFILE);
                    for (int i = 0; i < fields.length; i++) {
                        if (fields[i] == null) {
                            fields[i] = "null";
                        }
                    }
                }
                if (fields.length == ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    // Check the record by comparing the player ID at index 0.
                    if (Integer.parseInt(fields[0]) == playerID) {
                        fields[fieldIndex] = newValue;
                        playerFound = true;
                    }
                }
                updatedLines.add(String.join(",", fields));
            }
        } catch (IOException e) {
            // For production, replace with GUI error message.
            return false;
        }

        if (!playerFound) {
            // For production: display "User not found in database."
            return false;
        }

        // Write updated records to a temporary file.
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TEMP_FILE))) {
            for (String updatedLine : updatedLines) {
                bw.write(updatedLine);
                bw.newLine();
            }
        } catch (IOException e) {
            // For production: display error about writing temporary file.
            return false;
        }

        File originalFile = new File(PROFILE_FILE);
        File tempFile = new File(TEMP_FILE);
        if (originalFile.delete() && tempFile.renameTo(originalFile)) {
            return true;
        } else {
            // For production: display error updating the database file.
            return false;
        }
    }

    /**
     * Helper method to check if the given new username is unique among all records (except current user).
     */
    private boolean isUsernameUnique(int currentPlayerID, String newUserName) {
        try (BufferedReader br = new BufferedReader(new FileReader(PROFILE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",");
                if (fields.length < ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    fields = Arrays.copyOf(fields, ProfileDatabaseManager.TOTAL_VALUES_PROFILE);
                }
                if (fields.length == ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    int id = Integer.parseInt(fields[0]);
                    String username = fields[1];
                    if (id != currentPlayerID && username.equalsIgnoreCase(newUserName)) {
                        return false;
                    }
                }
            }
        } catch (IOException e) {
            return false;
        }
        return true;
    }

    /**
     * Helper method to check if the given new email is unique among all records (except current user).
     */
    private boolean isEmailUnique(int currentPlayerID, String newEmail) {
        try (BufferedReader br = new BufferedReader(new FileReader(PROFILE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",");
                if (fields.length < ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    fields = Arrays.copyOf(fields, ProfileDatabaseManager.TOTAL_VALUES_PROFILE);
                }
                if (fields.length == ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    int id = Integer.parseInt(fields[0]);
                    String email = fields[3];
                    if (id != currentPlayerID && email.equalsIgnoreCase(newEmail)) {
                        return false;
                    }
                }
            }
        } catch (IOException e) {
            return false;
        }
        return true;
    }

    /**
     * Deletes the entire profile record for the given playerID.
     */
    private boolean deleteProfileRecord(int playerID) {
        boolean playerFound = false;
        List<String> updatedLines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(PROFILE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",");
                if (fields.length < ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    fields = Arrays.copyOf(fields, ProfileDatabaseManager.TOTAL_VALUES_PROFILE);
                }
                if (Integer.parseInt(fields[0]) == playerID) {
                    playerFound = true;
                    continue;
                }
                updatedLines.add(String.join(",", fields));
            }
        } catch (IOException e) {
            return false;
        }

        if (!playerFound) {
            return false;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TEMP_FILE))) {
            for (String updatedLine : updatedLines) {
                bw.write(updatedLine);
                bw.newLine();
            }
        } catch (IOException e) {
            return false;
        }

        File originalFile = new File(PROFILE_FILE);
        File tempFile = new File(TEMP_FILE);
        if (originalFile.delete() && tempFile.renameTo(originalFile)) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Edits the bio for the given user.
     * The bio is validated before being updated.
     */
    protected boolean editBio(String userId, String newBio) {
        int playerID;
        try {
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            // GUI: showError("Invalid user ID");
            return false;
        }

        // Validate bio: adjust restrictions as needed.
        if (newBio.contains(",") || newBio.contains(" ")) { // (Note: disallowing spaces may be too strict.)
            // GUI: showError("Bio cannot contain commas or spaces.");
            return false;
        }
        if (newBio.length() < 10) {
            // GUI: showError("Bio must be at least 10 characters long.");
            return false;
        }
        if (newBio.length() > 150) {
            // GUI: showError("Bio cannot exceed 150 characters.");
            return false;
        }

        // Optionally, retrieve current bio using getter:
        String currentBio = ProfileDatabaseManager.getBio(playerID);
        // GUI: showNotification("Current Bio: " + currentBio);

        boolean updateSuccess = updateFieldInDatabase(playerID, 4, newBio);
        if (updateSuccess) {
            // GUI: showNotification("Successfully updated bio.");
            return true;
        } else {
            // GUI: showError("Failed to update bio.");
            return false;
        }
    }

    /**
     * Deletes the profile record after verifying the user's password.
     */
    protected boolean deleteBio(String userID) {
        int playerID;
        try {
            playerID = Integer.parseInt(userID);
        } catch (NumberFormatException e) {
            // GUI: showError("Invalid user ID");
            return false;
        }

        String storedPassword;
        try {
            storedPassword = ProfileDatabaseManager.getPlayerPass(playerID);
        } catch (Exception e) {
            // GUI: showError("Error retrieving stored password: " + e.getMessage());
            return false;
        }

        // GUI: showNotification("Enter current password to confirm deletion:");
        String currentPassword = scanner.nextLine().trim();
        if (!currentPassword.equals(storedPassword)) {
            // GUI: showError("Incorrect Password.");
            return false;
        }

        boolean deletionSuccess = deleteProfileRecord(playerID);
        if (deletionSuccess) {
            // GUI: showNotification("Successfully deleted profile.");
            return true;
        } else {
            // GUI: showError("Failed to delete profile.");
            return false;
        }
    }

    /**
     * Edits the username for the given user.
     * Uses the getter to display the current username and verifies uniqueness.
     */
    protected boolean editUsername(String userId, String newUserName) {
        int playerID;
        try {
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            // GUI: showError("Invalid user ID");
            return false;
        }

        // Retrieve and display the current username using the getter.
        String currentUsername = ProfileDatabaseManager.getPlayerUsername(playerID);
        // GUI: showNotification("Current username: " + currentUsername);

        // Validate new username.
        if (newUserName.length() < 3 || newUserName.length() > 20) {
            // GUI: showError("Username must be between 3 and 20 characters.");
            return false;
        }
        if (!newUserName.matches("^[a-zA-Z0-9]+$")) {
            // GUI: showError("Username can only contain letters and numbers.");
            return false;
        }
        if (!isUsernameUnique(playerID, newUserName)) {
            // GUI: showError("Username is already taken.");
            return false;
        }

        boolean updateSuccess = updateFieldInDatabase(playerID, 1, newUserName);
        if (updateSuccess) {
            // GUI: showNotification("Username updated successfully.");
            return true;
        } else {
            // GUI: showError("Failed to update username.");
            return false;
        }
    }

    /**
     * Edits the email for the given user.
     * Validates the format using a regex and checks uniqueness.
     */
    protected boolean editEmail(String userId, String newEmail) {
        int playerID;
        try {
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            // GUI: showError("Invalid user ID");
            return false;
        }

        // Retrieve and display the current email using the getter.
        String currentEmail = ProfileDatabaseManager.getEmail(playerID);
        // GUI: showNotification("Current email: " + currentEmail);

        // Validate email format using a regex.
        if (newEmail == null || !newEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            // GUI: showError("Invalid email format.");
            return false;
        }
        if (!isEmailUnique(playerID, newEmail)) {
            // GUI: showError("Email is already taken.");
            return false;
        }

        boolean updateSuccess = updateFieldInDatabase(playerID, 3, newEmail);
        if (updateSuccess) {
            // GUI: showNotification("Email updated successfully.");
            return true;
        } else {
            // GUI: showError("Failed to update email.");
            return false;
        }
    }

    protected boolean editPassword(String userId, String newPassword) {
        int playerID;
        try {
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            // GUI: showError("Invalid user ID");
            return false;
        }

        // Retrieve stored hashed password and salt (salt is now stored at field index 5).
        String storedHashedPassword;
        String storedSalt;
        try {
            storedHashedPassword = ProfileDatabaseManager.getPlayerPass(playerID);
            storedSalt = ProfileDatabaseManager.getPlayerSalt(playerID); // This getter should be implemented in ProfileDatabaseManager.
        } catch (Exception e) {
            // GUI: showError("Error retrieving stored password or salt: " + e.getMessage());
            return false;
        }

        // Prompt the user for their current password.
        System.out.println("Enter current password:");
        String currentPassword = scanner.nextLine().trim();

        // Verify that the entered current password is correct.
        boolean validCurrent = PasswordManager.verifyPassword(storedHashedPassword, currentPassword, storedSalt);
        if (!validCurrent) {
            // GUI: showError("Current password is incorrect.");
            return false;
        }

        // Prompt for the new password and confirmation.
        System.out.println("Enter new password:");
        String enteredNewPassword = scanner.nextLine().trim();
        System.out.println("Retype new password:");
        String retypeNewPassword = scanner.nextLine().trim();

        if (!enteredNewPassword.equals(retypeNewPassword)) {
            // GUI: showError("New passwords do not match.");
            return false;
        }

        // Validate the strength of the new password.
        if (!PasswordManager.checkPasswordStrength(enteredNewPassword)) {
            // GUI: showError("New password does not meet security requirements.");
            return false;
        }

        // Generate a new salt and hash the new password.
        String newSalt = PasswordManager.createSalt();
        String newHashedPassword = PasswordManager.hashPassword(enteredNewPassword, newSalt);

        // Update the password (field index 2) and salt (field index 5).
        boolean updatePassSuccess = updateFieldInDatabase(playerID, 2, newHashedPassword);
        boolean updateSaltSuccess = updateFieldInDatabase(playerID, 5, newSalt);

        if (updatePassSuccess && updateSaltSuccess) {
            // GUI: showNotification("Password updated successfully.");
            return true;
        } else {
            // GUI: showError("Failed to update password.");
            return false;
        }
    }



    /**
     * Stub for editing avatar. To be implemented.
     */
    protected boolean editAvatar(String userId, String newAvatar) {
        // Use updateFieldInDatabase with field index 7 (avatar)
        return true;
    }

    /**
     * Stub for logging out. To be implemented.
     */
    protected boolean logout() {
        return true;
    }
}
