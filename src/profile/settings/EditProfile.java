package profile.settings;

protected boolean editUsername(String userId, String newUsername) {
    // Step 1: Validate the new username
    if (newUsername.length() < 3 || newUsername.length() > 20) {
        gui.showError("Username must be between 3 and 20 characters");
        return false;
    }
    if (newUsername.matches(".*[^a-zA-Z0-9].*")) {  // Only allow alphanumeric characters
        gui.showError("Username can only contain letters and numbers");
        return false;
    }
    if (checkUsernameExists(newUsername)) {  // Check if username is already taken
        gui.showError("Username is already taken");
        return false;
    }

    // Step 2: Read and update user data in CSV
    boolean userFound = false;
    List<String> updatedLines = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader("users.csv"))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] fields = line.split(",");
            if (fields[0].equals(userId)) {  // Match user_id (first column)
                fields[1] = newUsername;     // Update username (second column)
                userFound = true;
            }
            updatedLines.add(String.join(",", fields));
        }
    } catch (IOException e) {
        gui.showError("Error reading user data: " + e.getMessage());
        return false;
    }

    if (!userFound) {
        gui.showError("User not found");
        return false;
    }

    // Step 3: Write updated data back to CSV
    try (BufferedWriter bw = new BufferedWriter(new FileWriter("users.csv"))) {
        for (String line : updatedLines) {
            bw.write(line);
            bw.newLine();
        }
    } catch (IOException e) {
        gui.showError("Error saving user data: " + e.getMessage());
        return false;
    }

    // Step 4: Notify success
    gui.showNotification("Successfully changed username to " + newUsername);
    return true;
}

// Helper method to check if username already exists
private boolean checkUsernameExists(String newUsername) {
    try (BufferedReader br = new BufferedReader(new FileReader("users.csv"))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] fields = line.split(",");
            if (fields[1].equals(newUsername)) {  // Username is in second column
                return true;
            }
        }
    } catch (IOException e) {
        gui.showError("Error checking username: " + e.getMessage());
    }
    return false;
}


protected boolean editBio(String userId, String newBio) {
    // Step 1: Validate the new bio
    if (newBio.length() > 150) {  // Example max length for bio
        gui.showError("Bio cannot exceed 150 characters");
        return false;
    }

    // Step 2: Read and update user data in CSV
    boolean userFound = false;
    List<String> updatedLines = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader("users.csv"))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] fields = line.split(",");
            if (fields[0].equals(userId)) {  // Match user_id (first column)
                fields[2] = newBio;          // Update bio (assuming third column)
                userFound = true;
            }
            updatedLines.add(String.join(",", fields));
        }
    } catch (IOException e) {
        gui.showError("Error reading user data: " + e.getMessage());
        return false;
    }

    if (!userFound) {
        gui.showError("User not found");
        return false;
    }

    // Step 3: Write updated data back to CSV
    try (BufferedWriter bw = new BufferedWriter(new FileWriter("users.csv"))) {
        for (String line : updatedLines) {
            bw.write(line);
            bw.newLine();
        }
    } catch (IOException e) {
        gui.showError("Error saving user data: " + e.getMessage());
        return false;
    }

    // Step 4: Notify success
    gui.showNotification("Successfully updated bio");
    return true;
}

// Helper method to get the current bio for display (called separately by GUI)
protected String getCurrentBio(String userId) {
    try (BufferedReader br = new BufferedReader(new FileReader("users.csv"))) {
        String line;
        while ((line = br.readLine()) != null) {
            String[] fields = line.split(",");
            if (fields[0].equals(userId)) {  // Match user_id
                return fields[2];            // Return bio (third column)
            }
        }
    } catch (IOException e) {
        gui.showError("Error loading bio: " + e.getMessage());
    }
    return "";  // Return empty string if not found or error occurs
}

protected boolean logOut(String userId, Socket socket) {
    // Step 1: Validate socket and user
    if (socket == null || socket.isClosed()) {
        gui.showError("No active connection to log out from");
        return false;
    }

    // Step 2: Close the socket connection
    try {
        socket.close();  // Closes the socket, ending the server connection
        gui.showNotification("Successfully logged out");
    } catch (IOException e) {
        gui.showError("Error closing connection: " + e.getMessage());
        return false;
    }

    // Step 3: Exit the program
    System.exit(0);  // Terminates the client application
    return true;     // Note: This line is unreachable due to System.exit
}

protected boolean editEmail(String userId, String currentPassword, String newEmail) {
    try {
        // Step 1: Verify current password with retry loop and read CSV
        String storedHashedPassword = null;
        List<String> updatedLines = new ArrayList<>();
        boolean userFound = false;
        BufferedReader br = new BufferedReader(new FileReader("users.csv"));
        String line;
        while ((line = br.readLine()) != null) {
            String[] fields = line.split(",");
            if (fields[0].equals(userId)) {  // Match user_id (first column)
                storedHashedPassword = fields[4];  // Hashed password (fifth column)
                userFound = true;
                // Retry loop for password verification
                String passwordAttempt = currentPassword;
                int attempts = 0;
                while (attempts < 3 && !BCrypt.checkpw(passwordAttempt, storedHashedPassword)) {
                    attempts++;
                    gui.showError("Incorrect password. Try again (" + (3 - attempts) + " attempts left)");
                    passwordAttempt = gui.getCurrentPassword();  // Hypothetical GUI method to get new input
                    if (passwordAttempt == null) {  // User canceled or no input
                        gui.showError("Password entry canceled");
                        br.close();
                        return false;
                    }
                }
                if (attempts >= 3) {
                    gui.showError("Too many incorrect attempts");
                    br.close();
                    return false;
                }
                // Step 2: Validate new email
                if (newEmail == null || !newEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                    gui.showError("Invalid email format");
                    br.close();
                    return false;
                }
                // Step 3: Update email in fields
                fields[3] = newEmail;  // Update email (fourth column)
            }
            updatedLines.add(String.join(",", fields));
        }
        br.close();

        if (!userFound) {
            gui.showError("User not found");
            return false;
        }

        // Step 4: Write updated data back to CSV
        BufferedWriter bw = new BufferedWriter(new FileWriter("users.csv"));
        for (String updatedLine : updatedLines) {
            bw.write(updatedLine);
            bw.newLine();
        }
        bw.close();

        // Step 5: Notify success
        gui.showNotification("Successfully updated email");
        return true;

    } catch (IOException e) {
        gui.showError("Error processing user data: " + e.getMessage());
        return false;
    }
}

protected boolean deleteProfile(String userId, String currentPassword) {
    try {
        // Step 1: Verify password and read CSV
        String storedHashedPassword = null;
        List<String> updatedLines = new ArrayList<>();
        boolean userFound = false;
        BufferedReader br = new BufferedReader(new FileReader("users.csv"));
        String line;
        while ((line = br.readLine()) != null) {
            String[] fields = line.split(",");
            if (fields[0].equals(userId)) {  // Match user_id (first column)
                storedHashedPassword = fields[4];  // Hashed password (fifth column)
                userFound = true;
                // Verify password (no retry loop here—GUI handles it)
                if (!BCrypt.checkpw(currentPassword, storedHashedPassword)) {
                    gui.showError("Incorrect password");
                    br.close();
                    return false;
                }
                // Skip adding this user's line to updatedLines (effectively deletes it)
                continue;
            }
            updatedLines.add(line);  // Keep other users' data
        }
        br.close();

        if (!userFound) {
            gui.showError("User not found");
            return false;
        }

        // Step 2: Write updated CSV without the user's data
        BufferedWriter bw = new BufferedWriter(new FileWriter("users.csv"));
        for (String updatedLine : updatedLines) {
            bw.write(updatedLine);
            bw.newLine();
        }
        bw.close();

        // Step 3: Notify success
        gui.showNotification("Profile successfully deleted");
        return true;

    } catch (IOException e) {
        gui.showError("Error processing profile deletion: " + e.getMessage());
        return false;
    }
}

}
