package GUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProfileScene extends Scene {

    // TODO remove magic numbers :(

    private JPanel profilePanel;
    private JButton profileImage;
    private JTextField userNameArea;
    private JScrollPane friendsScrollPane;
    private JPanel friendsPanel;
    private JScrollPane userStatsScrollPane;
    private JPanel userStatsPanel;

    private int friendCount = 100; // TODO need friend count passed to this

    public ProfileScene(Window window) {
        initializeComponents(window);
        setupListeners(window);
    }

    private void initializeComponents(Window window) {
        profilePanel.setBounds(0, 0, window.getWidth(), window.getHeight());
        profilePanel.setBackground(CustomColor.BLUE_2);
        profilePanel.setLayout(null);

        ImageIcon originalImage = new ImageIcon("src/GUI/images/CurrentUserProfileImage.png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) (profilePanel.getWidth() * 0.20), (int) (profilePanel.getWidth() * 0.20), Image.SCALE_SMOOTH));
        profileImage = new JButton(resizedImage);
        profileImage.setBounds((int) (profilePanel.getWidth() * 0.40), (int) (profilePanel.getHeight() * 0.02), (int) (profilePanel.getWidth() * 0.20), (int) (profilePanel.getWidth() * 0.20));
        profileImage.setFocusable(false);
        profileImage.setName("profileButton");

        userNameArea = new JTextField();
        userNameArea.setBounds((int) (profilePanel.getWidth() * 0.40), (int) (profilePanel.getHeight() * 0.40), (int) (profilePanel.getWidth() * 0.20), (int) (profilePanel.getHeight() * 0.05));
        userNameArea.setBackground(CustomColor.BLUE_1);
        userNameArea.setBorder(null);
        userNameArea.setFont(new Font("Comic Sans MS", Font.PLAIN, (int) (userNameArea.getHeight() * 0.65))); // TODO choose and set the font
        userNameArea.setHorizontalAlignment(SwingConstants.CENTER);
        userNameArea.setText("Current User"); // TODO track current user
        userNameArea.setForeground(Color.BLACK);
        userNameArea.setFocusable(false);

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

        displayFriends(window);

        createUIComponents();

        profilePanel.add(userStatsScrollPane);
        profilePanel.add(friendsScrollPane);
        profilePanel.add(userNameArea);
        profilePanel.add(profileImage);
        window.add(profilePanel);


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
                System.out.println(profileImage.getName());
            }
        });
    }



    /**
     * Replaces built in scrollbar with custom one.
     */
    private void createUIComponents() {
        // TODO make it so it passes in a pane and then returns it rather than individually editing each pane
        friendsScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        friendsScrollPane.getVerticalScrollBar().setBlockIncrement(32);

        friendsScrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = CustomColor.DARK_BLUE_1; // the bar that moves
                this.trackColor = CustomColor.BLUE_1; // the track for the bar
                this.scrollBarWidth = (int) (friendsScrollPane.getWidth() * 0.03);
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

        userStatsScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        userStatsScrollPane.getVerticalScrollBar().setBlockIncrement(32);

        userStatsScrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = CustomColor.DARK_BLUE_1; // the bar that moves
                this.trackColor = CustomColor.BLUE_1; // the track for the bar
                this.scrollBarWidth = (int) (userStatsScrollPane.getWidth() * 0.03);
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
    }

}
