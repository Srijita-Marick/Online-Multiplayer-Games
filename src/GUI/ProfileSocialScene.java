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

    private int friendCount = 10; // Temp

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

        profileSocialPanel.add(lookUpPlayerButton);

        window.add(profileSocialPanel);
    }

    private void setupListeners(Window window) {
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

                new ProfilePlayerSearchScene(playerSearchWindow);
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
