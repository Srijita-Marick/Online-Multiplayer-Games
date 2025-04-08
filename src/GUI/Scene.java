package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public abstract class Scene extends JPanel {
//    public Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

    public Scene() {
        setSize(Toolkit.getDefaultToolkit().getScreenSize());
        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
//                System.out.println("Resized " + e.getComponent().getWidth() + " " + e.getComponent().getHeight());
                resizeComponents();

            }
        });
        setLayout(new GridLayout(1, 1));
    }

    /**
     * Gets the dimension of the application window. (when JFrame)
     * @return the size of the content pane of the top level JFrame.
     */
    protected Dimension getTopLevelAncestorDimension() {
        JFrame ancestor = (JFrame) getTopLevelAncestor();
        Container c = ancestor.getContentPane();
        return c.getSize();
    }

    /**
     * Call this method to swap to one of the other scenes.
     * <br>
     * This method should be used in some action listener. E.g., for a button or keyboard input.
     * @param title a String constant representing the title of the scene to swap to.
     *              <br>(Use constants declared in Window)
     */
    protected void swapScene(String title) {
        JFrame parent = (JFrame) getTopLevelAncestor();
        Container c = parent.getContentPane();
        CardLayout cl = (CardLayout) c.getLayout();
        cl.show(c, title);
    }

    /**
     * Method for initializing the components of a scene.
     * <p>
     *
     * </p>
     * Some of the scenes had this method, and it seemed like a nice way to split up some of the code so it is more readable.
     */
    protected abstract void initializeComponents();

    /**
     * Method for initializing the listeners for a scene.
     * <p>
     *
     * </p>
     * Some of the scenes had this method, and it seemed like a nice way to split up some of the code so it is more readable.
     */
    protected abstract void setupListeners();

    /**
     * Method for resizing the components for a scene.
     * <p>
     *
     * </p>
     */
    protected abstract void resizeComponents();

    /*
    TODO: It would be good to add an abstract method for setting the size of scene components
     in relation to the result of getParent() or some constants when a parent is not available. (getParent() == null)
    Motivation: size cannot always be set on construction using the getParent() method,
    because a scene may not always have access to a parent reference, particularly not during initial construction.
    SO: if there were an updateSize() method or something of the like it would be helpful to call that method
    on componentResized events (see the addComponentListener chunk of code in the constructor for Scene above).
    And in the updateSize() method, it could check if there is a parent available, and if so,
    size and space the components in the scene in relation to that parent, and if no parent is available,
    size and space the components in the scene in relation to some constants.
     */
}
