package profile;

import networking.ProfileDatabaseManager;

/**
 * This class represents the Community Tab in the Online Multiplayer
 * board Game (OMG) platform. It allows users to manage their social
 * interactions, including viewing and managing friends, handling friend
 * requests, blocking users, and viewing the leaderboard.
 */
public class ProfileCommunityTab {

    private ProfileDatabaseManager profileDatabaseManager;
    // Add friends
    public void sendFriendRequest(int senderID, int receiverID){

    }
    // View friends
    // Remove friends

    // Block user
    public boolean blockUser(int playerID, int blockedID){
        if (profileDatabaseManager.playerExists(playerID) &&
                profileDatabaseManager.playerExists(blockedID)) {
            int[] blockedList = profileDatabaseManager.getHasBlocked(playerID);
            for (int i = 0; i < blockedList.length; i++) {
                if (blockedList[i] == blockedID){
                    return false;
                } else {
                    profileDatabaseManager.addBlockedBy(blockedID, playerID);
                    profileDatabaseManager.addHasBlocked(playerID, blockedID);
                    return true;
                }
            }
        }
        return false;
    }
    // View blocked users
    // View leaderboard
}
