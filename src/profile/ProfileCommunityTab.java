package profile;

import networking.AbstractDatabaseManager;
import networking.ProfileDatabaseManager;

import java.util.HashMap;

/**
 * This class represents the Community Tab in the Online Multiplayer
 * board Game (OMG) platform. It allows users to manage their social
 * interactions, including viewing and managing friends, handling friend
 * requests, blocking users, and viewing the leaderboard.
 */
public class ProfileCommunityTab {

    private ProfileDatabaseManager profileDatabaseManager;


    public boolean sendFriendRequest(int senderID, int receiverID){
        if (usersExist(senderID,receiverID)){
            boolean receiverBlocked = isOnList(profileDatabaseManager.getHasBlocked(receiverID),senderID);
            boolean senderBlocker = isOnList(profileDatabaseManager.getHasBlocked(senderID),receiverID);
            boolean alreadyRequested = isOnList(profileDatabaseManager.getFriendsRequests(receiverID),senderID);
            boolean alreadyFriends = isOnList(profileDatabaseManager.getFriendList(senderID),receiverID);
            if(!(receiverBlocked||senderBlocker||alreadyRequested||alreadyFriends)){
                profileDatabaseManager.addRequest(receiverID,senderID);
                Notification notification = new Notification(receiverID,senderID,NotifType.FRIEND);
                profileDatabaseManager.addNotification(receiverID,notification.toString());
                return true;
            }
        }
        return false;
    }

    public boolean acceptFriendRequest(int userID, int friendID){
        if (usersExist(userID,friendID) && isOnList(profileDatabaseManager.getFriendsRequests(userID),friendID)){
            profileDatabaseManager.removeFriendRequest(userID, friendID);
            profileDatabaseManager.addFriend(userID,friendID);
            profileDatabaseManager.addFriend(friendID,userID);
            Notification notification = new Notification(userID,friendID,NotifType.FRIEND);
            profileDatabaseManager.removeNotification(userID,notification.toString());
            return true;
        }
        return false;
    }

    public boolean declineFriendRequest(int userID, int otherID){
        if (usersExist(userID,otherID) && isOnList(profileDatabaseManager.getFriendsRequests(userID),otherID)){
            profileDatabaseManager.removeFriendRequest(userID, otherID);
            Notification notification = new Notification(userID,otherID,NotifType.FRIEND);
            profileDatabaseManager.removeNotification(userID,notification.toString());
            return true;
        }
        return false;
    }

    public boolean removeFriend(int userID, int friendID){
        if (usersExist(userID,friendID) && isOnList(profileDatabaseManager.getFriendList(userID),friendID)){
            profileDatabaseManager.removeFriend(userID, friendID);
            profileDatabaseManager.removeFriend(friendID,userID);
            return true;
        }
        return false;
    }

    /**
     * Gets a convenient list for viewing friends
     * @param userID is the player whose friends we want displayed
     * @return a HashMap. The key for each pair is a String and the value is the avatar's corresponding Integer
     */
    public HashMap<String,Integer> viewFriendsList(int userID){
        if (AbstractDatabaseManager.playerExists(userID)){
            HashMap<String, Integer> friendList = new HashMap<String,Integer>();
            int[] friendIDs = profileDatabaseManager.getFriendList(userID);
            for (int friendID: friendIDs){
                String username = profileDatabaseManager.getPlayerUsername(friendID);
                int avatar = profileDatabaseManager.getAvatar(friendID);
                friendList.put(username, avatar);
            }
            return friendList;
        }
        return null;
    }

    public boolean blockUser(int playerID, int blockedID){
        if (usersExist(playerID,blockedID)) {
            int[] blockedList = profileDatabaseManager.getHasBlocked(playerID);
            for (int i = 0; i < blockedList.length; i++) {
                if (blockedList[i] == blockedID){
                    return false;
                } else {
                    profileDatabaseManager.addBlockedBy(blockedID, playerID);
                    profileDatabaseManager.addHasBlocked(playerID, blockedID);
                    removeFriend(playerID,blockedID);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean unBlockUser(int userID, int blockedID){
        if (usersExist(userID,blockedID) && isOnList(profileDatabaseManager.getHasBlocked(userID),blockedID)){
            profileDatabaseManager.removeHasBlocked(userID,blockedID);
            profileDatabaseManager.removeBlockedBy(blockedID,userID);
            return true;
        }
        return false;
    }
    /**
     * Gets a convenient list for viewing blocked users
     * @param userID is the player whose blockees we want displayed
     * @return a HashMap. The key for each pair is a String and the value is the avatar's corresponding Integer
     */
    public HashMap<String,Integer> viewBlockedList(int userID){
        if (AbstractDatabaseManager.playerExists(userID)){
            HashMap<String, Integer> blockedList = new HashMap<String,Integer>();
            int[] blockedIDs = profileDatabaseManager.getHasBlocked(userID);
            for (int blockedID: blockedIDs){
                String username = profileDatabaseManager.getPlayerUsername(blockedID);
                int avatar = profileDatabaseManager.getAvatar(blockedID);
                blockedList.put(username, avatar);
            }
            return blockedList;
        }
        return null;
    }
    /**
     * Checks if a user is on a specific list of user ids
     * @param list is the list to check
     * @param id is the id to look for in the list
     * @return true if the id is found on the list, false otherwise
     */
    private boolean isOnList(int[] list, int id){
        for(int i=0;i<list.length;i++){
            if (list[i]==id){
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if two specific users exist
     * @param id1 is the first user id to check
     * @param id2 is the second user id to check
     * @return whether both users exist
     */

    private boolean usersExist(int id1, int id2){
        return AbstractDatabaseManager.playerExists(id1) && AbstractDatabaseManager.playerExists(id2);
    }
}
