package profile;

import networking.ProfileDatabaseManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

class ProfileCommunityTabTest {

    private ProfileDatabaseManager db;
    private ProfileCommunityTab profileCommunityTab;

    Profile CoralReef1;
    Profile OceanWhisperer2;
    Profile TideSurfer3;
    Profile DeepBlueWave4;
    Profile SeaweedBrain5;


    @BeforeEach
    void setUp() {
        CoralReef1 = new Profile("CoralReef",1,new ArrayList<Integer>(Arrays.asList(2,3)), new ArrayList<Integer>(List.of(4)), null, db);
        OceanWhisperer2 = new Profile("OceanWhisperer",2,new ArrayList<Integer>(List.of(1)), new ArrayList<Integer>(List.of(3)),  new ArrayList<Integer>(List.of(4)),db);
        TideSurfer3 = new Profile("TideSurfer",3,new ArrayList<Integer>(Arrays.asList(1,4,5)), null,  new ArrayList<Integer>(List.of(2)),db);
        DeepBlueWave4 = new Profile("DeepBlueWave",4,new ArrayList<Integer>(Arrays.asList(3,5)), new ArrayList<Integer>(List.of(2)),  new ArrayList<Integer>(List.of(1)),db);
        SeaweedBrain5 = new Profile("SeaweedBrain",5,new ArrayList<Integer>(List.of(3)), null, null,db);
        db = new ProfileDatabaseManager() {

            @Override
            public String getPlayerUsername(int playerID){
                return switch (playerID) {
                    case 1 -> "CoralReef";
                    case 2 -> "OceanWhisperer";
                    case 3 -> "TideSurfer";
                    case 4 -> "DeepBlueWave";
                    case 5 -> "SeaweedBrain";
                    default -> "UnknownPlayer";
                };
            }

            @Override
            public int[] getFriendList(int playerID) {
                return switch (playerID) {
                    case 1 -> new int[]{2, 3};
                    case 2 -> new int[]{1};
                    case 3 -> new int[]{1, 4, 5};
                    case 4 -> new int[]{3, 5};
                    case 5 -> new int[]{3};
                    default -> new int[0];
                };
            }

            @Override
            public int addFriend(int playerID, int friendID) {
                return 1;
            }

            @Override
            public int removeFriend(int playerID, int friendID) {
                return 1;
            }

            @Override
            public int getAvatar(int playerID) {
                return switch (playerID) {
                    case 1 -> 1;
                    case 2 -> 2;
                    case 3 -> 3;
                    case 4 -> 4;
                    case 5 -> 5;
                    default -> -1;
                };
            }

            @Override
            public int[] getHasBlocked(int playerID) {
                return switch (playerID) {
                    case 1 -> new int[]{4};
                    case 2 -> new int[]{3};
                    case 3, 5 -> new int[]{};
                    case 4 -> new int[]{2};
                    default -> new int[0];
                };
            }
            @Override
            public int[] getBlockedBy(int playerID){
                return switch (playerID){
                    case 1 -> CoralReef1.getBlockerIDs();
                    case 2 -> OceanWhisperer2.getBlockerIDs();
                    case 3 -> TideSurfer3.getBlockerIDs();
                    case 4 -> DeepBlueWave4.getBlockerIDs();
                    case 5 -> SeaweedBrain5.getBlockerIDs();
                    default -> new int[0];
                };
            }

            @Override
            public int addHasBlocked(int playerID, int blockedID) {
                return 1;
            }

            @Override
            public int removeHasBlocked(int playerID, int blockedID) {
                return 1;
            }

            @Override
            public int addBlockedBy(int playerID, int blockerID){
                return 1;
            }

            @Override
            public int removeBlockedBy(int playerID, int blockerID){
                return 1;
            }

            @Override
            public int[] getFriendsRequests(int playerID){
                return switch (playerID) {
                    case 1 -> new int[]{5};
                    case 2 -> new int[]{4, 5};
                    case 3 -> new int[]{};
                    case 4 -> new int[]{1};
                    case 5 -> new int[]{1, 2, 4};
                    default -> new int[0];
                };
            }

            @Override
            public int addRequest(int playerID1, int playerID2) {
                return 1;
            }

            @Override
            public int removeFriendRequest(int playerID1, int playerID2){
                return 1;
            }

            @Override
            public int addNotification(int playerID, String notification){
                return 1;
            }

            @Override
            public int removeNotification(int playerID, String notification){
                return 1;
            }
        };
        CoralReef1 = new Profile("CoralReef",1,new ArrayList<Integer>(Arrays.asList(2,3)), new ArrayList<Integer>(List.of(4)), null, db);
        OceanWhisperer2 = new Profile("OceanWhisperer",2,new ArrayList<Integer>(List.of(1)), new ArrayList<Integer>(List.of(3)),  new ArrayList<Integer>(List.of(4)),db);
        TideSurfer3 = new Profile("TideSurfer",3,new ArrayList<Integer>(Arrays.asList(1,4,5)), null,  new ArrayList<Integer>(List.of(2)),db);
        DeepBlueWave4 = new Profile("DeepBlueWave",4,new ArrayList<Integer>(Arrays.asList(3,5)), new ArrayList<Integer>(List.of(2)),  new ArrayList<Integer>(List.of(1)),db);
        SeaweedBrain5 = new Profile("SeaweedBrain",5,new ArrayList<Integer>(List.of(3)), null, null,db);
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void sendFriendRequest() {
        System.out.println(Arrays.toString(db.getBlockedBy(1)));
    }

    @Test
    void acceptFriendRequest() {
    }

    @Test
    void declineFriendRequest() {
    }

    @Test
    void removeFriend() {
    }

    @Test
    void viewFriendsList() {
    }

    @Test
    void blockUser() {
    }

    @Test
    void unBlockUser() {
    }

    @Test
    void viewBlockedList() {
    }
}