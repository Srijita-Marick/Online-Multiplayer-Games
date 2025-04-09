package networking.requestMessages;

import match_making.Game;

import java.io.Serializable;

public record RequestChallenges(Game game) implements Serializable {
}
