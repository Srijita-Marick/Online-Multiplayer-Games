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
     * The player record is identified by the value in field index 0.
     *
     * @param playerID The player's ID (integer).
     * @param fieldIndex The index of the field to update.
     * @param newValue The new value to set.
     * @return true if update succeeded, false otherwise.
     */
    private boolean updateFieldInDatabase(int playerID, int fieldIndex, String newValue) {
        boolean playerFound = false;
        List<String> updatedLines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(PROFILE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",");
                // Ensure the record has exactly TOTAL_VALUES_PROFILE fields.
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
            // For production, replace with gui.showError(...)
            return false;
        }

        if (!playerFound) {
            // For production: gui.showError("User not found in database.");
            return false;
        }

        // Write updated records to a temporary file.
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TEMP_FILE))) {
            for (String updatedLine : updatedLines) {
                bw.write(updatedLine);
                bw.newLine();
            }
        } catch (IOException e) {
            // For production: gui.showError("Error writing temporary file: " + e.getMessage());
            return false;
        }

        File originalFile = new File(PROFILE_FILE);
        File tempFile = new File(TEMP_FILE);
        if (originalFile.delete() && tempFile.renameTo(originalFile)) {
            return true;
        } else {
            // For production: gui.showError("Error updating the database file: " + PROFILE_FILE);
            return false;
        }
    }

    /**
     * Helper method that checks if the given new username is unique.
     * It reads all records from the CSV file (excluding the record with the currentPlayerID)
     * and returns false if any record uses the new username (ignoring case).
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
                    // If this record is not the current user and the username matches (case-insensitive), it's not unique.
                    if (id != currentPlayerID && username.equalsIgnoreCase(newUserName)) {
                        return false;
                    }
                }
            }
        } catch (IOException e) {
            // In production, handle or log the error appropriately.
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
                // If this is the record to delete, skip it.
                if (Integer.parseInt(fields[0]) == playerID) {
                    playerFound = true;
                    continue;
                }
                updatedLines.add(String.join(",", fields));
            }
        } catch (IOException e) {
            // For production: gui.showError("Error reading database: " + e.getMessage());
            return false;
        }

        if (!playerFound) {
            // For production: gui.showError("User not found in database.");
            return false;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TEMP_FILE))) {
            for (String updatedLine : updatedLines) {
                bw.write(updatedLine);
                bw.newLine();
            }
        } catch (IOException e) {
            // For production: gui.showError("Error writing temporary file: " + e.getMessage());
            return false;
        }

        File originalFile = new File(PROFILE_FILE);
        File tempFile = new File(TEMP_FILE);
        if (originalFile.delete() && tempFile.renameTo(originalFile)) {
            return true;
        } else {
            // For production: gui.showError("Error updating the database file during deletion.");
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
            // gui.showError("Invalid user ID");
            return false;
        }

        // Validate bio (adjust restrictions as needed)
        if (newBio.contains(",") || newBio.contains(" ")) {  // Note: disallowing spaces may be too strict.
            // gui.showError("Bio cannot contain commas or spaces.");
            return false;
        }
        if (newBio.length() < 10) {
            // gui.showError("Bio must be at least 10 characters long.");
            return false;
        }
        if (newBio.length() > 150) {
            // gui.showError("Bio cannot exceed 150 characters.");
            return false;
        }

        // Optionally, show current bio:
        // String currentBio = ProfileDatabaseManager.getBio(playerID);
        // gui.showNotification("Current Bio: " + currentBio);

        boolean updateSuccess = updateFieldInDatabase(playerID, 4, newBio);
        if (updateSuccess) {
            // gui.showNotification("Successfully updated bio.");
            return true;
        } else {
            // gui.showError("Failed to update bio.");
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
            // gui.showError("Invalid user ID");
            return false;
        }

        String storedPassword;
        try {
            storedPassword = ProfileDatabaseManager.getPlayerPass(playerID);
        } catch (Exception e) {
            // gui.showError("Error retrieving stored password: " + e.getMessage());
            return false;
        }

        // gui.showNotification("Enter current password to confirm deletion:");
        String currentPassword = scanner.nextLine().trim();
        if (!currentPassword.equals(storedPassword)) {
            // gui.showError("Incorrect Password.");
            return false;
        }

        boolean deletionSuccess = deleteProfileRecord(playerID);
        if (deletionSuccess) {
            // gui.showNotification("Successfully deleted profile.");
            return true;
        } else {
            // gui.showError("Failed to delete profile.");
            return false;
        }
    }

    protected boolean editUsername(String userId, String newUserName) {
        int playerID;
        try {
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            // GUI: showError("Invalid user ID");
            return false;
        }

        // Retrieve and display the current username using the getter from ProfileDatabaseManager.
        String currentUsername = ProfileDatabaseManager.getPlayerUsername(playerID);
        // GUI: showNotification("Current username: " + currentUsername);

        // Validate new username length.
        if (newUserName.length() < 3 || newUserName.length() > 20) {
            // GUI: showError("Username must be between 3 and 20 characters.");
            return false;
        }

        // Validate that the username contains only alphanumeric characters.
        if (!newUserName.matches("^[a-zA-Z0-9]+$")) {
            // GUI: showError("Username can only contain letters and numbers.");
            return false;
        }

        // Check that the new username is unique among all records.
        if (!isUsernameUnique(playerID, newUserName)) {
            // GUI: showError("Username is already taken.");
            return false;
        }

        // Update the username using the general update helper (field index 1).
        boolean updateSuccess = updateFieldInDatabase(playerID, 1, newUserName);
        if (updateSuccess) {
            // GUI: showNotification("Username updated successfully.");
            return true;
        } else {
            // GUI: showError("Failed to update username.");
            return false;
        }
    }


    protected boolean editEmail(String userId, String newEmail) {
        // Use updateFieldInDatabase with field index 3 (email)
        return true;
    }

    protected boolean editPassword(String userId, String newPassword) {
        // Use updateFieldInDatabase with field index 2 (password)
        return true;
    }

    protected boolean editAvatar(String userId, String newAvatar) {
        // Use updateFieldInDatabase with field index 7 (avatar)
        return true;
    }

    protected boolean logout() {
        // Implementation for logging out.
        return true;
    }
}
