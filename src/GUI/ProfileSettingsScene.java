package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProfileSettingsScene extends Scene {
    private JPanel profileSettingsPanel;
    private JButton settingButton;
    private JButton socialButton;
    private JButton profileButton;
    private JButton gameLibraryButton;

    public ProfileSettingsScene() {
        initializeComponents();
        setupListeners();
    }

    @Override
    protected void initializeComponents() {
        profileSettingsPanel = new JPanel();
        profileSettingsPanel.setBounds(0, 0, this.getWidth(), this.getHeight());
        profileSettingsPanel.setBackground(CustomColor.BLUE_2);
        profileSettingsPanel.setLayout(null);


        settingButton = new JButton();
        settingButton.setBounds((int) (profileSettingsPanel.getWidth() * 0.925), (int) (profileSettingsPanel.getHeight() * 0.025), (int) (profileSettingsPanel.getWidth() * 0.05), (int) (profileSettingsPanel.getWidth() * 0.05));
        ImageIcon settingButtonImage = new ImageIcon("src/GUI/images/SettingButton.png");
        ImageIcon resizedSettingButtonImage = new ImageIcon(settingButtonImage.getImage().getScaledInstance(settingButton.getWidth(), settingButton.getHeight(), Image.SCALE_SMOOTH));
        settingButton.setIcon(resizedSettingButtonImage);
        settingButton.setBorder(BorderFactory.createLineBorder(CustomColor.WHITE_2, 3));

        socialButton = new JButton();
        socialButton.setBounds((int) (profileSettingsPanel.getWidth() * 0.87), (int) (profileSettingsPanel.getHeight() * 0.025), (int) (profileSettingsPanel.getWidth() * 0.05), (int) (profileSettingsPanel.getWidth() * 0.05));
        ImageIcon socialButtonImage = new ImageIcon("src/GUI/images/SocialButton.png");
        ImageIcon resizedSocialButtonImage = new ImageIcon(socialButtonImage.getImage().getScaledInstance(socialButton.getWidth(), socialButton.getHeight(), Image.SCALE_SMOOTH));
        socialButton.setIcon(resizedSocialButtonImage);

        profileButton = new JButton();
        profileButton.setBounds((int) (profileSettingsPanel.getWidth() * 0.815), (int) (profileSettingsPanel.getHeight() * 0.025), (int) (profileSettingsPanel.getWidth() * 0.05), (int) (profileSettingsPanel.getWidth() * 0.05));
        ImageIcon profileButtonImage = new ImageIcon("src/GUI/images/ProfileButton.png");
        ImageIcon resizedProfileButtonImage = new ImageIcon(profileButtonImage.getImage().getScaledInstance(profileButton.getWidth(), profileButton.getHeight(), Image.SCALE_SMOOTH));
        profileButton.setIcon(resizedProfileButtonImage);


        gameLibraryButton = new JButton();
        gameLibraryButton.setBounds((int) (profileSettingsPanel.getWidth() * 0.760), (int) (profileSettingsPanel.getHeight() * 0.025), (int) (profileSettingsPanel.getWidth() * 0.05), (int) (profileSettingsPanel.getWidth() * 0.05));
        ImageIcon gameLibraryButtonImage = new ImageIcon("src/GUI/images/GameLibraryButton.png");
        ImageIcon resizedGameLibraryButtonImage = new ImageIcon(gameLibraryButtonImage.getImage().getScaledInstance(gameLibraryButton.getWidth(), gameLibraryButton.getHeight(), Image.SCALE_SMOOTH));
        gameLibraryButton.setIcon(resizedGameLibraryButtonImage);

        profileSettingsPanel.add(settingButton);
        profileSettingsPanel.add(socialButton);
        profileSettingsPanel.add(profileButton);
        profileSettingsPanel.add(gameLibraryButton);

        this.add(profileSettingsPanel);
    }

    @Override
    protected void setupListeners() {
        settingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                profileSettingsPanel.setVisible(false);
//                new ProfileSettingsScene(); // TODO Temporary panel switch method remove later.
                swapScene(GUI.Window.PROFILE_SETTINGS);
            }
        });

        socialButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                profileSettingsPanel.setVisible(false);
//                new ProfileSocialScene(); // TODO Temporary panel switch method remove later.
                swapScene(GUI.Window.PROFILE_SOCIAL);
            }
        });

        profileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                profileSettingsPanel.setVisible(false);
//                new ProfileHomepageScene(); // TODO Temporary panel switch method remove later.
                swapScene(GUI.Window.PROFILE_HOME);
            }
        });

        gameLibraryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
//                profileSettingsPanel.setVisible(false);
//                new GameLibraryScene(); // TODO Temporary panel switch method remove later.
                swapScene(GUI.Window.GAME_LIBRARY);
            }
        });
    }

    @Override
    protected void resizeComponents() {

    }
}
