package profile;

public class Profile {
    private int userid;
    private String username;
    private String email;
    private String bio;
    private String avatar;
    // ^ this is just a placeholder for however we ultimately decide to track avatars

    /**
     * This is the default constructor for users with all the standard information pre-determined
     */
    Profile(int userid, String username, String email, String bio, String avatar){
        this.userid = userid;
        this.username = username;
        this.email = email;
        this.bio = bio;
        this.avatar = avatar;
    }

    /**
     * Constructor for new users. Checks the database and assigns a unique userid.
     * Likely, the bio and avatar will be null since they might not have selected those yet.
     */
    Profile(String username, String email, String bio, String avatar){
        this.username = username;
        this.email = email;
        this.bio = bio;
        this.avatar = avatar;

        // magically determine next available userid...
    }
}
