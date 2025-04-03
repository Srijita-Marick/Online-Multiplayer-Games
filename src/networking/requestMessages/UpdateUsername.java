package networking.requestMessages;

import java.io.Serializable;

public record UpdateUsername(String userId, String newUserName) implements Serializable {
}
