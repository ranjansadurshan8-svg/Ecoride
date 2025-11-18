package ecoride.ui;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class BackgroundPanel extends JPanel {

    private Image backgroundImage;

    /** Default constructor (loads login image by default if needed) */
    public BackgroundPanel() {
        this("login_bg.png"); // fallback image, change if you want
    }

    /** Constructor that accepts an image file name (from /assets/) */
    public BackgroundPanel(String imageName) {
        try {
            // Load image from /assets folder
            java.net.URL imgURL = getClass().getResource("/assets/" + imageName);

            if (imgURL != null) {
                backgroundImage = new ImageIcon(imgURL).getImage();
                System.out.println("Loaded background: /assets/" + imageName);
            } else {
                backgroundImage = null;
                System.err.println("ERROR: Image not found → /assets/" + imageName);
            }

        } catch (Exception ex) {
            backgroundImage = null;
            System.err.println("ERROR loading background image: " + ex);
        }

        setOpaque(false); // allow transparency so UI components show above
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (backgroundImage != null) {
            // Draw image stretched to panel size
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
