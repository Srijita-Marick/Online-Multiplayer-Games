package networking.networking_tests;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNull;

import match_making.Game;
import networking.MatchDatabaseManager;
import networking.ProfileDatabaseManager;
import org.junit.jupiter.api.*;

import networking.AbstractDatabaseManager;

public class ProfileDatabaseManagerTest {
    private final int testPlayerId1 = 111111111;
    private final int testPlayerId2 = 222222222;
    private final int fakePlayerID = 333333333;


    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        AbstractDatabaseManager.backupAndClearDatabase();
    }
    @AfterAll
    static void tearDownAfterClass() throws Exception {
        AbstractDatabaseManager.restoreDatabaseBackupAndOverrideCurrent();
    }

    @BeforeEach
    void setUp() throws Exception {
        AbstractDatabaseManager.createNewProfile(111111111);
        AbstractDatabaseManager.createNewProfile(222222222);
    }
    @AfterEach
    void tearDown() throws Exception {
        AbstractDatabaseManager.clearDatabase();
    }

    @Test
    public void getAndSetPlayerUsername() {
        ProfileDatabaseManager.setPlayerUsername(testPlayerId1,"Player1");
        assertEquals("Player1", ProfileDatabaseManager.getPlayerUsername(testPlayerId1));
    }
    @Test
    public void defaultPlayerUsername() {
        assertNull(ProfileDatabaseManager.getPlayerUsername(testPlayerId1));
    }
    @Test
    public void setUsernameWithNoPlayer() {
        assertEquals(-1, ProfileDatabaseManager.setPlayerUsername(fakePlayerID, "NoPlayer"));
    }


    @Test
    public void getAndSetPlayerPass() throws Exception {
        ProfileDatabaseManager.setPlayerPass(testPlayerId1,"Player1Pass");
        assertEquals("Player1Pass", ProfileDatabaseManager.getPlayerPass(testPlayerId1));
    }
    @Test
    public void defaultPlayerPass() throws Exception {
        System.out.println(ProfileDatabaseManager.getPlayerPass(testPlayerId1));
        assertNull(ProfileDatabaseManager.getPlayerPass(testPlayerId1));
    }
    @Test
    public void setPassWithNoPlayer() {
        assertEquals(-1, ProfileDatabaseManager.setPlayerPass(fakePlayerID, "NoPass"));
    }


    @Test
    public void getAndSetEmail() throws Exception {
        ProfileDatabaseManager.setEmail(testPlayerId1,"Player1@gmail.com");
        assertEquals("Player1@gmail.com", ProfileDatabaseManager.getEmail(testPlayerId1));
    }
    @Test
    public void defaultEmail() throws Exception {
        assertNull(ProfileDatabaseManager.getEmail(testPlayerId1));
    }
    @Test
    public void setEmailWithNoPlayer() {
        assertEquals(-1, ProfileDatabaseManager.setEmail(fakePlayerID, "NoEmail@gmail.com"));
    }


    @Test
    public void getAndSetBio() throws Exception {
        ProfileDatabaseManager.setBio(testPlayerId1,"This is my bio");
        assertEquals("This is my bio", ProfileDatabaseManager.getBio(testPlayerId1));
    }
    @Test
    public void defaultBio() throws Exception {
        assertNull(ProfileDatabaseManager.getBio(testPlayerId1));
    }
    @Test
    public void setBioWithNoPlayer() {
        assertEquals(-1, ProfileDatabaseManager.setBio(fakePlayerID, "No bio"));
    }


    @Test
    public void getAndSetFriendsList() throws Exception {
        ProfileDatabaseManager.setFriendList(testPlayerId1,new int[]{122334455,988776655});
        assertEquals(122334455, ProfileDatabaseManager.getFriendList(testPlayerId1)[0]);
        assertEquals(988776655, ProfileDatabaseManager.getFriendList(testPlayerId1)[1]);

    }
    @Test
    public void defaultFriendsList() throws Exception {
        assertEquals(0,ProfileDatabaseManager.getFriendList(testPlayerId1).length);
    }

    @Test
    public void setFriendListWithNoPlayer() {
        assertEquals(-1,ProfileDatabaseManager.setFriendList(fakePlayerID, new int[]{}));
    }

    @Test
    public void addFriendToFriendsList() {
        ProfileDatabaseManager.setFriendList(testPlayerId1, new int[]{122334455});
        assertEquals(1, ProfileDatabaseManager.getFriendList(testPlayerId1).length);

        ProfileDatabaseManager.addFriend(testPlayerId1, 988776655);
        assertEquals(2, ProfileDatabaseManager.getFriendList(testPlayerId1).length);
        assertEquals(988776655, ProfileDatabaseManager.getFriendList(testPlayerId1)[1]);
        assertEquals(122334455, ProfileDatabaseManager.getFriendList(testPlayerId1)[0]);
    }

    @Test
    public void removeFriendFromFriendsList() {
        ProfileDatabaseManager.setFriendList(testPlayerId1, new int[]{122334455,988776655});
        assertEquals(2, ProfileDatabaseManager.getFriendList(testPlayerId1).length);
        ProfileDatabaseManager.removeFriend(testPlayerId1, 988776655);
        assertEquals(1, ProfileDatabaseManager.getFriendList(testPlayerId1).length);
        assertEquals(122334455, ProfileDatabaseManager.getFriendList(testPlayerId1)[0]);
    }

    @Test
    public void getAndSetSalt() throws Exception {
        ProfileDatabaseManager.setPlayerSalt(testPlayerId1,"bc12");
        assertEquals("bc12", ProfileDatabaseManager.getPlayerSalt(testPlayerId1));
    }
    @Test
    public void defaultSalt() throws Exception {
        assertNull(ProfileDatabaseManager.getPlayerSalt(testPlayerId1));
    }
    @Test
    public void setSaltWithNoPlayer() {
        assertEquals(-1, ProfileDatabaseManager.setPlayerSalt(fakePlayerID, "ac23"));
    }

    @Test
    public void getAndSetFriendsRequests() throws Exception {
        ProfileDatabaseManager.setFriendsRequests(testPlayerId1,new int[]{122334455,988776655});
        assertEquals(122334455, ProfileDatabaseManager.getFriendsRequests(testPlayerId1)[0]);
        assertEquals(988776655, ProfileDatabaseManager.getFriendsRequests(testPlayerId1)[1]);

    }
    @Test
    public void defaultFriendsRequests() throws Exception {
        assertEquals(0,ProfileDatabaseManager.getFriendsRequests(testPlayerId1).length);
    }

    @Test
    public void setFriendsRequestsWithNoPlayer() {
        assertEquals(-1,ProfileDatabaseManager.setFriendsRequests(fakePlayerID, new int[]{}));
    }

    @Test
    public void addFriendToFriendsRequests() {
        ProfileDatabaseManager.setFriendsRequests(testPlayerId1, new int[]{122334455});
        assertEquals(1, ProfileDatabaseManager.getFriendsRequests(testPlayerId1).length);

        ProfileDatabaseManager.addRequest(testPlayerId1, 988776655);
        assertEquals(2, ProfileDatabaseManager.getFriendsRequests(testPlayerId1).length);
        assertEquals(988776655, ProfileDatabaseManager.getFriendsRequests(testPlayerId1)[1]);
        assertEquals(122334455, ProfileDatabaseManager.getFriendsRequests(testPlayerId1)[0]);
    }

    @Test
    public void removeFriendFromFriendsRequests() {
        ProfileDatabaseManager.setFriendsRequests(testPlayerId1, new int[]{122334455,988776655});
        assertEquals(2, ProfileDatabaseManager.getFriendsRequests(testPlayerId1).length);
        ProfileDatabaseManager.removeFriendRequest(testPlayerId1, 988776655);
        assertEquals(1, ProfileDatabaseManager.getFriendsRequests(testPlayerId1).length);
        assertEquals(122334455, ProfileDatabaseManager.getFriendsRequests(testPlayerId1)[0]);
    }


    @Test
    public void getAndSetHasBlocked() throws Exception {
        ProfileDatabaseManager.setHasBlocked(testPlayerId1,new int[]{122334455,988776655});
        assertEquals(122334455, ProfileDatabaseManager.getHasBlocked(testPlayerId1)[0]);
        assertEquals(988776655, ProfileDatabaseManager.getHasBlocked(testPlayerId1)[1]);

    }
    @Test
    public void defaultHasBlocked() throws Exception {
        assertEquals(0,ProfileDatabaseManager.getHasBlocked(testPlayerId1).length);
    }

    @Test
    public void setHasBlockedWithNoPlayer() {
        assertEquals(-1,ProfileDatabaseManager.setHasBlocked(fakePlayerID, new int[]{}));
    }

    @Test
    public void addToHasBlocked() {
        ProfileDatabaseManager.setHasBlocked(testPlayerId1, new int[]{122334455});
        assertEquals(1, ProfileDatabaseManager.getHasBlocked(testPlayerId1).length);

        ProfileDatabaseManager.addHasBlocked(testPlayerId1, 988776655);
        assertEquals(2, ProfileDatabaseManager.getHasBlocked(testPlayerId1).length);
        assertEquals(988776655, ProfileDatabaseManager.getHasBlocked(testPlayerId1)[1]);
        assertEquals(122334455, ProfileDatabaseManager.getHasBlocked(testPlayerId1)[0]);
    }

    @Test
    public void removeFromHasBlocked() {
        ProfileDatabaseManager.setHasBlocked(testPlayerId1, new int[]{122334455,988776655});
        assertEquals(2, ProfileDatabaseManager.getHasBlocked(testPlayerId1).length);
        ProfileDatabaseManager.removeHasBlocked(testPlayerId1, 988776655);
        assertEquals(1, ProfileDatabaseManager.getHasBlocked(testPlayerId1).length);
        assertEquals(122334455, ProfileDatabaseManager.getHasBlocked(testPlayerId1)[0]);
    }




    @Test
    public void getAndSetBlockedBy() throws Exception {
        ProfileDatabaseManager.setBlockedBy(testPlayerId1,new int[]{122334455,988776655});
        assertEquals(122334455, ProfileDatabaseManager.getBlockedBy(testPlayerId1)[0]);
        assertEquals(988776655, ProfileDatabaseManager.getBlockedBy(testPlayerId1)[1]);

    }
    @Test
    public void defaultBlockedBy() throws Exception {
        assertEquals(0,ProfileDatabaseManager.getBlockedBy(testPlayerId1).length);
    }

    @Test
    public void setBlockedByWithNoPlayer() {
        assertEquals(-1,ProfileDatabaseManager.setBlockedBy(fakePlayerID, new int[]{}));
    }

    @Test
    public void addToBlockedBy() {
        ProfileDatabaseManager.setBlockedBy(testPlayerId1, new int[]{122334455});
        assertEquals(1, ProfileDatabaseManager.getBlockedBy(testPlayerId1).length);

        ProfileDatabaseManager.addBlockedBy(testPlayerId1, 988776655);
        assertEquals(2, ProfileDatabaseManager.getBlockedBy(testPlayerId1).length);
        assertEquals(988776655, ProfileDatabaseManager.getBlockedBy(testPlayerId1)[1]);
        assertEquals(122334455, ProfileDatabaseManager.getBlockedBy(testPlayerId1)[0]);
    }

    @Test
    public void removeFromBlockedBy() {
        ProfileDatabaseManager.setBlockedBy(testPlayerId1, new int[]{122334455,988776655});
        assertEquals(2, ProfileDatabaseManager.getBlockedBy(testPlayerId1).length);
        ProfileDatabaseManager.removeBlockedBy(testPlayerId1, 988776655);
        assertEquals(1, ProfileDatabaseManager.getBlockedBy(testPlayerId1).length);
        assertEquals(122334455, ProfileDatabaseManager.getBlockedBy(testPlayerId1)[0]);
    }


}

