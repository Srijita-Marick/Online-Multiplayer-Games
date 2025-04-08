package GUI;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.util.ArrayList;

public class AvatarSelectScene extends Scene {
    private JPanel avatarsPanel = new JPanel();
    private JScrollPane avatarsScrollPane = new JScrollPane();
    private ArrayList<String> avatarsNames = new ArrayList<>();

    private JFrame avatarSelectFrame;

    public AvatarSelectScene(JFrame frame) {
        avatarsNames.add("GreenSnorkelAvatar");
        avatarsNames.add("BlueSnorkelAvatar");
        avatarsNames.add("FishAvatarTest");
        avatarsNames.add("StarfishAvatarTest");
        avatarsNames.add("StarfishAvatarTest");
        avatarsNames.add("StarfishAvatarTest");
        avatarsNames.add("StarfishAvatarTest");
        avatarsNames.add("StarfishAvatarTest");
        avatarsNames.add("StarfishAvatarTest");

        avatarSelectFrame = frame;
        avatarSelectFrame.add(this);

        initializeComponents();
        setupListeners();
    }

    @Override
    protected void initializeComponents() {
        setBackground(CustomColor.BLUE_2);
        setLayout(new BorderLayout());

        avatarsPanel.setBackground(CustomColor.BLUE_1);
        avatarsPanel.setLayout(new GridLayout(0, 4, (int) (this.getWidth() * 0.01), (int) (this.getWidth() * 0.01)));

        for (String name: avatarsNames) {
            JButton gameButton = createButton(name);
            avatarsPanel.add(gameButton);
        }

        avatarsScrollPane = new JScrollPane(avatarsPanel);
        avatarsScrollPane.setBackground(CustomColor.BLUE_2);
        avatarsScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        avatarsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        avatarsScrollPane.setBorder(new BevelBorder(1, CustomColor.DARK_BLUE_2, CustomColor.DARK_BLUE_1));
        editUIComponents();

        add(avatarsScrollPane, BorderLayout.CENTER);
    }

    @Override
    protected void assignImages() {
        try {
            for (Component component : avatarsPanel.getComponents()) {
                JButton button = (JButton) component;
                button.setIcon(getButtonImage( "avatars/" + button.getName() + ".png", button.getWidth(), button.getHeight()));
                // TODO buttons are messed up because of GameScene UI code alterations.
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    @Override
    protected void resizeComponents() {
        int numCols = 4;
        int buttonSize = (int) ((double) this.getWidth() / numCols - avatarsScrollPane.getVerticalScrollBar().getWidth());
        for (Component button : avatarsPanel.getComponents()) {
            if (button instanceof JButton) {
                button.setPreferredSize(new Dimension(buttonSize, buttonSize));
                button.revalidate();
            }
        }

        avatarsPanel.setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.01), (int) (this.getWidth() * 0.01), (int) (this.getHeight() * 0.10), 0));
    }

    @Override
    protected void setupListeners() {

    }

    private void editUIComponents() {
        avatarsScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        avatarsScrollPane.getVerticalScrollBar().setBlockIncrement(32);

        avatarsScrollPane.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = CustomColor.DARK_BLUE_1; // the bar that moves
                this.trackColor = CustomColor.BLUE_1; // the track for the bar
            }
            @Override
            protected JButton createDecreaseButton(int orientation) {
                // Remove the bottom button of scroll bar
                return setButtonSizeZero();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                // Remove the top button of scroll bar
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

