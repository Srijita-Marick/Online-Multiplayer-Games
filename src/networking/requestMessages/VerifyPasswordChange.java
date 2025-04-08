package networking.requestMessages;

public record VerifyPasswordChange(String code, String newPassword, String retypePassword) {
}
