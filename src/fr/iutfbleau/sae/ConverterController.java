package fr.iutfbleau.sae;
import fr.iutfbleau.sae.mhuffman.CanonicalCode;
import fr.iutfbleau.sae.mhuffman.FrequencyTable;
import fr.iutfbleau.sae.mhuffman.HuffmanTree;
import fr.iutfbleau.sae.mimage.Pixel;
import fr.iutfbleau.sae.mimage.RGBImage;
import fr.iutfbleau.sae.vconverter.ConverterWindow;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Map;
import javax.imageio.ImageIO;

/**
 * Contrôleur pour la conversion d'images.
 * <p>
 * Cette classe gère le chargement des fichiers image et les opérations
 * de conversion associées. tel que
 * </p>
 *
 */
public class ConverterController {
    // Image convertie en RGBImage
    private RGBImage image;

    // Table de fréquences pour chaque composante
    private FrequencyTable frequencyTable;

    // Arbres de Huffman pour chaque composante
    private Map<Integer, String> abrHuffmanR;
    private Map<Integer, String> abrHuffmanG;
    private Map<Integer, String> abrHuffmanB;

    // Codes canoniques pour chaque composante
    private Map<Integer, String> canonRED;
    private Map<Integer, String> canonGREEN;
    private Map<Integer, String> canonBLUE;

    // La fenêtre du convertisseur
    private ConverterWindow fen;

    public ConverterController(ConverterWindow fen) {
        this.fen = fen;
    }


    // charger une image depuis un fichier avec bufferedImage et la convertir en RGBImage
    public void loadImage(String filepath) {
        File FI = new File(filepath);
        try{
            // Lire l'image avec BufferedImage
            BufferedImage buffimage =  ImageIO.read(FI);
            if (buffimage == null) {
                throw new IllegalArgumentException("Le fichier spécifié n'est pas une image valide.");
            }

            int w = buffimage.getWidth();
            int h = buffimage.getHeight();
            
            // Créer une RGBImage de la même taille
            this.image = new RGBImage(w, h);
            // remplir la RGBImage avec les pixels de BufferedImage
            for (int y = 0; y < h; y++) {
                for (int x = 0; x < w; x++) {
                    int rgb = buffimage.getRGB(x, y); // obtenir la valeur RGB du pixel
                    // Extraire les composantes R, G, B
                    int r = (rgb >> 16) & 0xFF; 
                    int g = (rgb >> 8) & 0xFF;
                    int b = rgb & 0xFF;
                    // Créer un pixel et l'ajouter à la RGBImage
                    this.image.setPixel(x, y, new Pixel(r, g, b));
                }
            }

            // Mettre à jour le GUI
            this.fen.setImagePreview(buffimage);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void computeFrequencies() {

        if (this.image == null) {
           System.err.println("Aucune image chargée pour le calcul des fréquences.");
           return;
        }

        this.frequencyTable = new FrequencyTable();
        this.frequencyTable.computeFromImage(this.image);

        // Mettre à jour le GUI avec les fréquences
        int[] freqR = this.frequencyTable.getRed();
        int[] freqG = this.frequencyTable.getGreen();
        int[] freqB = this.frequencyTable.getBlue();
        this.fen.setFrequencyTable(freqR, freqG, freqB);
    }


    public void computeHuffman() {
        
        if (this.frequencyTable == null) {
            System.err.println("Les fréquences ne sont pas encore calculées.");
            return;
        }

        // Génération des arbres de Huffman pour chaque composante et stockage des codes
        HuffmanTree arbreR = new HuffmanTree(this.frequencyTable.getRed());
        this.abrHuffmanR = arbreR.generateCodes();
        HuffmanTree arbreG = new HuffmanTree(this.frequencyTable.getGreen());
        this.abrHuffmanG = arbreG.generateCodes();
        HuffmanTree arbreB = new HuffmanTree(this.frequencyTable.getBlue());
        this.abrHuffmanB = arbreB.generateCodes();

        // Mettre à jour le GUI avec les codes de Huffman
        this.fen.setHuffmanTable(this.abrHuffmanR, this.abrHuffmanG, this.abrHuffmanB);
    }

    public void computeCanonical() {
        if (this.abrHuffmanR == null || this.abrHuffmanG == null || this.abrHuffmanB == null) {
            System.err.println("Les codes de Huffman doivent être générés d'abord.");
            return;
        }

        CanonicalCode codeCanoniques = new CanonicalCode();
        this.canonRED = codeCanoniques.generateCodes(this.abrHuffmanR);
        this.canonGREEN = codeCanoniques.generateCodes(this.abrHuffmanG);
        this.canonBLUE = codeCanoniques.generateCodes(this.abrHuffmanB);

        // Mettre à jour le GUI avec les codes canoniques
        this.fen.setCanonicalTable(this.canonRED, this.canonGREEN, this.canonBLUE);

    }


    public void saveAsPIF(String filepath) {
        // À implémenter : sauvegarder l'image convertie au format PIF
    }

    public RGBImage getImage(){
        return this.image;
    }
}
