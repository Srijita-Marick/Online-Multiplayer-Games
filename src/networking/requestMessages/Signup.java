package networking.requestMessages;

import java.io.Serializable;


public record Signup(String email) implements Serializable {
}
