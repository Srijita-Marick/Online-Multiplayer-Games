package networking.requestMessages;

import java.io.Serializable;

public record UpdatePassword(String userId, String currentPassword, String newPassword, String retypeNewPassword) implements Serializable {
}
