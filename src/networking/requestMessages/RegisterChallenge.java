package networking.requestMessages;

import match_making.MatchChallenge;

import java.io.Serializable;

/**
 * A record object for requests to register a challenge.
 * @param matchChallenge request info
 */
public record RegisterChallenge(MatchChallenge matchChallenge, String game) implements Serializable {
}
