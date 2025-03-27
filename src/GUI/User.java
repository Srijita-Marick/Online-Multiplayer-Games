package GUI;

import java.util.HashMap;

public class User {
    private String username;
    private HashMap<String, Integer> scores;

    public User(String username) {
        this.username = username;
        // Simulating score retrieval
    }

    public String getGameScore(String selectedGame) {
        return "10000"; // Placeholder for actual score retrieval
    }

    public String getUsername() {
        return username;
    }
}
