package GUI;

import javax.swing.*;
import java.awt.*;

public class Window extends JFrame {
    public Window() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setBounds(0, 0, screenSize.width, screenSize.height);
        this.setTitle("OMG!");
        this.setResizable(false);
        this.setVisible(true);

        //new ExampleScene(this); //Comment If not looking at an example
        new LoginScene(this); //Uncomment for program to work.

    }
}
