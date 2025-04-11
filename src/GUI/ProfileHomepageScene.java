package GUI;

import networking.Client;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

import static javax.swing.WindowConstants.DISPOSE_ON_CLOSE;

/**
 * Displays UI components for the players homepage.
 */

public class ProfileHomepageScene extends Scene {
    private JPanel statsPanel = new JPanel();
    private JTextField statsField = new JTextField();
    private JPanel statsEntriesPanel = new JPanel();
    private JScrollPane statsScrollPane = new JScrollPane();

    private JPanel personalizedPanel = new JPanel();

    private JPanel titlePanel = new JPanel();
    private JButton avatarButton = new JButton();
    private JTextField usernameField = new JTextField();

    private JPanel profileBioPanel = new JPanel();
    private JTextField bioTextField = new JTextField();
    private JTextArea bioTextArea = new JTextArea();

    private JFrame avatarSelectWindow;

    private ArrayList<String> avatarsNames = new ArrayList<>();

    public ProfileHomepageScene(Client client) {
        super(client);
        initAvatars();
        initializeComponents();
        setupListeners();
    }

    /**
     * Initializes the base information of components
     */
    @Override
    protected void initializeComponents() {
        setBackground(CustomColor.BLUE_2);
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02), (int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02)));

        initializeMenuButtons();
        homepageButton.setBorder(new LineBorder(CustomColor.DARK_BLUE_2, 3));

        personalizedPanel.setLayout(new BorderLayout());

        titlePanel.setLayout(new FlowLayout());
        titlePanel.setBackground(CustomColor.BLUE_2);

        int buttonSize = (int) (this.getHeight() * 0.17);

        avatarButton = createButton("AvatarSelect", buttonSize, buttonSize);

        usernameField.setText(client.getUsername());
        usernameField.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.033)));
        usernameField.setFocusable(false);
        usernameField.setBorder(null);
        usernameField.setForeground(CustomColor.GREEN_1);
        usernameField.setBackground(CustomColor.BLUE_2);

        titlePanel.add(avatarButton);
        titlePanel.add(usernameField);

        bioTextField.setText("Bio");
        bioTextField.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.033)));
        bioTextField.setFocusable(false);
        bioTextField.setBorder(null);
        bioTextField.setForeground(CustomColor.GREEN_1);
        bioTextField.setBackground(CustomColor.BLUE_2);

        bioTextArea.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.02)));
        bioTextArea.setText(client.getBio());
        bioTextArea.setForeground(CustomColor.DARK_BLUE_1);
        bioTextArea.setBackground(CustomColor.WHITE_1);

        profileBioPanel.setLayout(new BorderLayout());
        profileBioPanel.add(bioTextArea, BorderLayout.CENTER);
        profileBioPanel.add(bioTextField, BorderLayout.NORTH);

        personalizedPanel.add(titlePanel, BorderLayout.NORTH);
        personalizedPanel.add(profileBioPanel);


        statsPanel.setBackground(CustomColor.BLUE_2);
        statsPanel.setLayout(new BorderLayout());
        statsPanel.setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02), 0, (int) (this.getWidth() * 0.02)));

        statsField.setText("Stats");
        statsField.setFont(new Font("", Font.PLAIN, (int) (this.getHeight() * 0.033)));
        statsField.setFocusable(false);
        statsField.setBorder(null);
        statsField.setForeground(CustomColor.GREEN_2);
        statsField.setBackground(CustomColor.BLUE_2);

        statsEntriesPanel.setBackground(CustomColor.BLUE_1);
        statsEntriesPanel.setLayout(new GridLayout(0, 3, (int) (this.getWidth() * 0.01), (int) (this.getWidth() * 0.01)));
        statsEntriesPanel.setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.01), (int) (this.getHeight() * 0.02), 0));

        statsScrollPane = new JScrollPane(statsEntriesPanel);
        statsScrollPane.setBackground(CustomColor.BLUE_2);
        statsScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        statsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        statsScrollPane.setBorder(new BevelBorder(1, CustomColor.DARK_BLUE_2, CustomColor.DARK_BLUE_1));
        editUIScrollPane(statsScrollPane);

        statsPanel.add(statsField, BorderLayout.NORTH);
        statsPanel.add(statsScrollPane, BorderLayout.CENTER);

        add(buttonPanel, BorderLayout.NORTH);
        add(personalizedPanel, BorderLayout.WEST);
        add(statsPanel, BorderLayout.CENTER);
    }

    /**
     * Resize components not already resized by a layout.
     */
    @Override
    protected void resizeComponents() {

    }

    @Override
    protected void updateScene() {

    }

    private void initAvatars() {
        avatarsNames.add("GreenSnorkelAvatar");
        avatarsNames.add("BlueSnorkelAvatar");
        avatarsNames.add("FishAvatar");
        avatarsNames.add("PenguinAvatar");
        avatarsNames.add("SharkAvatar");
        avatarsNames.add("TurtleAvatar");
        avatarsNames.add("StarfishAvatar");
        avatarsNames.add("WeirdFishAvatar");
        avatarsNames.add("AaaaaCat");
    }

    /**
     * Assigns images to components.
     */
    @Override
    public void assignImages() {
        try {
            addMenuButtonImages();
            avatarButton.setIcon(getButtonImage("avatars/" + avatarsNames.get(client.getAvatar()) + ".png", avatarButton.getWidth(), avatarButton.getHeight()));
        } catch (Exception e) {
            System.out.println(e);
        }
    }


    /**
     * Adds specific listeners to certain swing items
     */
    @Override
    protected void setupListeners() {
        setupMenuButtonListeners();

        bioTextArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER && bioTextArea.isFocusOwner()) {
                    try{
                        updateBio();
                    }
                    catch (RuntimeException exception){
                        JOptionPane.showMessageDialog(null, exception.getMessage(), "Error Occurred", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        libraryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (avatarSelectWindow != null) {
                    avatarSelectWindow.dispose();
                }

                updateBio();
            }
        });

        homepageButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (avatarSelectWindow != null) {
                    avatarSelectWindow.dispose();
                }

                updateBio();
            }
        });

        socialButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (avatarSelectWindow != null) {
                    avatarSelectWindow.dispose();
                }

                updateBio();
            }
        });

        settingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (avatarSelectWindow != null) {
                    avatarSelectWindow.dispose();
                }

                updateBio();
            }
        });

        avatarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (avatarSelectWindow != null) {
                    avatarSelectWindow.dispose();
                }
                setupAvatarSelectWindow();
                new AvatarSelectScene(avatarSelectWindow, client, avatarsNames, avatarButton);
            }
        });
    }

    /**
     * Creates a new window for selecting an avatar.
     */
    private void setupAvatarSelectWindow() {
        avatarSelectWindow = new JFrame();
        avatarSelectWindow.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        avatarSelectWindow.setBounds((int) (screenSize.getWidth() * 0.25), (int) (screenSize.getHeight() * 0.25), (int) (screenSize.getWidth() * 0.50), (int) (screenSize.getHeight() * 0.50));
        avatarSelectWindow.setTitle("Avatar Select");
        avatarSelectWindow.setResizable(false);
        avatarSelectWindow.setVisible(true);
        avatarSelectWindow.requestFocusInWindow();
    }

    /**
     * Calls client method to update bio.
     */
    private void updateBio() {
        String newBio = bioTextArea.getText();
        client.updateBio(newBio);
    }
}
