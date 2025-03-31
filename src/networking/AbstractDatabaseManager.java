package networking;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;

public abstract class AbstractDatabaseManager extends AbstractNetworkManager{

    public static final int TOTAL_VALUES_PROFILE = 8;
    public static final int TOTAL_VALUES_PLAYER_GAME_STATS = 13;
    public static final int TOTAL_VALUES_PLAYER_MATCH_HISTORY = 4;
    public static final int TOTAL_VALUES_MATCH_HISTORY = 8;
    public static final int MATCH_ID_LENGTH = 13; // Size TBD, we can immediately rule out any calls with an incorrect size.
    public static final int PLAYER_ID_LENGTH = 9; // Size TBD
    public static final int TOTAL_VALUES_BLOCK_HISTORY = 3;
    public static final int TOTAL_VALUES_FRIEND_REQUESTS = 2;

    public static String[] readDatabaseFileForPlayerID(String filename, int playerID, int total_values_const) {
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == total_values_const && Integer.valueOf(values[0]) == playerID) {
                    fileReader.close();
                    return values;
                }
            }
            fileReader.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return new String[0]; // FAILURE
    }

    public static int writeValueToDatabaseFileForPlayerID(String filename, int playerID, int total_values_const, String value, int index_of_value) {
        if (index_of_value > 0) {
            File inputFile = new File(filename);
            File tempFile = new File("src/networking/database/temp.csv");
            boolean playerFound = false;
            try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                 BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] values = line.split(",");

                    // If it's the correct player, update the field
                    if (values.length == total_values_const && Integer.valueOf(values[0]) == playerID) {
                        values[index_of_value] = value;
                        playerFound = true;
                    }
                    writer.write(String.join(",", values));
                    writer.newLine();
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
        }
        return 1;
    }

    public static int writeValueToDatabaseFileForMatchID(String filename, String matchID, int total_values_const, String value, int index_of_value) {
        if (index_of_value > 0) {
            File inputFile = new File(filename);
            File tempFile = new File("src/networking/database/temp.csv");
            boolean playerFound = false;
            try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
                 BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] values = line.split(",");

                    // If it's the correct match, update the field
                    if (values.length == total_values_const && values[0].equals(matchID)) {
                        values[index_of_value] = value;
                        playerFound = true;
                    }
                    writer.write(String.join(",", values));
                    writer.newLine();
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
        }
        return 1;
    }

    // ONLY FOR IN CLASS METHODS
    public static void addLineToFile(String filename, String newLine) {
        File inputFile = new File(filename);
        File tempFile = new File("src/networking/database/temp.csv");
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
            writer.write(newLine);
            reader.close();
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if (inputFile.delete() && tempFile.renameTo(inputFile)) {
            System.out.println("File updated successfully.");
        } else {
            System.out.println("Error updating file.");
        }
    }

    public static boolean playerExists(int playerID) {
        String fileProfile = "src/networking/database/player_profile_info.csv";
        String fileStats = "src/networking/database/player_game_stats.csv";
        String fileMatchHistory = "src/networking/database/player_match_history.csv";
        if (readDatabaseFileForPlayerID(fileProfile, playerID, TOTAL_VALUES_PROFILE).length > 0 && readDatabaseFileForPlayerID(fileStats, playerID, TOTAL_VALUES_PLAYER_GAME_STATS).length > 0 && readDatabaseFileForPlayerID(fileMatchHistory, playerID, TOTAL_VALUES_PLAYER_MATCH_HISTORY).length > 0) {
            return true;
        }
        return false;
    }

    /*
    FUNCTIONS FOR PROFILE AND AUTHENTICATION
     */

    // CALL THIS FUNCTION FOR ACCOUNT CREATION BEFORE CHANGING THE INFO FOR PROFILE
    //public static int createNewProfile2(int playerID) {
    //    String filename = "src/networking/database/player_profile_info.csv";
    //    File inputFile = new File("src/networking/database/player_profile_info.csv");
    //    File tempFile = new File("src/networking/database/temp_profile.csv");
    //    try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) { // Read the file
    //        String line;
    //        while ((line = fileReader.readLine()) != null) {
    //            String[] values = line.split(","); // Split the string by comma
    //            if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
    //                return -1;
    //            }
    //        }
    //    } catch (IOException e) {
    //        throw new RuntimeException(e);
    //    }
//        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile, true))) { // Append mode
//            String[] newValues = new String[TOTAL_VALUES_PROFILE];
//            Arrays.fill(newValues, "");
//            newValues[0] = String.valueOf(playerID);
//
//            writer.write(String.join(",", newValues));
//            writer.newLine();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        if (inputFile.delete() && tempFile.renameTo(inputFile)) {
//            System.out.println("File updated successfully.");
//        } else {
//            System.out.println("Error updating file.");
//        }
//        return 1;
//    }

    public static int createNewProfile(int playerID) {
        if (playerExists(playerID)) {
            return -1;
        }
        String blockHistoryFile = "src/networking/database/block_history.csv";
        addLineToFile(blockHistoryFile, String.format("%d,null,null", playerID));

        String friendRequestsFile = "src/networking/database/friend_requests.csv";
        addLineToFile(friendRequestsFile, String.format("%d,null",playerID));

        String playerGameStatsFile = "src/networking/database/player_game_stats.csv";
        addLineToFile(playerGameStatsFile, String.format("%d,1000,0,0,0,1000,0,0,0,1000,0,0,0",playerID));

        String playerMatchHistoryFile = "src/networking/database/player_match_history.csv";
        addLineToFile(playerMatchHistoryFile, String.format("%d,null,null,null",playerID));

        String playerProfileInfoFile = "src/networking/database/player_profile_info.csv";
        addLineToFile(playerProfileInfoFile, String.format("%d,null,null,null,null,null,null,-1",playerID));

        return 1;
    }

    public static int[] getAllPlayerIDs() {
        ArrayList<Integer> playerIDsArrayList = new ArrayList<Integer>();
        try (BufferedReader fileReader = new BufferedReader(new FileReader("src/networking/database/player_profile_info.csv"))) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PROFILE) {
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

    public static int deletePlayerProfile(int playerID) {
        return -1;
    }

    public static int backupDatabase(){
        return -1;
    }

    public static int clearDatabase(){
        return -1;
    }

    public static int backupAndClearDatabase() {
        return -1;
    }

    public static int restoreDatabaseAndOverrideCurrent(){
        return -1;
    }

}
