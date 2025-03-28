package networking;

import match_making.Game;
import match_making.Match;
import match_making.Player;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DatabaseManager extends AbstractNetworkManager {
    // This is DatabaseManager Class
    public static final int TOTAL_VALUES_PROFILE = 8;
    public static final int TOTAL_VALUES_PLAYER_GAME_STATS = 13;
    public static final int TOTAL_VALUES_PLAYER_MATCH_HISTORY = 4;
    public static final int TOTAL_VALUES_MATCH_HISTORY = 8;
    public static final int MATCH_ID_LENGTH = 13; // Size TBD but we can immediately rule out any calls with an incorrect size.
    public static final int PLAYER_ID_LENGTH = 9; // Size TBD
    public static final int TOTAL_VALUES_BLOCK_HISTORY = 3;
    public static final int TOTAL_VALUES_FRIEND_REQUESTS = 2;



    public DatabaseManager() { // Constructor
        super();
    }

    public Player[] getPlayersInQueue() {
        // READ FROM DATABASE FOR ALL PLAYER IDs CURRENTLY QUEUED
        return null;
    }

    public static String[] readDatabaseFileForPlayerID(String filename, int playerID, int total_values_const) {
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == total_values_const && Integer.valueOf(values[0]) == playerID) {
                    return values;
                }
            }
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
    public static int addLineToFile(String filename, String newLine) {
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
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if (inputFile.delete() && tempFile.renameTo(inputFile)) {
            System.out.println("File updated successfully.");
        } else {
            System.out.println("Error updating file.");
        }
        return 1;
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
    public static int createNewProfile(int playerID) {
        String filename = "src/networking/database/player_profile_info.csv";
        File inputFile = new File("src/networking/database/player_profile_info.csv");
        File tempFile = new File("src/networking/database/temp_profile.csv");
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) { // Read the file
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    return -1;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile, true))) { // Append mode
            String[] newValues = new String[TOTAL_VALUES_PROFILE];
            Arrays.fill(newValues, "");
            newValues[0] = String.valueOf(playerID);

            writer.write(String.join(",", newValues));
            writer.newLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        if (inputFile.delete() && tempFile.renameTo(inputFile)) {
            System.out.println("File updated successfully.");
        } else {
            System.out.println("Error updating file.");
        }
        return 1;
    }

    public static int createNewProfile2(int playerID) {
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

    public static String getPlayerUsername(int playerID) {
        String filename = "src/networking/database/player_profile_info.csv";
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) { // Read the file
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    return values[1];
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "Username not found";
    }

    public static void setPlayerUsername(int playerID, String username) {
        String filename = "src/networking/database/player_profile_info.csv";
        writeValueToDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_PROFILE, username, 1);
    }

    public static String getPlayerPass(int playerID) throws Exception {
        String filename = "src/networking/database/player_profile_info.csv";
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) { // Read the file
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    return values[2];
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "User not found";
    }

    public static int setPlayerPass(int playerID, String playerPass) {
        String fileName = "src/networking/database/player_profile_info.csv";
        File inputFile = new File("src/networking/database/player_profile_info.csv");
        File tempFile = new File("src/networking/database/temp_profile.csv");
        boolean playerFound = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");

                // If it's the correct player, update the field
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    values[2] = playerPass;
                    playerFound = true;
                }

                // Ensure correct CSV format (fill missing fields)
                if (values.length < TOTAL_VALUES_PROFILE) {
                    values = Arrays.copyOf(values, TOTAL_VALUES_PROFILE);
                    for (int i = 0; i < TOTAL_VALUES_PROFILE; i++) {
                        if (values[i] == null) values[i] = "null";
                    }
                }

                writer.write(String.join(",", values));
                writer.newLine();
            }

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

    public static String getEmail(int playerID) {
        String filename = "src/networking/database/player_profile_info.csv";
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) { // Read the file
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    return values[3];
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "email not found";
    }

    public static int setEmail(int playerID, String email) {
        String filename = "src/networking/database/player_profile_info.csv";
        if (email != null) {
            writeValueToDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_PROFILE, email, 3);
        }
        return -1;
    }

    public static String getBio(int playerID) {
        String filename = "src/networking/database/player_profile_info.csv";
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) { // Read the file
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    return values[4];
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "Bio not found";
    }

    public static int setBio(int playerID, String bio) {
        String filename = "src/networking/database/player_profile_info.csv";
        if (bio == null) {
            writeValueToDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_PROFILE, bio, 4);
        }
        return -1;
    }

    // WE ARE ASSUMING THE PRIVACY LEVEL WILL BE A STRING AS "LOW" "HIGH"... , MESSAGE NETWORKING IF WRONG
    public static String getPrivacyLevel(int playerID) {
        String filename = "src/networking/database/player_profile_info.csv";
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) { // Read the file
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    return values[5];
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return "Privacy level not found";
    }

    public static int setPrivacyLevel(int playerID, String privacyLevel) {
        String filename = "src/networking/database/player_profile_info.csv";
        if (privacyLevel != null) {
            writeValueToDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_PROFILE, privacyLevel, 4);
        }
        return -1;
    }

    // RETURNS A LIST OF PLAYER IDs
    public static int[] getFriendList(int playerID) {
        String filename = "src/networking/database/player_profile_info.csv";
        try (BufferedReader fileReader = new BufferedReader((new FileReader(filename)))) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {

                    String friends_list_concat = values[6];
                    String[] friendListString = friends_list_concat.split("-");

                    if (!(friendListString.length == 1 && friendListString[0] == "null")) {

                        int[] friendList = new int[friendListString.length];

                        for (int i = 0; i < friendListString.length; i++) {
                            try {
                                friendList[i] = Integer.parseInt(friendListString[i]);
                            } catch (NumberFormatException e) {
                                throw new RuntimeException(e);
                            }
                        }
                        return friendList;
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return new int[0];
    }

    public static int setFriendList(int playerID, int[] friendsList) {
        if (friendsList.length > 0) {
            int index_of_value = 6;
            String filename = "src/networking/database/player_profile_info.csv";
            StringBuilder stringOfFriendsList = new StringBuilder(friendsList[0]);
            for (int i = 1; i < friendsList.length; i++) {
                stringOfFriendsList.append("-").append(friendsList[i]);
            }
            return writeValueToDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_PROFILE, stringOfFriendsList.toString(), index_of_value);
        }
        return -1;
    }

//    public static int addFriend(int playerID, int friendID) {
//        String updatedFriends = null;
//        boolean playerFound = false;
//        String filename = "src/networking/database/player_profile_info.csv";
//        try (BufferedReader fileReader = new BufferedReader((new FileReader(filename)))) {
//            String line;
//            while ((line = fileReader.readLine()) != null) {
//                String[] values = line.split(",");
//                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
//                    playerFound = true;
//                    String friendsList = values[6];
//                    String[] friendsListString;
//                    if (friendsList.equals("null") || friendsList.isEmpty()) {
//                        return -1;
//                    } else {
//                        friendsListString = friendsList.split("-");
//                    }
//                    String[] newFriendsList = new String[friendsListString.length + 1];
//                    if (!(friendsListString.length == 1 && friendsListString[0].equals("null"))) {
//                        for (int i = 0; i < friendsListString.length; i++) {
//                            newFriendsList[i] = friendsListString[i];
//                            if (Integer.parseInt(friendsListString[i]) == friendID || Integer.parseInt(friendsListString[i]) == playerID) {
//                                return -1;
//                            }
//                        }
//                    }
//                    newFriendsList[newFriendsList.length - 1] = String.valueOf(friendID);
//                    StringBuilder sb = new StringBuilder();
//                    for (int i = 0; i < newFriendsList.length; i++) {
//                        if (i > 0) {
//                            sb.append("-");  // Add hyphen only between elements
//                        }
//                        sb.append(newFriendsList[i]);
//                    }
//                    updatedFriends = sb.toString();
//                    break;
//                }
//            }
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        if (!playerFound) {
//            return -1;
//        }
//        return writeValueToDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_PROFILE, updatedFriends, 6);
//    }

    public static int addFriend(int playerID, int friendID) {
        int[] currentFriendsList = getFriendList(playerID);
        int[] newFriendsList = new int[currentFriendsList.length + 1];
        if (currentFriendsList.length > 0) {
            for (int i = 0; i < currentFriendsList.length; i++) {
                newFriendsList[i] = currentFriendsList[i];
            }
            newFriendsList[newFriendsList.length - 1] = friendID;
        } else {
            newFriendsList[0] = friendID;
        }
        setFriendList(playerID, newFriendsList);
        return 1;
    }

    public static int removeFriend(int playerID, int friendID) {
        String updatedFriends = null;
        boolean playerFound = false;
        boolean friendFound = false;
//        String filename = "src/networking/database/player_profile_info.csv";
//        try (BufferedReader fileReader = new BufferedReader((new FileReader(filename)))) {
//            String line;
//            while ((line = fileReader.readLine()) != null) {
//                String[] values = line.split(",");
//                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
//                    playerFound = true;
//                    String friendsList = values[6];
//                    String[] friendsListString;
//                    if (friendsList.equals("null") || friendsList.isEmpty()) {
//                        return -1;
//                    } else {
//                        friendsListString = friendsList.split("-");
//                    }
        int[] friendsList = getFriendList(playerID);
        int[] newFriendsList = new int[friendsList.length];
        int newIndex = 0;
        if (friendsList.length > 0) {
            for (int i = 0; i < friendsList.length; i++) {
                if (friendsList[i] == friendID) {
                    friendFound = true;
                    continue;
                }
                newFriendsList[newIndex++] = friendsList[i];
            }
            if (!friendFound) {
                return -1;
            }
            newFriendsList = Arrays.copyOf(newFriendsList, newIndex);
        } else {
            return -1;
        }
//                    StringBuilder sb = new StringBuilder();
//                    for (int i = 0; i < newFriendsList.length; i++) {
//                        if (i > 0) {
//                            sb.append("-");  // Add hyphen only between elements
//                        }
//                        sb.append(newFriendsList[i]);
//                    }
//                    updatedFriends = sb.toString();
//                    break;
//                }
//            }
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        if (!playerFound) {
//            return -1;
//        }
        //return writeValueToDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_PROFILE, updatedFriends, 6);
        setFriendList(playerID, newFriendsList);
        return 1;
    }

    // ASSUMED TO BE AN INT ALIGNING WITH A CERTAIN AVATAR ID BUT MESSAGE NETWORKING IF THIS IS NOT HOW IT SHOULD BE STORED
    public static int getAvatar(int playerID) {
        String filename = "src/networking/database/player_profile_info.csv";
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PROFILE && Integer.valueOf(values[0]) == playerID) {
                    String stringId = values[7];
                    try {
                        int avatarID = Integer.parseInt(stringId);
                        return avatarID;
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    public static void setAvatar(int playerID, int avatarID) {
        String filename = "src/networking/database/player_profile_info.csv";
        writeValueToDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_PROFILE, String.valueOf(avatarID), 7);
    }

    // NAMES ARE A BIT CONFUSING
    // THESE METHODS ARE FOR GETTING A SETTING THE IDS THAT SPECIFIC ID HAS BLOCKED THEM
    public static int[] getHasBlocked(int playerID) {
        String filename = "src/networking/database/block_history.csv";
        String values[] = readDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_BLOCK_HISTORY);
        String has_blocked_list = values[1];
        String[] hasBlockedString = has_blocked_list.split("-");
        if (!(hasBlockedString.length == 1 && hasBlockedString[0] == "null")) {
            int[] hasBlocked = new int[hasBlockedString.length];
            for (int i = 0; i < hasBlockedString.length; i++) {
                try {
                    hasBlocked[i] = Integer.parseInt(hasBlockedString[i]);
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
            }
            return hasBlocked;
        }
        return new int[0];
    }

    public static int setHasBlocked(int playerID, int[] blockedUsers) {
        if (blockedUsers.length > 0) {
            String filename = "src/networking/database/block_history.csv";
            StringBuilder stringOfBlockedList = new StringBuilder(blockedUsers[0]);
            for (int i = 1; i < blockedUsers.length; i++) {
                stringOfBlockedList.append("-").append(blockedUsers[i]);
            }
            return writeValueToDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_PROFILE, stringOfBlockedList.toString(), 1);
        }
        return -1;
    }

    public static int addHasBlocked(int playerID, int blockedID) {
        int[] currentBlockedList = getHasBlocked(playerID);
        int[] newBlockedList = new int[currentBlockedList.length + 1];
        if (currentBlockedList.length > 0) {
            for (int i = 0; i < currentBlockedList.length; i++) {
                newBlockedList[i] = currentBlockedList[i];
            }
            newBlockedList[newBlockedList.length - 1] = blockedID;
        } else {
            newBlockedList[0] = blockedID;
        }
        setFriendList(playerID, newBlockedList);
        return 1;
    }

    public static int removeHasBlocked(int playerID, int blockedID) {
        boolean userFound = false;
        int[] blockedList = getHasBlocked(playerID);
        int[] newBlockedList = new int[blockedList.length];
        int newIndex = 0;
        if (blockedList.length > 0) {
            for (int i = 0; i < blockedList.length; i++) {
                if (blockedList[i] == blockedID) {
                    userFound = true;
                    continue;
                }
                newBlockedList[newIndex++] = blockedList[i];
            }
            if (!userFound) {
                return -1;
            }
            newBlockedList = Arrays.copyOf(newBlockedList, newIndex);
        } else {
            return -1;
        }
        setHasBlocked(playerID, newBlockedList);
        return 1;
    }

    // THESE FUNCTIONS ARE FOR GETTING AND SETTING THE IDS THAT SPECIFIC USER IS BLOCKED BY THEM
    public static int[] getBlockedBy(int playerID){
        String filename = "src/networking/database/block_history.csv";
        String values[] = readDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_BLOCK_HISTORY);
        String blocked_by_list = values[2];
        String[] blockedByString = blocked_by_list.split("-");
        if (!(blockedByString.length == 1 && blockedByString[0] == "null")) {
            int[] blockedBy = new int[blockedByString.length];
            for (int i = 0; i < blockedByString.length; i++) {
                try {
                    blockedBy[i] = Integer.parseInt(blockedByString[i]);
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
            }
            return blockedBy;
        }
        return new int[0];
    }

    public static int setBlockedBy(int playerID, int[] blockers){
        if (blockers.length > 0) {
            String filename = "src/networking/database/block_history.csv";
            StringBuilder stringOfBlockersList = new StringBuilder(blockers[0]);
            for (int i = 1; i < blockers.length; i++) {
                stringOfBlockersList.append("-").append(blockers[i]);
            }
            return writeValueToDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_PROFILE, stringOfBlockersList.toString(), 2);
        }
        return -1;
    }

    public static int addBlockedBy(int playerID, int blockerID){
        int[] currentBlockersList = getBlockedBy(playerID);
        int[] newBlockersList = new int[currentBlockersList.length + 1];
        if (currentBlockersList.length > 0) {
            for (int i = 0; i < currentBlockersList.length; i++) {
                newBlockersList[i] = currentBlockersList[i];
            }
            newBlockersList[newBlockersList.length - 1] = blockerID;
        } else {
            newBlockersList[0] = blockerID;
        }
        setBlockedBy(playerID, newBlockersList);
        return 1;
    }

    public static int removeBlockedBy(int playerID, int blockerID){
        boolean userFound = false;
        int[] blockersList = getBlockedBy(playerID);
        int[] newBlockersList = new int[blockersList.length];
        int newIndex = 0;
        if (blockersList.length > 0) {
            for (int i = 0; i < blockersList.length; i++) {
                if (blockersList[i] == blockerID) {
                    userFound = true;
                    continue;
                }
                newBlockersList[newIndex++] = blockersList[i];
            }
            if (!userFound) {
                return -1;
            }
            newBlockersList = Arrays.copyOf(newBlockersList, newIndex);
        } else {
            return -1;
        }
        setBlockedBy(playerID, newBlockersList);
        return 1;
    }

    // FUNCTIONS FOR FRIEND REQUEST FEATURE
    public static int[] getFriendsRequests(int playerID){
        String filename = "src/networking/database/friend_requests.csv";
        String values[] = readDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_FRIEND_REQUESTS);
        String friend_requests = values[1];
        String[] friendRequestsString = friend_requests.split("-");
        if (!(friendRequestsString.length == 1 && friendRequestsString[0] == "null")) {
            int[] friendRequests = new int[friendRequestsString.length];
            for (int i = 0; i < friendRequestsString.length; i++) {
                try {
                    friendRequests[i] = Integer.parseInt(friendRequestsString[i]);
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
            }
            return friendRequests;
        }
        return new int[0];
    }

    public static int setFriendsRequests(int playerID, int[] senderIDs){
        if (senderIDs.length > 0) {
            String filename = "src/networking/database/friend_requests.csv";
            StringBuilder stringOfRequests = new StringBuilder(senderIDs[0]);
            for (int i = 1; i < senderIDs.length; i++) {
                stringOfRequests.append("-").append(senderIDs[i]);
            }
            return writeValueToDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_PROFILE, stringOfRequests.toString(), 1);
        }
        return -1;
    }

    public static int addRequest(int playerID1, int playerID2) {
        int[] currentRequestsList = getFriendsRequests(playerID1);
        int[] newRequestsList = new int[currentRequestsList.length + 1];
        if (currentRequestsList.length > 0) {
            for (int i = 0; i < currentRequestsList.length; i++) {
                newRequestsList[i] = currentRequestsList[i];
            }
            newRequestsList[newRequestsList.length - 1] = playerID2;
        } else {
            newRequestsList[0] = playerID2;
        }
        setFriendsRequests(playerID1, newRequestsList);
        return 1;
    }

    // THIS FUNCTION MEAN THAT THE FRIEND REQUEST HAS BEEN ACCEPTED OR DENIED-WHATEVER HAPPENS THE SENDER IS NOT IN THE LIST ANYMORE
    public static int removeFriendRequest(int playerID1, int playerID2){
        boolean userFound = false;
        int[] requestsList = getFriendsRequests(playerID1);
        int[] newRequestsList = new int[requestsList.length];
        int newIndex = 0;
        if (requestsList.length > 0) {
            for (int i = 0; i < requestsList.length; i++) {
                if (requestsList[i] == playerID2) {
                    userFound = true;
                    continue;
                }
                newRequestsList[newIndex++] = requestsList[i];
            }
            if (!userFound) {
                return -1;
            }
            newRequestsList = Arrays.copyOf(newRequestsList, newIndex);
        } else {
            return -1;
        }
        setFriendsRequests(playerID1, newRequestsList);
        return 1;
    }



    /*
        FUNCTIONS PRIMARILY FOR MATCHMAKING AND LEADERBOARD, ALL THAT RELATE TO PLAYER STATS
     */


    public static int getPlayerELO(int playerID, Game game) {
        String filename = "src/networking/database/player_game_stats.csv";
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.valueOf(values[0]) == playerID) {
                    int index = 1;
                    switch(game){
                        case Game.Chess: index = 1; break;
                        case Game.ConnectFour: index = 5; break;
                        case Game.TicTacToe: index = 9; break;
                    }
                    String ELOString = values[index];
                    try {
                        int ELO = Integer.parseInt(ELOString);
                        return ELO;
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    public static int setPlayerElo(int playerID, Game game, int elo) {
        String fileName = "src/networking/database/player_game_stats.csv";
        File inputFile = new File("src/networking/database/player_game_stats.csv");
        File tempFile = new File("src/networking/database/temp_profile.csv");
        boolean playerFound = false;
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");

                // If it's the correct player, update the field
                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.valueOf(values[0]) == playerID) {
                    switch(game){
                        case Game.Chess: values[1] = String.valueOf(elo); break;
                        case Game.ConnectFour: values[5] = String.valueOf(elo); break;
                        case Game.TicTacToe: values[9] = String.valueOf(elo); break;
                    }
                    playerFound = true;
                }
                writer.write(String.join(",", values));
                writer.newLine();
            }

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

    // Not writing an add elo function as elo fluctuates upwards and downwards

    public static int getGameWins(int playerID, Game game) {
        String filename = "src/networking/database/player_game_stats.csv";
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.valueOf(values[0]) == playerID) {
                    int index = 2;
                    switch(game){
                        case Game.Chess: index = 2; break;
                        case Game.ConnectFour: index = 6; break;
                        case Game.TicTacToe: index = 10; break;
                    }
                    String winString = values[index];
                    try{
                        int wins = Integer.parseInt(winString);
                        return wins;
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    public static int setGameWins(int playerID, int gameWins, Game game){
        int index_of_value = 2;
        switch (game){
            case Game.Chess: index_of_value = 2; break;
            case Game.ConnectFour: index_of_value = 6; break;
            case Game.TicTacToe: index_of_value = 10; break;
        }
        String filename = "src/networking/database/player_game_stats.csv";
        return writeValueToDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_GAME_STATS,String.valueOf(gameWins),index_of_value);
    }
    public static int addGameWin(int playerID, Game game){
        int game_wins = getGameWins(playerID, game);
        if (game_wins >= 0){
            game_wins += 1;
            return setGameWins(playerID, game_wins, game);
        }
        return -1;
    }

    public static int getGamesPlayed(int playerID, Game game){
        String filename = "src/networking/database/player_game_stats.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.valueOf(values[0]) == playerID) {
                    int index = 3;
                    switch(game){
                        case Game.Chess: index = 3; break;
                        case Game.ConnectFour: index = 7; break;
                        case Game.TicTacToe: index = 11; break;
                    }
                    String gameString = values[index];
                    try{
                        int gamesPlayed = Integer.parseInt(gameString);
                        return gamesPlayed;
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    public static int setGamesPlayed(int playerID, int gamesPlayed, Game game){
        int index_of_value = 3;
        switch (game){
            case Game.Chess: index_of_value = 3; break;
            case Game.ConnectFour: index_of_value = 7; break;
            case Game.TicTacToe: index_of_value = 11; break;
        }
        String filename = "src/networking/database/player_game_stats.csv";
        return writeValueToDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_GAME_STATS,String.valueOf(gamesPlayed),index_of_value);
    }
    public static int addGamePlayed(int playerID, Game game){
        int games_played = getGamesPlayed(playerID, game);
        if (games_played >= 0){
            games_played += 1;
            return setGameWins(playerID, games_played, game);
        }
        return -1;
    }

    public static int getTimePlayed(int playerID, Game game){
        String filename = "src/networking/database/player_game_stats.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_PLAYER_GAME_STATS && Integer.valueOf(values[0]) == playerID) {
                    int index = 4;
                    switch(game){
                        case Game.Chess: index = 4; break;
                        case Game.ConnectFour: index = 8; break;
                        case Game.TicTacToe: index = 12; break;
                    }
                    String timeString = values[index];
                    try{
                        int timePlayed = Integer.parseInt(timeString);
                        return timePlayed;
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    public static int setTimePlayed(int playerID, int timePlayed, Game game){
        int index_of_value = 4;
        switch (game){
            case Game.Chess: index_of_value = 4; break;
            case Game.ConnectFour: index_of_value = 8; break;
            case Game.TicTacToe: index_of_value = 12; break;
        }
        String filename = "src/networking/database/player_game_stats.csv";
        return writeValueToDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_GAME_STATS,String.valueOf(timePlayed),index_of_value);
    }

    public static int addTimePlayed(int playerID, Game game, int newTimePlayed){
        int timePlayed = getTimePlayed(playerID, game);
        if (timePlayed >= 0){
            timePlayed += newTimePlayed;
            return setGameWins(playerID, timePlayed, game);
        }
        return -1;
    }


    /*
        ALL FUNCTIONS RELATING TO GAME HISTORY
     */

    public static String[] getPlayerMatchHistory(int playerID, Game game) {
        String[] values = readDatabaseFileForPlayerID("src/networking/database/player_match_history.csv", playerID, TOTAL_VALUES_PLAYER_MATCH_HISTORY);
        if (values.length > 0){
            int index = 1;
            switch(game){
                case Game.Chess: index = 1; break;
                case Game.ConnectFour: index = 2; break;
                case Game.TicTacToe: index = 3; break;
            }
            String[] matchHistory = values[index].split("-");
            if (!(matchHistory.length == 1 && matchHistory[0] == "null")) {
                return matchHistory;
            }
        }
        return new String[0]; // FAILURE
    }

    public static int setPlayerMatchHistory(int playerID, String[] matchIDArray, Game game){
        if (matchIDArray.length > 0) {
            int index_of_value = 1;
            switch (game) {
                case Game.Chess: index_of_value = 1;break;
                case Game.ConnectFour: index_of_value = 2;break;
                case Game.TicTacToe: index_of_value = 3;break;
            }
            String filename = "src/networking/database/player_game_stats.csv";
            StringBuilder stringOfMatchHistory = new StringBuilder(matchIDArray[0]);
            for (int i = 1; i < matchIDArray.length; i++) {
                stringOfMatchHistory.append("-").append(matchIDArray[i]);
            }
            return writeValueToDatabaseFileForPlayerID(filename,playerID,TOTAL_VALUES_PLAYER_MATCH_HISTORY, stringOfMatchHistory.toString(),index_of_value);
        }
        return -1;
    }

    public static void addMatchToPlayerMatchHistory(int playerID, String matchID, Game game){
        String[] currentMatchHistory = getPlayerMatchHistory(playerID, game);
        String[] newMatchHistory = new String[currentMatchHistory.length + 1];
        for (int i = 0; i < currentMatchHistory.length; i++) {
            newMatchHistory[i] = currentMatchHistory[i];
        }
        newMatchHistory[newMatchHistory.length - 1] = matchID;
        setPlayerMatchHistory(playerID, newMatchHistory, game);
    }

    public static Game getMatchGameType(String matchID){
        String filename = "src/networking/database/match_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
                    String typeStringValue = values[1];
                    if (typeStringValue.equals("Chess")){
                        return Game.Chess;
                    }
                    else if (typeStringValue.equals("ConnectFour")){
                        return Game.ConnectFour;
                    }
                    else if (typeStringValue.equals("TicTacToe")){
                        return Game.TicTacToe;
                    }
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null; // FAILURE
    }
    public static int setMatchGameType(String matchID, Game game){
        if (matchID.length() == MATCH_ID_LENGTH){
            String filename = "src/networking/database/match_history.csv";
            String gameType = "Chess";
            switch (game){
                case Chess: gameType = "Chess"; break;
                case ConnectFour: gameType = "ConnectFour"; break;
                case TicTacToe: gameType = "TicTacToe"; break;
            }
            writeValueToDatabaseFileForMatchID(filename, matchID, TOTAL_VALUES_MATCH_HISTORY,gameType,1);
        }
        return -1;
    }

    public static int[] getPlayersOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
                    int playerID1 = Integer.valueOf(values[2]);
                    int playerID2 = Integer.valueOf(values[3]);
                    return new int[]{playerID1, playerID2};
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return new int[0]; // FAILURE
    }
    public static int setPlayersOfMatch(String matchID, int player1ID, int player2ID){
        if (matchID.length() == MATCH_ID_LENGTH && player1ID != player2ID){
            String filename = "src/networking/database/match_history.csv";
            writeValueToDatabaseFileForMatchID(filename, matchID, TOTAL_VALUES_MATCH_HISTORY,String.valueOf(player1ID),2);
            writeValueToDatabaseFileForMatchID(filename, matchID, TOTAL_VALUES_MATCH_HISTORY,String.valueOf(player2ID),3);
        }
        return -1;
    }

    public static String getOutcomeOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
                    return values[4];
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null; // FAILURE
    }
    public static int setOutcomeOfMatch(String matchID, String outcome){
        if (matchID.length() == MATCH_ID_LENGTH) {
            if (!(outcome.equals("Winner") || outcome.equals("Draw"))) {
                outcome = "Undefined";
            }
            String filename = "src/networking/database/match_history.csv";
            return writeValueToDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY,outcome,4);
        }
        return -1;

    }

    public static int getWinningPlayerOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
                    if (values[4].equals("Winner")){
                        int winningPlayerID = Integer.valueOf(values[5]);
                        return winningPlayerID;
                    }
                    else{
                        return -1;
                    }
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1; // FAILURE
    }

    /**
     * WARNING: PLAYER FIELDS AND OUTCOME FIELDS MUST BE FILLED OUT FIRST IN ORDER TO SET A WINNING PLAYER
     */
    public static int setWinningPlayerOfMatch(String matchID, int playerID){
        if (matchID.length() == MATCH_ID_LENGTH) {
            int[] players = getPlayersOfMatch(matchID);
            if (players.length == 2){
                if (players[0] == playerID || players[1] == playerID && getOutcomeOfMatch(matchID).equals("Winner")){
                    String filename = "src/networking/database/match_history.csv";
                    writeValueToDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY,String.valueOf(playerID),5);
                }
            }
        }
        return -1; //Failure
    }

    public static int getTotalMovesOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
                    return Integer.valueOf(values[6]);
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1; // FAILURE
    }
    public static int setTotalMovesOfMatch(String matchID, int totalMoves){
        if (matchID.length() == MATCH_ID_LENGTH && totalMoves >= 0) {
            String filename = "src/networking/database/match_history.csv";
            writeValueToDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY,String.valueOf(totalMoves),6);
        }
        return -1; // FAILURE
    }

    public static int getMatchTimeOfMatch(String matchID){
        String filename = "src/networking/database/match_history.csv";
        try(BufferedReader fileReader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line= fileReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length == TOTAL_VALUES_MATCH_HISTORY && values[0].equals(matchID)) {
                    return Integer.valueOf(values[7]);
                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        return -1; // FAILURE
    }

    public static int setMatchTimeOfMatch(String matchID, int matchTime){
        if (matchID.length() == MATCH_ID_LENGTH && matchTime >= 0) {
            String filename = "src/networking/database/match_history.csv";
            writeValueToDatabaseFileForMatchID(filename,matchID,TOTAL_VALUES_MATCH_HISTORY,String.valueOf(matchTime),7);
        }
        return -1; // FAILURE
    }

    // IF OUTCOME IS A WINNER
    public static int matchComplete(String matchID, Game game, int player1ID, int player2ID, String outcome, int winningPlayerID, int totalMoves){
        if (playerExists(player1ID) && playerExists(player2ID)) {
            String gameString = "Chess";
            switch (game) {
                case Chess: gameString = "Chess"; break;
                case ConnectFour: gameString = "ConnectFour"; break;
                case TicTacToe: gameString = "TicTacToe"; break;
            }
            addLineToFile("src/networking/database/match_history.csv", String.format("%s,%s,%d,%d,%s,%d,%d",matchID,gameString,player1ID,player2ID,outcome,winningPlayerID,totalMoves));
            addMatchToPlayerMatchHistory(player1ID,matchID,game);
            addMatchToPlayerMatchHistory(player2ID,matchID,game);
            return 1;
        }

        return -1;
    }

    // IF OUTCOME IS ANYTHING OTHER THAN WINNER
    public static int matchComplete(String matchID, Game game, int player1ID, int player2ID, String outcome, int totalMoves){
        if (playerExists(player1ID) && playerExists(player2ID)) {
            String gameString = "Chess";
            switch (game) {
                case Chess: gameString = "Chess"; break;
                case ConnectFour: gameString = "ConnectFour"; break;
                case TicTacToe: gameString = "TicTacToe"; break;
            }
            addLineToFile("src/networking/database/match_history.csv", String.format("%s,%s,%d,%d,%s,-1,%d",matchID,gameString,player1ID,player2ID,outcome,totalMoves));
            addMatchToPlayerMatchHistory(player1ID,matchID,game);
            addMatchToPlayerMatchHistory(player2ID,matchID,game);
            return 1;
        }

        return -1;
    }

    // ALL FUNCTIONS RELATING TO ACCESSING AND ALTERING A QUEUE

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
                    writer.write(String.join(line));
                    writer.newLine();
                }
            }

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
