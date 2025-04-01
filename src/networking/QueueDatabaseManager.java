package networking;

import match_making.Game;

import java.io.*;
import java.util.ArrayList;

public class QueueDatabaseManager extends AbstractDatabaseManager{

    public QueueDatabaseManager() {

    }

    public static int[] getAllPlayersInQueue(Game game){
        ArrayList<Integer> playerIDsArrayList = new ArrayList<Integer>();
        String filename = queueFileRequired(game);
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_QUEUE) {
                    playerIDsArrayList.add(Integer.valueOf(values[0]));
                }
            }
            fileReader.close();
            if (!playerIDsArrayList.isEmpty()) {
                int[] playerIDs = new int[playerIDsArrayList.size()];
                for (int i = 0; i < playerIDsArrayList.size(); i++) {
                    playerIDs[i] = playerIDsArrayList.get(i);
                }
                return playerIDs;
            }
            return new int[0];
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static int addPlayerToQueue(int playerID, Game game){
        String filename = queueFileRequired(game);
        int[] currentQueue = getAllPlayersInQueue(game);
        for (int i = 0; i < currentQueue.length; i++) {
            if (currentQueue[i] == playerID) {
                return -1;
            }
        }
        addLineToFile(filename, String.format("%d,0",playerID));
        return 1;
    }
    public static int removePlayerFromQueue(int playerID, Game game){
        String filename = queueFileRequired(game);
        File inputFile = new File(filename);
        File tempFile = new File("src/networking/database/game_queues/temp.csv");
        boolean playerFound = false;
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");
                // If it's the correct player, update the field
                if (Integer.parseInt(values[0]) == playerID) {
                    playerFound = true;
                }else {
                    writer.write(String.join(",",line));
                    writer.newLine();
                }
            }
            reader.close();
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if (!playerFound) {
            return -1;
        }
        if (inputFile.delete() && tempFile.renameTo(inputFile)) {
            System.out.println("File updated successfully.");
        } else {
            System.out.println("Error updating file.");
        }
        return 1;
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

    public static String[] getAllMatchesInLobby(Game game){
        ArrayList<String> matchIDsArrayList = new ArrayList<String>();
        String filename = lobbyFileRequired(game);
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                matchIDsArrayList.add(line);
            }
            fileReader.close();
            if (!matchIDsArrayList.isEmpty()) {
                String[] matchIDs = new String[matchIDsArrayList.size()];
                for (int i = 0; i < matchIDsArrayList.size(); i++) {
                    matchIDs[i] = matchIDsArrayList.get(i);
                }
                return matchIDs;
            }
            return new String[0];
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }



    public static int addMatchToLobby(String matchID, Game game){
        String filename = lobbyFileRequired(game);
        String[] currentQueue = getAllMatchesInLobby(game);
        for (int i = 0; i < currentQueue.length; i++) {
            if (currentQueue[i].equals(matchID)) {
                return -1;
            }
        }
        addLineToFile(filename, matchID);
        return 1;
    }
    public static int removeMatchFromLobby(String matchID, Game game){
        String filename = lobbyFileRequired(game);
        File inputFile = new File(filename);
        File tempFile = new File("src/networking/database/lobby_matches/temp.csv");
        boolean matchFound = false;
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // If it's the correct player, update the field
                if (line.equals(matchID)) {
                    matchFound = true;
                }else {
                    writer.write(line);
                    writer.newLine();
                }
            }
            reader.close();
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if (!matchFound) {
            return -1;
        }
        if (inputFile.delete() && tempFile.renameTo(inputFile)) {
            System.out.println("File updated successfully.");
        } else {
            System.out.println("Error updating file.");
        }
        return 1;
    }

    public static void clearLobby(Game game){
        String filename = lobbyFileRequired(game);
        File fileToClear = new File(filename);
        File newFile = new File("src/networking/database/lobby_matches/temp.csv");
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
    public static String lobbyFileRequired(Game game){
        String filename = "src/networking/database/lobby_matches/chess_host_ids.csv";
        switch (game) {
            case Chess: filename = "src/networking/database/lobby_matches/chess_host_ids.csv"; break;
            case ConnectFour: filename = "src/networking/database/lobby_matches/connect_four_host_ids.csv"; break;
            case TicTacToe: filename = "src/networking/database/lobby_matches/tic_tac_toe_host_ids.csv"; break;
        }
        return filename;
    }

}
