package GUI;

import match_making.Game;

public class User {
    private String username;
    private int score;

    public User(String username, int score) {
        this.username = username;
        this.score = score;
        // Simulating score retrieval
    }

    public int getGameScore(String selectedGame) {
        return score; // Placeholder for actual score retrieval
    }

    public String getUsername() {
        return username;
    }
}
