package GUI;

import javax.smartcardio.Card;
import javax.swing.*;
import java.awt.*;

abstract class Scene extends JPanel {
//    public Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    public Scene() {
        setSize(Toolkit.getDefaultToolkit().getScreenSize());
    }
}
