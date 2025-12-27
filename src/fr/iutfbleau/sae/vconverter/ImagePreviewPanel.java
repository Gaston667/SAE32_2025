package fr.iutfbleau.sae.vconverter;
 
import java.awt.image.BufferedImage;
import javax.swing.JPanel;
import java.awt.*;
 /**
 * Le panneau d’aperçu de l’image.
 *
 * <p>
 *  Ce panneau affiche un aperçu de l’image en cours de conversion.
 * </p>
 */


public class ImagePreviewPanel extends JPanel {

    private BufferedImage image;

    // je donne une taille préférée au panel
    public ImagePreviewPanel() {
        this.setPreferredSize(new Dimension(600, 800));
        this.setMinimumSize(new Dimension(600, 800));
    }


    public void setImage(BufferedImage img) {
        this.image = img;
        repaint();
        
    }

    @Override
    protected void paintComponent(Graphics pinceau) {
        // Appel de la méthode parente pour effacer l'arrière-plan
        super.paintComponent(pinceau);

        if (image == null) {
            return;
        }

        // Recuperer les dimensions du panel pour centrer l'image
        int panelWidth = this.getWidth();
        int panelHeight = this.getHeight();

        // Recuperer les dimensions de l'image
        int imgWidth = image.getWidth();
        int imgHeight = image.getHeight();

        // Je calcule le facteur du reduction (si l'image est trop grande) en gros le dezoom
        double scale = Math.min(
            (double) panelWidth / imgWidth,
            (double) panelHeight / imgHeight
        );

        // Si l'image est plus petite que le panel, on ne la redimensionne pas donc scale = 1
        if (scale > 1.0) {
            scale = 1.0;
        }

        // je recalcule les dimensions de l'image à dessiner
        int drawWidth = (int) (imgWidth * scale);
        int drawHeight = (int) (imgHeight * scale);
        
        // Centrage de l'image dans le panel
        int x = (panelWidth - drawWidth) / 2;
        int y = (panelHeight - drawHeight) / 2;

        Graphics2D pinceau2D = (Graphics2D) pinceau;
        pinceau2D.setRenderingHint(
            RenderingHints.KEY_INTERPOLATION,
            RenderingHints.VALUE_INTERPOLATION_BILINEAR
        );

        pinceau2D.drawImage(image, x, y, drawWidth, drawHeight, this);
    }
}