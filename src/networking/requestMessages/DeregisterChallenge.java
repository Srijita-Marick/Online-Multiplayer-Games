package networking.requestMessages;

import match_making.Game;

import java.io.Serializable;

/**
 * A record object for requests to deregister a challenge.
 * @param challengerID the challenger ID
 * @param challengedID the challenged ID
 */
public record DeregisterChallenge(Integer challengerID, Integer challengedID, Game game) implements Serializable {
}
