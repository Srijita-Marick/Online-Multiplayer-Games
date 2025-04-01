package networking;

import java.io.*;
import java.util.Arrays;

public class ProfileDatabaseManager extends AbstractDatabaseManager{

    public ProfileDatabaseManager() {

    }
    public static String getPlayerUsername(int playerID) {
        String filename = "src/networking/database/player_profile_info.csv";
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) { // Read the file
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if (values.length == TOTAL_VALUES_PROFILE && Integer.parseInt(values[0]) == playerID) {
                    fileReader.close();
                    return values[1];
                }
            }
            fileReader.close();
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
                if (values.length == TOTAL_VALUES_PROFILE && Integer.parseInt(values[0]) == playerID) {
                    fileReader.close();
                    return values[2];
                }
            }
            fileReader.close();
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
                if (values.length == TOTAL_VALUES_PROFILE && Integer.parseInt(values[0]) == playerID) {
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

    public static String getEmail(int playerID) {
        String filename = "src/networking/database/player_profile_info.csv";
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filename))) { // Read the file
            String line;
            while ((line = fileReader.readLine()) != null) {
                String[] values = line.split(","); // Split the string by comma
                if (values.length == TOTAL_VALUES_PROFILE && Integer.parseInt(values[0]) == playerID) {
                    fileReader.close();
                    return values[3];
                }
            }
            fileReader.close();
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
                if (values.length == TOTAL_VALUES_PROFILE && Integer.parseInt(values[0]) == playerID) {
                    fileReader.close();
                    return values[4];
                }
            }
            fileReader.close();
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
                if (values.length == TOTAL_VALUES_PROFILE && Integer.parseInt(values[0]) == playerID) {
                    fileReader.close();
                    return values[5];
                }
            }
            fileReader.close();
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
                if (values.length == TOTAL_VALUES_PROFILE && Integer.parseInt(values[0]) == playerID) {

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
                        fileReader.close();
                        return friendList;
                    }
                }
            }
            fileReader.close();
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
                if (values.length == TOTAL_VALUES_PROFILE && Integer.parseInt(values[0]) == playerID) {
                    String stringId = values[7];
                    try {
                        int avatarID = Integer.parseInt(stringId);
                        fileReader.close();
                        return avatarID;
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            fileReader.close();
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
        String[] values = readDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_BLOCK_HISTORY);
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
        String[] values = readDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_BLOCK_HISTORY);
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
        String[] values = readDatabaseFileForPlayerID(filename, playerID, TOTAL_VALUES_FRIEND_REQUESTS);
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

    // THIS FUNCTION MEANS THAT THE FRIEND REQUEST HAS BEEN ACCEPTED OR DENIED-WHATEVER HAPPENS THE SENDER IS NOT IN THE LIST ANYMORE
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
}
