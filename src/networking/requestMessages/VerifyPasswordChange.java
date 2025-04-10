package networking.requestMessages;

import java.io.Serializable;

public record VerifyPasswordChange(String code, String newPassword, String retypePassword) implements Serializable {
}
