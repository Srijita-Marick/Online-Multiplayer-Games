package GUI;

import GUI.Games.Chess;
import GUI.Games.ConnectFour;
import GUI.Games.GameScene;
import GUI.Games.TicTacToe;
import match_making.Game;
import networking.Client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * It appears this class is able to automatically attempt to instantiate a game scene by being given a game name String.
 */
public class ListOfGames {
    /*
    Here is a simpler implementation of what was originally committed in this file.
    The original implementation may be found below, it is commented out.
     */

    /**
     * Creates the proper game scene given a Game enum.
     * @param game the game to create a scene for
     * @return A new instance of a GameScene corresponding to the inputted game.
     */
    public static GameScene createGameScene(Game game, Client client) {
        return switch (game) {
            case Chess -> new Chess(client);
            case ConnectFour -> new ConnectFour(client);
            case TicTacToe -> new TicTacToe(client);
            default -> null;
        };
    }

    /**
     * Creates an ArrayList of game names from the Game enum.
     * <br>
     * This method does not seem to have much utility, so it has been marked as deprecated.
     * @return An ArrayList of the game names.
     */
    @Deprecated
    public static ArrayList<String> getGameNames() {
        ArrayList<String> gameNames = new ArrayList<>();
        for (Game game : Game.values()) {
            gameNames.add(game.name());
        }
        return gameNames;
    }



    /*
    The original implementation of this code seemed a little sketchy and over-complex, and may be found below.
     */

    /*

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

     */
}