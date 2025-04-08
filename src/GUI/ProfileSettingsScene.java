package GUI;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProfileSettingsScene extends Scene {

    public ProfileSettingsScene() {
        initializeComponents();
        setupListeners();
    }

    @Override
    protected void initializeComponents() {
        setBackground(CustomColor.BLUE_2);
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder((int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02), (int) (this.getHeight() * 0.02), (int) (this.getWidth() * 0.02)));

        initializeMenuButtons();
        settingsButton.setBorder(new LineBorder(CustomColor.DARK_BLUE_2, 3));

        add(buttonPanel, BorderLayout.NORTH);
    }

    @Override
    protected void assignImages() {
        try {
            addMenuButtonImages();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    @Override
    protected void resizeComponents() {

    }

    @Override
    protected void setupListeners() {
        setupMenuButtonListeners();
    }




}
