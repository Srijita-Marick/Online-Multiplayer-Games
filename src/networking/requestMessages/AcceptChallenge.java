package networking.requestMessages;

import java.io.Serializable;

/**
 * A record object for accepting a challenge
 * @param challengerID ID of the challenger
 * @param challengedID ID of the challenged
 */
public record AcceptChallenge(Integer challengerID, Integer challengedID, String game) implements Serializable {
}
