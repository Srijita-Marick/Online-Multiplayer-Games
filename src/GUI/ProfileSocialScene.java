package GUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class ProfileSocialScene extends Scene {

    // TODO remove magic numbers :(
    // TODO replace user with player



    private JPanel profileSocialPanel;
    private JScrollPane friendsScrollPane;
    private JPanel friendsPanel;
    private JScrollPane userStatsScrollPane;
    private JPanel userStatsPanel;
    private JButton addFriendButton;

    private JFrame playerSearchWindow;

    private int friendCount = 50; // TODO need friend count passed to this

    public ProfileSocialScene(Window window) {
        initializeComponents(window);
        setupListeners(window);
    }


    //
    //
    //
    //TODO close this window if you move off the social scene with userSearchWindow.dispose(); may need to check if null in case it's not open
    //
    //
    //

    private void initializeComponents(Window window) {
        profileSocialPanel = new JPanel();
        profileSocialPanel.setBounds(0, 0, window.getWidth(), window.getHeight());
        profileSocialPanel.setBackground(CustomColor.BLUE_2);
        profileSocialPanel.setLayout(null);


        ImageIcon originalImage = new ImageIcon("src/GUI/images/ProfileAddFriendButton.png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) (window.getWidth() * 0.06), (int) (window.getWidth() * 0.06), Image.SCALE_SMOOTH));

        addFriendButton = new JButton(resizedImage);
        addFriendButton.setBounds((int) (window.getWidth() * 0.5), (int) (window.getHeight() * 0.1), (int) (window.getWidth() * 0.06), (int) (window.getWidth() * 0.06));
/*



        double friendsPanelHeight = (int) (window.getHeight() * 0.40 * 0.13 * friendCount);
        friendsPanel = new JPanel();
        friendsPanel.setBackground(CustomColor.BLUE_1);
        friendsPanel.setLayout(null);
        friendsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        friendsPanel.setPreferredSize(new Dimension(0, (int) friendsPanelHeight));

        friendsScrollPane = new JScrollPane(friendsPanel);
        friendsScrollPane.setBorder(null);
        friendsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        friendsScrollPane.setBounds((int) (window.getWidth() * 0.65), (int) (window.getHeight() * 0.50), (int) (window.getWidth() * 0.30), (int) (window.getHeight() * 0.40));
        friendsScrollPane = editUIComponents(friendsScrollPane);

        displayFriends(window);

double userStatsPanelHeight = window.getHeight();
        userStatsPanel = new JPanel();
        userStatsPanel.setBackground(CustomColor.BLUE_1);
        userStatsPanel.setLayout(null);
        userStatsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        userStatsPanel.setPreferredSize(new Dimension(0, (int) userStatsPanelHeight));

        userStatsScrollPane = new JScrollPane(userStatsPanel);
        userStatsScrollPane.setBorder(null);
        userStatsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        userStatsScrollPane.setBounds((int) (window.getWidth() * 0.05), (int) (window.getHeight() * 0.50), (int) (window.getWidth() * 0.30), (int) (window.getHeight() * 0.40));
        userStatsScrollPane = editUIComponents(userStatsScrollPane);
        profileSocialPanel.add(userStatsScrollPane);

        profileSocialPanel.add(friendsScrollPane);
*/



        profileSocialPanel.add(addFriendButton);



        window.add(profileSocialPanel);


    }












    private void displayFriends(Window window) {
        for (int i = 0; i < friendCount; i++) {
            initializeFriendInfoPanel(window, i, "friend username " + i);
        }

    }

    private void initializeFriendInfoPanel(Window window, int friendNum, String username) {
        JPanel friendInfoPanel = new JPanel();
        friendInfoPanel.setLayout(null);
        friendInfoPanel.setBounds(0, (int) (friendsScrollPane.getHeight() * 0.13) * friendNum, friendsScrollPane.getWidth(), (int) (friendsScrollPane.getHeight() * 0.125));
        friendInfoPanel.setBackground(CustomColor.GREEN_2);

        ImageIcon originalImage = new ImageIcon("src/GUI/images/FriendProfileImage.png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) (friendsScrollPane.getHeight() * 0.125), (int) (friendsScrollPane.getHeight() * 0.125), Image.SCALE_SMOOTH));

        JButton friendPFP = new JButton(resizedImage);
        friendPFP.setBounds(0, 0, (int) (friendsScrollPane.getHeight() * 0.125), (int) (friendsScrollPane.getHeight() * 0.125));
        friendPFP.setBorder(null);
        friendPFP.setFocusable(false);

        JTextField friendUsername = new JTextField();
        friendUsername.setBounds((int) (friendsScrollPane.getHeight() * 0.13), 0, (int) (friendsScrollPane.getWidth() * 0.70), (int) (friendsScrollPane.getHeight() * 0.125));
        friendUsername.setBackground(CustomColor.GREEN_2);
        friendUsername.setForeground(Color.BLACK);
        friendUsername.setBorder(null);
        friendUsername.setFont(new Font("Comic Sans MS", Font.PLAIN, (int) (friendUsername.getHeight() * 0.50))); // TODO choose and set the font
        friendUsername.setText(username);
        friendUsername.setHorizontalAlignment(SwingConstants.CENTER);
        friendUsername.setFocusable(false);

        JButton challengeFriend = new JButton();
        challengeFriend.setBackground(CustomColor.GREEN);
        challengeFriend.setBounds((int) ((int) (friendsScrollPane.getHeight() * 0.120 * 2) + (friendsScrollPane.getWidth() * 0.625)), 0, (int) (friendsScrollPane.getHeight() * 0.125), (int) (friendsScrollPane.getHeight() * 0.125));
        challengeFriend.setFocusable(false);

        JButton removeFriend = new JButton();
        removeFriend.setBackground(CustomColor.RED);
        removeFriend.setBounds((int) ((int) (friendsScrollPane.getHeight() * 0.120 * 3) + (friendsScrollPane.getWidth() * 0.625)), 0, (int) (friendsScrollPane.getHeight() * 0.125), (int) (friendsScrollPane.getHeight() * 0.125));
        removeFriend.setFocusable(false);

        friendInfoPanel.add(friendPFP);
        friendInfoPanel.add(friendUsername);
        friendInfoPanel.add(challengeFriend);
        friendInfoPanel.add(removeFriend);

        friendsPanel.add(friendInfoPanel);
    }



    private void setupListeners(Window window) {
        addFriendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //new ProfilePlayerSearchScene(window, profileSocialPanel);

                if (playerSearchWindow != null) {
                    playerSearchWindow.dispose();
                }


                playerSearchWindow = new JFrame();
                playerSearchWindow.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
                playerSearchWindow.setBounds((int) (window.getWidth() * 0.25), (int) (window.getHeight() * 0.25), (int) (window.getWidth() * 0.5), (int) (window.getHeight() * 0.5));
                playerSearchWindow.setTitle("Search");
                playerSearchWindow.setResizable(false);
                playerSearchWindow.setVisible(true);
                //
                 //
                 //
                //TODO close this window if you move off the social scene with userSearchWindow.dispose();
                //
                 //
                 //
                new ProfilePlayerSearchScene(playerSearchWindow);
            }
        });
    }



    /**
     * Replaces built in scrollbar with custom one.
     */
    private JScrollPane editUIComponents(JScrollPane scrollPane) {
        // TODO make it so it passes in a pane and then returns it rather than individually editing each pane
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
