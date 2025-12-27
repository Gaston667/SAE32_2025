package fr.iutfbleau.sae.vconverter;
 
import java.awt.image.BufferedImage;
import javax.swing.JPanel;
 
 /**
 * Le panneau d’aperçu de l’image.
 *
 * <p>
 *  Ce panneau affiche un aperçu de l’image en cours de conversion.
 * </p>
 */


public class ImagePreviewPanel extends JPanel {

    private BufferedImage image;

    public ImagePreviewPanel() {
        // constructeur vide pour l'instant
    }

    public void setImage(BufferedImage img) {
        this.image = img;
        repaint();
        
    }

    @Override
    protected void paintComponent(java.awt.Graphics g) {
        super.paintComponent(g);
        if (image != null) {
            // Dessiner l'image centrée dans le panneau
            int x = (getWidth() - image.getWidth()) / 2;
            int y = (getHeight() - image.getHeight()) / 2;
            g.drawImage(image, x, y, this);
        }
    }
}