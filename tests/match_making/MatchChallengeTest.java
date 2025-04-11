package match_making;

import match_making.Game;
import networking.MatchDatabaseManager;
import networking.MatchDatabaseManager;
import networking.ProfileDatabaseManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MatchChallengeTest {

    private MatchChallenge challenge;
    private int challengerID = 1001;
    private int challengedID = 2002;

    @BeforeEach
    void setUp() {
//        challenge = new MatchChallenge(challengerID, challengedID, new ProfileDatabaseManager());
    }

    @Test
    void testGetChallengerID() {
        assertEquals(challengerID, challenge.getChallengerID());
    }

    @Test
    void testGetChallengedID() {
        assertEquals(challengedID, challenge.getChallengedID());
    }

    @Test
    void testGetDateNotNull() {
        assertNotNull(challenge.getDate(), "Date should not be null");
    }
}
