package networking;

import match_making.Game;

import java.io.*;

public class QueueDatabaseManager extends AbstractDatabaseManager{

    public QueueDatabaseManager() {

    }

    public static int[] getAllPlayersInQueue(Game game){
        String filename = queueFileRequired(game);
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) {
            String line = fileReader.readLine();
            if (line != null) {
                String[] playerIDStrings = line.split(",");
                int[] playerIDs = new int[playerIDStrings.length];
                for (int i = 0; i < playerIDStrings.length; i++) {
                    try{
                        playerIDs[i] = Integer.parseInt(playerIDStrings[i]);
                    }catch (NumberFormatException e){
                        throw new RuntimeException(e);
                    }
                }
                fileReader.close();
                return playerIDs;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return new int[0]; // FAILURE
    }

    public static int addPlayerToQueue(int playerID, Game game){
        String filename = queueFileRequired(game);
        int[] currentQueue = getAllPlayersInQueue(game);
        for (int i = 0; i < currentQueue.length; i++) {
            if (currentQueue[i] == playerID) {
                return -1;
            }
        }
        addLineToFile(filename, String.valueOf(playerID));
        return 1;
    }
    public static int removePlayerFromQueue(int playerID, Game game){
        String filename = queueFileRequired(game);
        File inputFile = new File(filename);
        File tempFile = new File("src/networking/database/temp.csv");
        boolean playerFound = false;
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // If it's the correct player, update the field
                if (Integer.parseInt(line) == playerID) {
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

    public static String queueFileRequired(Game game){
        String filename = "src/networking/database/game_queues/chess_queue.csv";
        switch (game) {
            case Chess: filename = "src/networking/database/game_queues/chess_queue.csv"; break;
            case ConnectFour: filename = "src/networking/database/game_queues/connect_four_queue.csv"; break;
            case TicTacToe: filename = "src/networking/database/game_queues/tic_tac_toe_queue.csv"; break;
        }
        return filename;
    }

}
