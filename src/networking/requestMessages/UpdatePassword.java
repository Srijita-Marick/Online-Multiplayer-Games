package networking.requestMessages;

import java.io.Serializable;

/**
 * A record object for updating user password
 *
 * @param userId User ID
 * @param currentPassword Current Password
 * @param newPassword New Password
 * @param retypeNewPassword Confirmed New Password
 */
public record UpdatePassword(String userId, String currentPassword, String newPassword, String retypeNewPassword) implements Serializable {
}
