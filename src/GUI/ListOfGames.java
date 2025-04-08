package GUI;

import GUI.Games.GameScene;
import match_making.Game;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ListOfGames {
    // Store Class references in a HashMap to allow fast lookups by class name
    public static Map<String, Class<? extends GameScene>> gameClassesMap = new HashMap<>();

    public ListOfGames() {
        // Define game class names

        // Populate the map with class references
        for (Game game : Game.values()) {
            String className = game.toString();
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

    public static GameScene getGame(String gameName) {
        Class<? extends GameScene> gameClass = ListOfGames.gameClassesMap.get(gameName);
        if (gameClass != null) {
            try {
                return gameClass.getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                System.err.println("Error creating instance of " + gameName);
                e.printStackTrace();
            }
        } else {
            System.err.println("Game not found: " + gameName);
        }
        return null;
    }

    public static ArrayList<String> getGameNames() {
        return new ArrayList<>(gameClassesMap.keySet());
    }
}