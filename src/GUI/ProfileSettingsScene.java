package GUI;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

/**
 * Displays UI components for editing a players profile.
 */
public class ProfileSettingsScene extends Scene {

    public ProfileSettingsScene() {
        initializeComponents();
        setupListeners();
    }

    /**
     * Initializes the base information of components.
     */
    @Override
    protected void initializeComponents() {
        setBackground(CustomColor.BLUE_2);
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02), (int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02)));

        initializeMenuButtons();
        settingsButton.setBorder(new LineBorder(CustomColor.DARK_BLUE_2, 3));

        add(buttonPanel, BorderLayout.NORTH);
    }

    /**
     * Assigns images to components.
     */
    @Override
    protected void assignImages() {
        try {
            addMenuButtonImages();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    /**
     * Resize components not already resized by a layout.
     */
    @Override
    protected void resizeComponents() {

    }

    /**
     * Adds specific listeners to components.
     */
    @Override
    protected void setupListeners() {
        setupMenuButtonListeners();
    }
}
