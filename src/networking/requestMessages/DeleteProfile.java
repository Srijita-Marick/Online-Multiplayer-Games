package networking.requestMessages;

import java.io.Serializable;

public record DeleteProfile(String userId, String currentPassword) implements Serializable {
}
