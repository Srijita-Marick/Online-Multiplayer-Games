package networking.requestMessages;

import match_making.Game;

import java.io.Serializable;

/**
 * A record object for accepting a challenge
 * @param challengerID ID of the challenger
 * @param challengedID ID of the challenged
 */
public record AcceptChallenge(Integer challengerID, Integer challengedID, Game game) implements Serializable {
}
