package profile;

import networking.ProfileDatabaseManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

class ProfileCommunityTabTest {

    private ProfileDatabaseManager db;

    @BeforeEach
    void setUp() {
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
            public int setPlayerUsername(int playerID, String username) {
                if (Objects.equals(username, "UnknownPlayer")){
                   return -1;
                }
                return 1;
            }

            @Override
            public int[] getFriendList(int playerID) {
                return switch (playerID) {
                    case 1 -> new int[]{2, 3};
                    case 2 -> new int[]{1};
                    case 3 -> new int[]{1, 4, 5};
                    case 4 -> new int[]{3, 5};
                    case 5 -> new int[]{3, 4};
                    default -> new int[0];
                };
            }

            @Override
            public int[] getHasBlocked(int playerID) {
                return switch (playerID) {
                    case 1 -> new int[]{4};
                    case 2 -> new int[]{3};
                    case 3 -> new int[]{};
                    case 4 -> new int[]{2};
                    default -> new int[0];
                };
            }

            @Override
            public int[] getBlockedBy(int playerID) {
                return switch (playerID) {
                    case 2 -> new int[]{4};
                    case 3 -> new int[]{2};
                    case 4 -> new int[]{1};
                    default -> new int[0];
                };
            }

            @Override
            public String getBio(int playerID) {
                return switch (playerID) {
                    case 1 -> "Lover of corals and code.";
                    case 2 -> "Whispers to oceans and machines.";
                    case 3 -> "Surfing tides and debugging bugs.";
                    case 4 -> "Dives into the deep blue sea of data.";
                    case 5 -> "I try not to think. It interferes with being nuts";
                    default -> "";
                };
            }

            @Override
            public int getAvatar(int playerID) {
                return switch (playerID) {
                    case 1 -> 101;
                    case 2 -> 102;
                    case 3 -> 103;
                    case 4 -> 104;
                    default -> -1;
                };
            }
        };
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void sendFriendRequest() {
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