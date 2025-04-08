package GUI;

import javax.swing.*;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

import static GUI.App.CURRENT_AVATAR;

public class AvatarSelectScene extends Scene {
    private JPanel avatarScenePanel;
    private JPanel avatarsPanel;
    private JScrollPane avatarScrollPane;

    private ArrayList<String> avatarsNames = new ArrayList<>();

    public AvatarSelectScene(JFrame avatarSelectWindow, JButton profileImageButton) {
        avatarsNames.add("GreenSnorkelAvatar");
        avatarsNames.add("BlueSnorkelAvatar");
        avatarsNames.add("FishAvatarTest");
        avatarsNames.add("StarfishAvatarTest");
        initializeComponents(avatarSelectWindow, profileImageButton);
        setupListeners(avatarSelectWindow, profileImageButton);
    }

    private void initializeComponents(JFrame playerSearchWindow, JButton profileImageButton) {
        avatarScenePanel = new JPanel();
        avatarScenePanel.setBounds(0, 0, playerSearchWindow.getWidth(), playerSearchWindow.getHeight());
        avatarScenePanel.setBackground(CustomColor.BLUE_2);
        avatarScenePanel.setLayout(null);

        int avatarsPanelHeight = (int) ((int) (playerSearchWindow.getWidth() * 0.96) * (0.075 + (0.325 * (Math.ceil((double) avatarsNames.size() / 3)))));
        avatarsPanel = new JPanel();
        avatarsPanel.setBackground(CustomColor.BLUE_1);
        avatarsPanel.setLayout(null);
        avatarsPanel.setPreferredSize(new Dimension(0, avatarsPanelHeight));

        avatarScrollPane = new JScrollPane(avatarsPanel);
        avatarScrollPane.setBorder(null);
        avatarScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        avatarScrollPane.setBounds((int) (playerSearchWindow.getWidth() * 0.01), 0, (int) (playerSearchWindow.getWidth() * 0.96), playerSearchWindow.getHeight()); // insets refers to title bar
        avatarScrollPane = editUIComponents(avatarScrollPane);

        avatarScenePanel.add(avatarScrollPane);
        addGameSelectButtons(profileImageButton);

        playerSearchWindow.add(avatarScenePanel);
    }

    private void setupListeners(JFrame playerSearchWindow, JButton profileImageButton) {

    }

    private void addGameSelectButtons(JButton profileImageButton) {
        ArrayList<JButton> avatarButtons = new ArrayList<>();

        double dimension = (double) avatarScrollPane.getWidth() * 0.3;

        for (int i = 0; i < avatarsNames.size(); i++) {
            JButton avatarSelectButton = createButton(avatarsNames.get(i),0.0, 0.0, dimension, dimension, profileImageButton);
            avatarsPanel.add(avatarSelectButton);
            avatarButtons.add(avatarSelectButton);
        }

        displayGameSelectButtons(avatarButtons);
    }

    private void displayGameSelectButtons(ArrayList<JButton> buttons) {
        double positionOffsetX = 0.025;
        double positionOffsetY = 0.025;
        double x = (double) avatarScrollPane.getWidth() * positionOffsetX;
        double y = (double) avatarScrollPane.getWidth() * positionOffsetY;

        for (int i = 0; i < buttons.size(); i++) {
            if (i % 3 == 0 && i > 0) {
                positionOffsetX = 0.025;
                x = (double) avatarScrollPane.getWidth() * positionOffsetX;
                positionOffsetY += 0.325;
                y = (double) avatarScrollPane.getWidth() * positionOffsetY;
            }

            buttons.get(i).setLocation((int) x, (int) y);
            buttons.get(i).setVisible(true);

            positionOffsetX += 0.325;
            x = (double) avatarScrollPane.getWidth() * positionOffsetX;
        }
    }

    public JButton createButton(String imageName, double x, double y, double width, double height, JButton profileImageButton) {
        ImageIcon originalImage = new ImageIcon("src/GUI/images/avatars/" + imageName + ".png");
        ImageIcon resizedImage = new ImageIcon(originalImage.getImage().getScaledInstance((int) width, (int) height, Image.SCALE_SMOOTH));
        JButton button = new JButton(resizedImage);
        button.setBounds((int) x, (int)y, (int) width, (int) height);
        button.setFocusable(false);
        button.setName(imageName);

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                CURRENT_AVATAR = new ImageIcon("src/GUI/images/avatars/" + imageName + ".png");
                ImageIcon resized = new ImageIcon(CURRENT_AVATAR.getImage().getScaledInstance(profileImageButton.getWidth(), profileImageButton.getWidth(), Image.SCALE_SMOOTH));
                profileImageButton.setIcon(resized);
            }
        });

        return button;
    }




    private JScrollPane editUIComponents(JScrollPane scrollPane) {
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getVerticalScrollBar().setBlockIncrement(32);

        scrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = CustomColor.DARK_BLUE_1; // the bar that moves
                this.trackColor = CustomColor.BLUE_1; // the track for the bar
                this.scrollBarWidth = (int) (scrollPane.getWidth() * 0.02);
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

    @Override
    protected void initializeComponents() {
        /*
        TODO: optional?
        to make code neater
         */
    }

    @Override
    protected void setupListeners() {
        /*
        TODO: optional?
        to make code neater
         */
    }

    @Override
    protected void assignImages() {

    }

    @Override
    protected void resizeComponents() {

    }
}

