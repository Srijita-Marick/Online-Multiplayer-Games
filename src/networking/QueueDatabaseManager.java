package networking;

import match_making.Game;

import java.io.*;
import java.util.ArrayList;

public class QueueDatabaseManager extends AbstractDatabaseManager{

    public QueueDatabaseManager() {

    }

    public static int[] getAllPlayersInQueue(Game game){
        String[] playerStrings = getAllOfOneValueTypeFromFile(queueFileRequired(game),0, TOTAL_VALUES_QUEUE);
        if (playerStrings.length > 0) {
            int[] playerIDs = new int[playerStrings.length];
            for (int i = 0; i < playerStrings.length; i++) {
                playerIDs[i] = Integer.parseInt(playerStrings[i]);
            }
            return playerIDs;
        }
        return new int[0];
    }


    public static int addPlayerToQueue(int playerID, Game game){
        String filename = queueFileRequired(game);
        int[] currentQueue = getAllPlayersInQueue(game);
        for (int i = 0; i < currentQueue.length; i++) {
            if (currentQueue[i] == playerID) {
                return -1;
            }
        }
        addLineToFile(filename, String.format("%d~0",playerID));
        return 1;
    }
    public static void removePlayerFromQueue(int playerID, Game game){
        String filename = queueFileRequired(game);
        removePlayerFromFile(filename, playerID);
    }

    public static void clearQueue(Game game){
        String filename = queueFileRequired(game);
        File fileToClear = new File(filename);
        File newFile = new File("src/networking/database/game_queues/temp.csv");
        try {
            newFile.createNewFile();
            if(fileToClear.delete() && newFile.renameTo(fileToClear)) {
                System.out.println("File cleared.");
            }
            else{
                System.out.println("Error clearing file.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static int getPlayerMatchmakingAttempts(int playerID, Game game){
        String filename = queueFileRequired(game);
        String[] values = readDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_QUEUE);
        try{
            return Integer.parseInt(values[1]);
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }
    }

    public static int setPlayerMatchmakingAttempts(int playerID, Game game, int attempts){
        String filename = queueFileRequired(game);
        return writeValueToDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_QUEUE,String.valueOf(attempts),1);
    }


    public static int addPlayerMatchmakingAttempt(int playerID, Game game){
        String filename = queueFileRequired(game);
        int attempts = getPlayerMatchmakingAttempts(playerID, game);
        attempts++;
        return setPlayerMatchmakingAttempts(playerID, game, attempts);
    }



    public static int[] getAllHostIDs(Game game){
        ArrayList<String> matchIDsArrayList = new ArrayList<String>();
        String filename = hostIDFileRequired(game);
        String[] hostIDStrings = getAllOfOneValueTypeFromFile(filename,0,TOTAL_VALUES_HOST_IDS);
        if (hostIDStrings.length > 0) {
            int[] hostIDs = new int[hostIDStrings.length];
            for (int i = 0; i < hostIDStrings.length; i++) {
                hostIDs[i] = Integer.parseInt(hostIDStrings[i]);
            }
            return hostIDs;
        }
        return new int[0];
    }


    public static int addHostID(int hostID, Game game){
        String filename = hostIDFileRequired(game);
        int[] currentQueue = getAllHostIDs(game);
        for (int i = 0; i < currentQueue.length; i++) {
            if (currentQueue[i] == hostID) {
                return -1;
            }
        }
        addLineToFile(filename, String.valueOf(hostID));
        return 1;
    }
    public static void removeHostID(int hostID, Game game){
        String filename = hostIDFileRequired(game);
        removePlayerFromFile(filename,hostID);
    }

    public static void clearAllHostIDs(Game game){
        String filename = hostIDFileRequired(game);
        File fileToClear = new File(filename);
        File newFile = new File("src/networking/database/host_ids/temp.csv");
        try {
            newFile.createNewFile();
            if(fileToClear.delete() && newFile.renameTo(fileToClear)) {
                System.out.println("File cleared.");
            }
            else{
                System.out.println("Error clearing file.");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static String queueFileRequired(Game game){
        String filename = "src/networking/database/game_queues/chess_queue.csv";
        switch (game) {
            case Chess: filename = "src/networking/database/game_queues/chess_queue.csv"; break;
            case ConnectFour: filename = "src/networking/database/game_queues/connect_four_queue.csv"; break;
            case TicTacToe: filename = "src/networking/database/game_queues/tic_tac_toe_queue.csv"; break;
        }
        return filename;
    }
    public static String hostIDFileRequired(Game game){
        String filename = "src/networking/database/lobby_matches/chess_host_ids.csv";
        switch (game) {
            case Chess: filename = "src/networking/database/lobby_matches/chess_host_ids.csv"; break;
            case ConnectFour: filename = "src/networking/database/lobby_matches/connect_four_host_ids.csv"; break;
            case TicTacToe: filename = "src/networking/database/lobby_matches/tic_tac_toe_host_ids.csv"; break;
        }
        return filename;
    }

}
