package GUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

public class ProfileHomepageScene extends Scene {

    // TODO remove magic numbers :(
    // TODO as profile if char limit for names

    private JPanel profileHomepagePanel;
    private JButton profileImage;
    private JTextField userNameArea;
    private JScrollPane friendsScrollPane;
    private JPanel friendsPanel;
    private JScrollPane userStatsScrollPane;
    private JPanel userStatsPanel;

    private JFrame avatarSelectWindow;

    private int friendCount = 50; // TODO need friend count passed to this

    public ProfileHomepageScene(Window window) {
        initializeComponents(window);
        setupListeners(window);
    }

    private void initializeComponents(Window window) {
        profileHomepagePanel = new JPanel();
        profileHomepagePanel.setBounds(0, 0, window.getWidth(), window.getHeight());
        profileHomepagePanel.setBackground(CustomColor.BLUE_2);
        profileHomepagePanel.setLayout(null);

        ImageIcon originalImage = new ImageIcon("src/GUI/images/CurrentUserProfileImage.png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) (profileHomepagePanel.getWidth() * 0.15), (int) (profileHomepagePanel.getWidth() * 0.15), Image.SCALE_SMOOTH));
        profileImage = new JButton(resizedImage);
        profileImage.setBounds((int) (profileHomepagePanel.getWidth() * 0.05), (int) (profileHomepagePanel.getHeight() * 0.02), (int) (profileHomepagePanel.getWidth() * 0.15), (int) (profileHomepagePanel.getWidth() * 0.15));
        profileImage.setFocusable(false);
        profileImage.setName("profileButton");

        userNameArea = new JTextField();
        userNameArea.setBounds((int) (profileHomepagePanel.getWidth() * 0.05), (int) (profileHomepagePanel.getHeight() * 0.05 + profileImage.getHeight()), (int) (profileHomepagePanel.getWidth() * 0.20), (int) (profileHomepagePanel.getHeight() * 0.05));
        userNameArea.setBackground(CustomColor.BLUE_1);
        userNameArea.setBorder(null);
        userNameArea.setFont(new Font("Comic Sans MS", Font.PLAIN, (int) (userNameArea.getHeight() * 0.65))); // TODO choose and set the font
        userNameArea.setHorizontalAlignment(SwingConstants.CENTER);
        userNameArea.setText("Current User"); // TODO track current user
        userNameArea.setForeground(Color.BLACK);
        userNameArea.setFocusable(false);

        /*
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


        double friendsPanelHeight = (int) (window.getHeight() * 0.40 * 0.1288 * friendCount); // 0.13 to account for each row doesn't work properly idk why but 0.1288 does.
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
        */
        //createUIComponents();

        //profileHomepagePanel.add(userStatsScrollPane);
        //profileHomepagePanel.add(friendsScrollPane);
        profileHomepagePanel.add(userNameArea);
        profileHomepagePanel.add(profileImage);
        window.add(profileHomepagePanel);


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
        profileImage.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (avatarSelectWindow != null) {
                    avatarSelectWindow.dispose();
                }

                avatarSelectWindow = new JFrame();
                avatarSelectWindow.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
                avatarSelectWindow.setBounds((int) (window.getWidth() * 0.25), (int) (window.getHeight() * 0.25), (int) (window.getWidth() * 0.5), (int) (window.getHeight() * 0.5));
                avatarSelectWindow.setTitle("Avatar Select");
                avatarSelectWindow.setResizable(false);
                avatarSelectWindow.setVisible(true);
                avatarSelectWindow.requestFocusInWindow();

                new avatarSelectScene(avatarSelectWindow);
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
