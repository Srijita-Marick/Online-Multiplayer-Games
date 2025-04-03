package networking.requestMessages;

import java.io.Serializable;

public record UpdateAvatar(String userId, String newAvatar) implements Serializable {
}
