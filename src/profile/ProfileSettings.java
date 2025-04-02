package profile;

import networking.ProfileDatabaseManager;
import profile.EmailManager;
import profile.PasswordManager;
import java.io.*;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class ProfileSettings {

    private final String PROFILE_FILE = "src/networking/database/player_profile_info.csv";
    private final String TEMP_FILE = "src/networking/database/temp_profile_info.csv";

    private final Scanner scanner = new Scanner(System.in);

    private boolean updateFieldInDatabase(int playerID, int fieldIndex, String newValue) {
        boolean playerFound = false;
        List<String> updatedLines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(PROFILE_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",");
                // Ensure CSV record is complete
                if (fields.length < ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    fields = Arrays.copyOf(fields, ProfileDatabaseManager.TOTAL_VALUES_PROFILE);
                    for (int i = 0; i < fields.length; i++) {
                        if (fields[i] == null) {
                            fields[i] = "null";
                        }
                    }
                }
                if (fields.length == ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    if (Integer.parseInt(fields[0]) == playerID) {
                        fields[fieldIndex] = newValue;
                        playerFound = true;
                    }
                }
                updatedLines.add(String.join(",", fields));
            }
        } catch (IOException e) {
            System.out.println("Error reading the profile file: " + e.getMessage());
            return false;
        }

        if (!playerFound) {
            System.out.println("User not found in the database.");
            return false;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TEMP_FILE))) {
            for (String updatedLine : updatedLines) {
                bw.write(updatedLine);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing to temporary file: " + e.getMessage());
            return false;
        }

        File originalFile = new File(PROFILE_FILE);
        File tempFile = new File(TEMP_FILE);
        if (originalFile.delete() && tempFile.renameTo(originalFile)) {
            return true;
        } else {
            System.out.println("Error updating the database file.");
            return false;
        }
    }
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
            System.out.println("Error reading username for uniqueness check: " + e.getMessage());
            return false;
        }
        return true;
    }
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
            System.out.println("Error reading email for uniqueness check: " + e.getMessage());
            return false;
        }
        return true;
    }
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
            System.out.println("Error reading file for deletion: " + e.getMessage());
            return false;
        }

        if (!playerFound) {
            System.out.println("User not found.");
            return false;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TEMP_FILE))) {
            for (String updatedLine : updatedLines) {
                bw.write(updatedLine);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing temporary file during deletion: " + e.getMessage());
            return false;
        }

        File originalFile = new File(PROFILE_FILE);
        File tempFile = new File(TEMP_FILE);
        if (originalFile.delete() && tempFile.renameTo(originalFile)) {
            return true;
        } else {
            System.out.println("Error finalizing profile deletion.");
            return false;
        }
    }

    // Edit Bio: Rejects '-' characters and requires bio length between 10 and 120.
    public boolean editBio(String userId) {
        int playerID;
        try {
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid user ID.");
            return false;
        }

        System.out.println("Enter your new bio:");
        String newBio = scanner.nextLine().trim();

        if (newBio.contains("-")) {
            System.out.println("Bio cannot contain '-' characters.");
            return false;
        }
        if (newBio.length() < 10 || newBio.length() > 120) {
            System.out.println("Bio must be between 10 and 120 characters.");
            return false;
        }

        String currentBio = ProfileDatabaseManager.getBio(playerID);
        System.out.println("Current Bio: " + currentBio);

        if (updateFieldInDatabase(playerID, 4, newBio)) {
            System.out.println("Bio updated successfully.");
            return true;
        } else {
            System.out.println("Failed to update bio.");
            return false;
        }
    }

    // Edit Username: Disallows dashes, requires alphanumeric only, unique, and 3–20 characters.
    public boolean editUsername(String userId) {
        int playerID;
        try {
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid user ID.");
            return false;
        }

        System.out.println("Enter your new username:");
        String newUserName = scanner.nextLine().trim();

        if (newUserName.contains("-")) {
            System.out.println("Username cannot contain '-' characters.");
            return false;
        }
        if (newUserName.length() < 3 || newUserName.length() > 20) {
            System.out.println("Username must be between 3 and 20 characters.");
            return false;
        }
        if (!newUserName.matches("^[a-zA-Z0-9]+$")) {
            System.out.println("Username can only contain letters and numbers.");
            return false;
        }
        if (!isUsernameUnique(playerID, newUserName)) {
            System.out.println("Username is already taken.");
            return false;
        }

        if (updateFieldInDatabase(playerID, 1, newUserName)) {
            System.out.println("Username updated successfully.");
            return true;
        } else {
            System.out.println("Failed to update username.");
            return false;
        }
    }

    // Edit Email: Checks format, uniqueness, sends 2FA code via EmailManager, then updates email.
    public boolean editEmail(String userId) {
        int playerID;
        try {
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid user ID.");
            return false;
        }

        System.out.println("Enter your new email:");
        String newEmail = scanner.nextLine().trim();

        if (newEmail == null || !EmailManager.validateEmail(newEmail)) {
            System.out.println("Invalid email format.");
            return false;
        }
        if (!isEmailUnique(playerID, newEmail)) {
            System.out.println("Email is already taken.");
            return false;
        }

        // Generate a verification code and send it via EmailManager
        String verificationCode = generateVerificationCode();
        EmailManager.sendEmail(newEmail, "Email Verification", "Your verification code is: " + verificationCode);
        System.out.println("A verification code has been sent to your new email. Please enter the code:");
        String enteredCode = scanner.nextLine().trim();

        if (!verificationCode.equals(enteredCode)) {
            System.out.println("Verification code does not match.");
            return false;
        }

        if (updateFieldInDatabase(playerID, 3, newEmail)) {
            System.out.println("Email updated successfully.");
            return true;
        } else {
            System.out.println("Failed to update email.");
            return false;
        }
    }

    // Edit Password: Prompts for current password, verifies using PasswordManager, then updates to new password.
    public boolean editPassword(String userId) {
        int playerID;
        try {
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid user ID.");
            return false;
        }

        String storedHashedPassword;
        String storedSalt;
        try {
            storedHashedPassword = ProfileDatabaseManager.getPlayerPass(playerID);
            storedSalt = ProfileDatabaseManager.getPlayerSalt(playerID); // Ensure getter is implemented
        } catch (Exception e) {
            System.out.println("Error retrieving stored password or salt: " + e.getMessage());
            return false;
        }

        System.out.println("Enter current password:");
        String currentPassword = scanner.nextLine().trim();

        if (!PasswordManager.verifyPassword(storedHashedPassword, currentPassword, storedSalt)) {
            System.out.println("Current password is incorrect.");
            return false;
        }

        System.out.println("Enter new password:");
        String newPassword = scanner.nextLine().trim();
        System.out.println("Retype new password:");
        String retypeNewPassword = scanner.nextLine().trim();

        if (!newPassword.equals(retypeNewPassword)) {
            System.out.println("New passwords do not match.");
            return false;
        }
        if (!PasswordManager.checkPasswordStrength(newPassword)) {
            System.out.println("New password does not meet security requirements.");
            return false;
        }

        String newSalt = PasswordManager.createSalt();
        String newHashedPassword = PasswordManager.hashPassword(newPassword, newSalt);

        boolean passUpdated = updateFieldInDatabase(playerID, 2, newHashedPassword);
        boolean saltUpdated = updateFieldInDatabase(playerID, 5, newSalt);

        if (passUpdated && saltUpdated) {
            System.out.println("Password updated successfully.");
            return true;
        } else {
            System.out.println("Failed to update password.");
            return false;
        }
    }

    // Delete Profile: Verifies password then deletes the profile record, logging out afterward.
    public boolean deleteProfile(String userId) {
        int playerID;
        try {
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid user ID.");
            return false;
        }

        String storedPassword;
        try {
            storedPassword = ProfileDatabaseManager.getPlayerPass(playerID);
        } catch (Exception e) {
            System.out.println("Error retrieving stored password: " + e.getMessage());
            return false;
        }

        System.out.println("Enter current password to confirm deletion:");
        String currentPassword = scanner.nextLine().trim();
        if (!currentPassword.equals(storedPassword)) {
            System.out.println("Incorrect password.");
            return false;
        }

        if (deleteProfileRecord(playerID)) {
            System.out.println("Profile deleted successfully.");
            logout(); // Log out after deletion
            return true;
        } else {
            System.out.println("Failed to delete profile.");
            return false;
        }
    }

    // Edit Avatar: Prompts user to select a new avatar (from 1 to 5) and updates the CSV accordingly.
    public boolean editAvatar(String userId) {
        int playerID;
        try {
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid user ID.");
            return false;
        }

        int currentAvatar = ProfileDatabaseManager.getAvatar(playerID);
        System.out.println("Current Avatar: " + currentAvatar);
        System.out.println("Select a new avatar (enter a number between 1 and 5):");
        String input = scanner.nextLine().trim();
        int newAvatar;
        try {
            newAvatar = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return false;
        }
        if (newAvatar < 1 || newAvatar > 5) {
            System.out.println("Avatar must be between 1 and 5.");
            return false;
        }

        ProfileDatabaseManager.setAvatar(playerID, newAvatar);
        System.out.println("Avatar updated successfully.");
        return true;
    }

    // Logout: Confirms logout and simulates closing any open connections.
    public boolean logout() {
        System.out.println("Are you sure you want to log out? (yes/no)");
        String response = scanner.nextLine().trim().toLowerCase();
        if (response.equals("yes") || response.equals("y")) {
            System.out.println("Logging out and closing connection...");
            // Confirm with networking
            return true;
        } else {
            System.out.println("Logout cancelled.");
            return false;
        }
    }

    // Generates a 6-digit verification code.
    private String generateVerificationCode() {
        Random random = new Random();
        return String.format("%06d", random.nextInt(1000000));
    }
}
