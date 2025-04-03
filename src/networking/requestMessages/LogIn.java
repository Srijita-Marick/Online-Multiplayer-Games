package networking.requestMessages;

import java.io.Serializable;

public record LogIn(String username, String password) implements Serializable {
}
