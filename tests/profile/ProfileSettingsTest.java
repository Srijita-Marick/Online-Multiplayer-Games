package profile;

import org.junit.jupiter.api.*;

import networking.ProfileDatabaseManager;
import networking.AbstractDatabaseManager;
import java.util.Objects;

public class ProfileSettingsTest {

    private ProfileSettings ps;
    private AbstractDatabaseManager dbm;
    private EmailManager em;
    private PasswordManager pm;
    private ProfileDatabaseManager db;

    @BeforeEach
    void setUp() {
        db = new ProfileDatabaseManager() {
            @Override
            public String getPlayerUsername(int playerID) {
                return switch (playerID) {
                    case 1 -> "CoralReef";
                    case 2 -> "OceanWhisperer";
                    case 3 -> "TideSurfer";
                    case 4 -> "DeepBlueWave";
                    case 5 -> "SeaweedBrain";
                    default -> "UnknownPlayer";
                };
            }

            @Override
            public int setPlayerUsername(int playerID, String username) {
                if (Objects.equals(username, "UnknownPlayer")){
                    return -1;
                }
                return 1;
            }

            @Override
            public String getBio(int playerID) {
                return switch (playerID) {
                    case 1 -> "Lover of corals and code.";
                    case 2 -> "Whispers to oceans and machines.";
                    case 3 -> "Surfing tides and debugging bugs.";
                    case 4 -> "Dives into the deep blue sea of data.";
                    case 5 -> "I try not to think. It interferes with being nuts";
                    default -> "";
                };
            }

//            @Override
//            public String setBio(int playerID) {
//                return switch(playerID){
//                    case 1 -> "Adventurous spirit, quiet soul.";
//                    case 2 -> "Caffeine enthusiast and coder.";
//                    case 3 -> "Tide Surf";
//                    case 4 -> "DeepBlue~Wave";
//                    case 5 -> "Living life one line of code at a time.r";
//                    default -> "";
//                };
//            }

            @Override
            public String getEmail(int playerID) {
                return switch (playerID){
                    case 1 -> "CoralReef@gmail.com";
                    case 2 -> "OceanWhisperer@gmail.com";
                    case 3 -> "TideSurfer@gmail.com";
                    case 4 -> "DeepBlueWave@gmail.com";
                    case 5 -> "SeaweedBrain@gmail.com";
                    default -> "UnknownEmail@gmail.com";
                };
            }

//            @Override
//            public String setEmail(int playerID){
//                return switch (playerID){
//                    case 1 -> "CoralReef1@gmail.com";
//                    case 2 -> "OceanWhisperer1@gmail.com";
//                    case 3 -> "TideSurfer1@gmail.com";
//                    case 4 -> "DeepBlue1@gmail.com";
//                    case 5 -> "SeaweedBrain1@gmail.com";
//                    default -> "UnknownEmail1@gmail.com";
//                };
//            }

            @Override
            public int getAvatar(int playerID) {
                return switch (playerID) {
                    case 1 -> 101;
                    case 2 -> 102;
                    case 3 -> 103;
                    case 4 -> 104;
                    default -> -1;
                };
            }

//            @Override
//            public int setAvatar(int playerID) {
//                return switch (playerID){
//                    case 1 -> 101;
//                    case 2 -> 102;
//                    case 3 -> 103;
//                    case 4 -> 104;
//                    case 5 -> 105;
//                    default -> -1;
//                }
//            }

            @Override
            public String getPlayerSalt(int playerID){
                return switch (playerID){
                    case 1 -> "salt11";
                    case 2 -> "salt22";
                    case 3 -> "salt33";
                    case 4 -> "salt44";
                    case 5 -> "salt55";
                    default -> "-1";
                };
            }

//            @Override
//            public int setPlayerSalt(int playerID) {
//                return switch (playerID){
//                    case 1 -> "salt1";
//                    case 2 -> "salt2";
//                    case 3 -> "salt3";
//                    case 4 -> "salt4";
//                    case 5 -> "salt5";
//                    default -> -1;
//                }
//            }

            @Override
            public String getPlayerPass(int playerID){
                return switch (playerID) {
                    case 1 -> "##1##";
                    case 2 -> "##2##";
                    case 3 -> "##3##";
                    case 4 -> "##4##";
                    case 5 -> "##5##";
                    default -> "-1'";
                };
            }

//            @Override
//            public int setPlayerPass(int playerID) {
//                return switch (playerID) {
//                    case 1 -> "#111#";
//                    case 2 -> "#2222#";
//                    case 3 -> "#3333#";
//                    case 4 -> "#4444#";
//                    case 5 -> "#5555#";
//                    default -> -1;
//                }
//            }
        };

        dbm = new AbstractDatabaseManager() {};
        em = new EmailManager() {};
        pm = new PasswordManager() {};
        ps = new ProfileSettings() {};
    }

    @AfterEach
    void tearDown() {}

    @Test
    public void testEditBioValid() {}

    @Test
    public void testEditBioInvalidInput() {}

    @Test
    public void testEditBioShortLength() {}

    @Test
    public void testEditBioLongLength() {}


    @Test
    public void testEditUsername(){}

    @Test
    public void testEditUsernameNotUnique(){
    }

}