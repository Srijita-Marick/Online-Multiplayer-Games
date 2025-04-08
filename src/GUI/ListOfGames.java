package GUI;

import GUI.Games.GameScene;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ListOfGames {
    // Store Class references in a HashMap to allow fast lookups by class name
    public static Map<String, Class<? extends GameScene>> gameClassesMap = new HashMap<>();

    public ListOfGames() {
        // Define game class names
        String[] gameClassNames = {
                "ConnectFour",
                "TicTacToe",
                "Chess"
                // Add your game classes here
        };

        // Populate the map with class references
        for (String className : gameClassNames) {
            className = "GUI.Games." + className;
            try {
                // Get Class reference
                Class<?> clazz = Class.forName(className);
                // Add it to the map with the class name as the key
                gameClassesMap.put(clazz.getSimpleName(), (Class<? extends GameScene>) clazz);
                System.out.println("Loaded game class: " + className);
            }
            catch (Exception e) {
                System.err.println("Could not load game class: " + className);
                e.printStackTrace();
            }
        }
    }

    public static GameScene createGame(String gameName, Window window) {
        // Look for the game class in the map using the game name
        Class<? extends GameScene> gameClass = ListOfGames.gameClassesMap.get(gameName);
        if (gameClass != null) {
            try {
                // Use reflection to create an instance of the game class with the Window parameter
                return gameClass.getDeclaredConstructor(Window.class).newInstance(window);
            } catch (Exception e) {
                System.err.println("Error creating instance of " + gameName);
                e.printStackTrace();
            }
        } else {
            System.err.println("Game not found: " + gameName);
        }
        return null;  // Return null if no matching game class is found
    }

    public static ArrayList<String> getGameNames() {
        // Return a list of game names
        return new ArrayList<>(gameClassesMap.keySet());
    }
}