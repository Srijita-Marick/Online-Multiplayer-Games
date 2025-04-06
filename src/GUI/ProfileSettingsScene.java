package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProfileSettingsScene {
    private JPanel profileSettingsPanel;
    private JButton settingButton;
    private JButton socialButton;
    private JButton profileButton;
    private JButton gameLibraryButton;

    public ProfileSettingsScene(Window window) {
        initializeComponents(window);
        setupListeners(window);
    }

    private void initializeComponents(Window window) {
        profileSettingsPanel = new JPanel();
        profileSettingsPanel.setBounds(0, 0, window.getWidth(), window.getHeight());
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

        window.add(profileSettingsPanel);
    }

    private void setupListeners(Window window) {
        settingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profileSettingsPanel.setVisible(false);
                new ProfileSettingsScene((GUI.Window) window); // TODO Temporary panel switch method remove later.
            }
        });

        socialButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profileSettingsPanel.setVisible(false);
                new ProfileSocialScene((GUI.Window) window); // TODO Temporary panel switch method remove later.
            }
        });

        profileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profileSettingsPanel.setVisible(false);
                new ProfileHomepageScene((GUI.Window) window); // TODO Temporary panel switch method remove later.
            }
        });

        gameLibraryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                profileSettingsPanel.setVisible(false);
                new GameLibraryScene(window); // TODO Temporary panel switch method remove later.
            }
        });
    }
}
