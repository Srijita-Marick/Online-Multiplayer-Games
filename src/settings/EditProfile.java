package settings;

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