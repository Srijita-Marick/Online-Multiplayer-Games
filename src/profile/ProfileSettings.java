package profile;

import networking.ProfileDatabaseManager;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProfileSettings {

    protected boolean editBio(String userId, String newBio) {
        int playerID;
        try {
            playerID = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            gui.showError("Invalid user ID");
            return false;
        }

        if (newBio.contains(",")) {
            gui.showError("Bio cannot contain commas.");
            return false;
        }

        if (newBio.length() < 10) {
            gui.showError("Bio must be at least 10 characters long.");
            return false;
        }

        if (newBio.length() > 150) {
            gui.showError("Bio cannot exceed 150 characters.");
            return false;
        }

        String currentBio = ProfileDatabaseManager.getBio(playerID);
        gui.showNotification("Current bio: " + currentBio);

        boolean updateSuccess = updateBioInDatabase(playerID, newBio);
        if (updateSuccess) {
            gui.showNotification("Successfully updated bio: ");
            return true;
        } else {
            gui.showError("Failed to update bio: ");
            return false;
        }
    }

    private boolean updateBioInDatabase(int playerID, String newBio) {
        String filename = "src/networking/database/player_profile_info.csv";
        String tempFilename = "src/networking/database/temp_profile_info.csv";
        boolean playerFound = false;
        List<String> updatedLines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",");
                if (fields.length == ProfileDatabaseManager.TOTAL_VALUES_PROFILE) {
                    if (Integer.valueOf(fields[0]) == playerID) {
                        fields[4] = newBio;
                        playerFound = true;
                    }
                }
                updatedLines.add(String.join(",", fields));
            }
        } catch (IOException e) {
            gui.showError("Error reading database: " + e.getMessage());
            return false;
        }

        if (!playerFound) {
            gui.showError("User not found in database.");
            return false;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tempFilename))) {
            for (String updatedLine : updatedLines) {
                bw.write(updatedLine);
                bw.newLine();
            }
        } catch (IOException e) {
            gui.showError("Error writing to database: " + e.getMessage());
            return false;
        }

        File originalFile = new File(filename);
        File tempFile = new File(tempFilename);
        if (originalFile.delete() && tempFile.renameTo(originalFile)) {
            return true;
        } else {
            gui.showError("Error updating the database file: " + filename);
            return false;
        }
    }

    private GuiHandler gui = new GuiHandler();

    private class GuiHandler {
        public void showError(String message) {
            System.out.println("Error: " + message);
        }

        public void showNotification(String message) {
            System.out.println("Notification: " + message);
        }
    }
}


