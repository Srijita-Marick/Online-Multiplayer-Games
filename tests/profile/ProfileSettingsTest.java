package profile;

import networking.ProfileDatabaseManager;
import networking.AbstractDatabaseManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import org.junit.jupiter.api.extension.*;

class ProfileSettingsTest {

    private ProfileDatabaseManager db;
    private ProfileSettings ps;

    Profile CoralReef1;
    Profile OceanWhisper2;
    Profile TideSurfer3;

    @BeforeEach
    void setUp() throws Exception {

        db = new ProfileDatabaseManager() {

            @Override
            public String getPlayerUsername(int playerID) {
                return switch (playerID) {
                    case 1 -> "CoralReef1";
                    case 2 -> "OceanWhisper2";
                    case 3 -> "TideSurfer3";
                    default -> "UnknownPlayer";
                };
            }

            @Override
            public String getBio(int playerID) {
                return switch (playerID) {
                    case 1 -> "InnovativeCoder42";
                    case 2 -> "CreativeMind99";
                    case 3 -> "TechEnthusiast777";
                    default -> "UnkownBio";
                };
            }

            @Override
            public String getPlayerPass(int playerID) {
                return switch (playerID){
                    case 1 -> "passwordCoral";
                    case 2 -> "passwordOceanWhisper";
                    case 3 -> "passwordTideSurfer";
                    default -> "UnkownPassword";
                };
            }

            @Override
            public String getPlayerSalt(int playerID) {
                return switch (playerID){
                    case 1 -> "saltCoral";
                    case 2 -> "saltOceanWhisper";
                    case 3 -> "saltTideSurfer";
                    default -> "UnkownSalt";
                    };
            }

            @Override
            public String getEmail(int playerID) {
                return switch (playerID){
                    case 1 -> "emailCoral@gmail.com";
                    case 2 -> "emailOceanWhisper@gmail.com";
                    case 3 -> "emailTideSurfer@gmail.com";
                    default -> "UnkownEmail@gmail.com";
                };
            }

            @Override
            public int getAvatar(int playerID) {
                return switch (playerID) {
                    case 1 -> 1;
                    case 2 -> 2;
                    case 3 -> 3;
                    default -> 0;
                };
            }
        };

        ProfileSettings ps = new ProfileSettings();
//        CoralReef1 = new Profile()
    }

    @AfterEach
    void tearDown() throws Exception {
    }


}