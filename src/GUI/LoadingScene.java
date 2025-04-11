package GUI;

import networking.Client;

import javax.swing.*;
import java.awt.*;

public class LoadingScene extends Scene {
    public LoadingScene(Client client) {
        super(client);
    }

    @Override
    protected void initializeComponents() {
        ImageIcon loadingIcon = new ImageIcon("resources/UnderTheSea.png");
        JLabel loadingLabel = new JLabel(loadingIcon);
        add(loadingLabel, BorderLayout.CENTER);
    }

    @Override
    protected void resizeComponents() {

    }

    @Override
    protected void updateScene() {

    }

    @Override
    protected void setupListeners() {

    }

    @Override
    protected void assignImages() {

    }
}
