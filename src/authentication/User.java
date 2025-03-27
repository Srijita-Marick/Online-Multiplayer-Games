package authentication;

public class User {
    // User class represents each user and associating information
    private String username;
    private String email;
    private String hashedPassword;
    private String saltForPassword;
    
    public User(String user, String email, String password, String salt) {
        this.username = user;
        this.email = email;
        this.hashedPassword = password;
        this.saltForPassword = salt;
    }

    // Getters for user information
    public String getUsername() {
        return username;
    }
    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return hashedPassword;
    }
    public String getSalt() {
        return saltForPassword;
    }
}
