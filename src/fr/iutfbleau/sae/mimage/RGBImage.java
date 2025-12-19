package    fr.iutfbleau.sae;

import java.awt.*;
import java.io.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class RGBImage {

    public BufferedImage chargementDeImage(File f){
        //verification si le fichier contient quelque chose, si il est exesistant et si c'est un fichier "normal" d'apres la javadoc.
        if (f == null || !f.exists() || !f.isFile()) {
            return null;
        }
        BufferedImage image;
        try {
            image = ImageIO.read(f);
        } catch (IOExeption e){
            return null;
        }
        return image;
//a completer encore
    }
}