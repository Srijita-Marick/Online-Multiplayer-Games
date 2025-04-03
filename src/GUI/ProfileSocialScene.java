package GUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.*;

import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class ProfileSocialScene extends Scene {
    // TODO remove magic numbers :(

    private JPanel profileSocialPanel;
    private JButton lookUpPlayerButton;
    private JFrame playerSearchWindow;
    private JButton settingButton;
    private JButton socialButton;
    private JButton profileButton;
    private JButton gameLibraryButton;

    public ProfileSocialScene(Window window) {
        initializeComponents(window);
        setupListeners(window);
    }

    // TODO close this window if you move off the social scene with userSearchWindow.dispose(); may need to check if null in case it's not open
    // TODO consider error handling for opening up missing images

    private void initializeComponents(Window window) {
        profileSocialPanel = new JPanel();
        profileSocialPanel.setBounds(0, 0, window.getWidth(), window.getHeight());
        profileSocialPanel.setBackground(CustomColor.BLUE_2);
        profileSocialPanel.setLayout(null);

        ImageIcon originalImage = new ImageIcon("src/GUI/images/ProfileAddFriendButton.png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) (window.getWidth() * 0.06), (int) (window.getWidth() * 0.06), Image.SCALE_SMOOTH));
        lookUpPlayerButton = new JButton(resizedImage);
        lookUpPlayerButton.setBounds((int) (window.getWidth() * 0.5), (int) (window.getHeight() * 0.1), (int) (window.getWidth() * 0.06), (int) (window.getWidth() * 0.06));

        settingButton = new JButton();
        settingButton.setBounds((int) (profileSocialPanel.getWidth() * 0.925), (int) (profileSocialPanel.getHeight() * 0.025), (int) (profileSocialPanel.getWidth() * 0.05), (int) (profileSocialPanel.getWidth() * 0.05));
        ImageIcon settingButtonImage = new ImageIcon("src/GUI/images/SettingButton.png");
        ImageIcon resizedSettingButtonImage = new ImageIcon(settingButtonImage.getImage().getScaledInstance(settingButton.getWidth(), settingButton.getHeight(), Image.SCALE_SMOOTH));
        settingButton.setIcon(resizedSettingButtonImage);

        socialButton = new JButton();
        socialButton.setBounds((int) (profileSocialPanel.getWidth() * 0.87), (int) (profileSocialPanel.getHeight() * 0.025), (int) (profileSocialPanel.getWidth() * 0.05), (int) (profileSocialPanel.getWidth() * 0.05));
        ImageIcon socialButtonImage = new ImageIcon("src/GUI/images/SocialButton.png");
        ImageIcon resizedSocialButtonImage = new ImageIcon(socialButtonImage.getImage().getScaledInstance(socialButton.getWidth(), socialButton.getHeight(), Image.SCALE_SMOOTH));
        socialButton.setIcon(resizedSocialButtonImage);
        socialButton.setBorder(BorderFactory.createLineBorder(CustomColor.WHITE_2, 3));

        profileButton = new JButton();
        profileButton.setBounds((int) (profileSocialPanel.getWidth() * 0.815), (int) (profileSocialPanel.getHeight() * 0.025), (int) (profileSocialPanel.getWidth() * 0.05), (int) (profileSocialPanel.getWidth() * 0.05));
        ImageIcon profileButtonImage = new ImageIcon("src/GUI/images/ProfileButton.png");
        ImageIcon resizedProfileButtonImage = new ImageIcon(profileButtonImage.getImage().getScaledInstance(profileButton.getWidth(), profileButton.getHeight(), Image.SCALE_SMOOTH));
        profileButton.setIcon(resizedProfileButtonImage);


        gameLibraryButton = new JButton();
        gameLibraryButton.setBounds((int) (profileSocialPanel.getWidth() * 0.760), (int) (profileSocialPanel.getHeight() * 0.025), (int) (profileSocialPanel.getWidth() * 0.05), (int) (profileSocialPanel.getWidth() * 0.05));
        ImageIcon gameLibraryButtonImage = new ImageIcon("src/GUI/images/GameLibraryButton.png");
        ImageIcon resizedGameLibraryButtonImage = new ImageIcon(gameLibraryButtonImage.getImage().getScaledInstance(gameLibraryButton.getWidth(), gameLibraryButton.getHeight(), Image.SCALE_SMOOTH));
        gameLibraryButton.setIcon(resizedGameLibraryButtonImage);


        profileSocialPanel.add(settingButton);
        profileSocialPanel.add(socialButton);
        profileSocialPanel.add(profileButton);
        profileSocialPanel.add(gameLibraryButton);

        profileSocialPanel.add(lookUpPlayerButton);
        window.add(profileSocialPanel);
    }

    private void setupListeners(Window window) {
        settingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();
                }

                profileSocialPanel.setVisible(false);
                new ProfileSettingsScene((GUI.Window) window); // TODO Temporary panel switch method remove later.
            }
        });

        socialButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();
                }

                profileSocialPanel.setVisible(false);
                new ProfileSocialScene((GUI.Window) window); // TODO Temporary panel switch method remove later.
            }
        });

        profileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();
                }

                profileSocialPanel.setVisible(false);
                new ProfileHomepageScene((GUI.Window) window); // TODO Temporary panel switch method remove later.
            }
        });

        gameLibraryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();
                }

                profileSocialPanel.setVisible(false);
                new GameLibraryScene(window); // TODO Temporary panel switch method remove later.
            }
        });

        lookUpPlayerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();
                }

                playerSearchWindow = new JFrame();
                playerSearchWindow.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
                playerSearchWindow.setBounds((int) (window.getWidth() * 0.25), (int) (window.getHeight() * 0.25), (int) (window.getWidth() * 0.5), (int) (window.getHeight() * 0.5));
                playerSearchWindow.setTitle("Player Search");
                playerSearchWindow.setResizable(false);
                playerSearchWindow.setVisible(true);
                playerSearchWindow.requestFocusInWindow();

                new PlayerSearchScene(playerSearchWindow);
            }
        });
    }
    

    /**
     * Replaces built in scrollbar with custom one.
     */
    private JScrollPane editUIComponents(JScrollPane scrollPane) {
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setBlockIncrement(32);

        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = CustomColor.DARK_BLUE_1; // the bar that moves
                this.trackColor = CustomColor.BLUE_1; // the track for the bar
                this.scrollBarWidth = (int) (scrollPane.getWidth() * 0.03);
            }
            @Override
            protected JButton createDecreaseButton(int orientation) {
                // Remove the bottom button of scroll panel
                return setButtonSizeZero();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                // Remove the top button of scroll panel
                return setButtonSizeZero();
            }

            private JButton setButtonSizeZero() {
                // Set the button size to 0 so it essentially dne
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                return button;
            }
        });
        return scrollPane;
    }

}
