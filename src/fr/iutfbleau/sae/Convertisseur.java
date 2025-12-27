package fr.iutfbleau.sae;
import java.util.HashMap;
import java.util.Map;
import fr.iutfbleau.sae.mhuffman.FrequencyTable;
import fr.iutfbleau.sae.mhuffman.HuffmanNode;
import fr.iutfbleau.sae.mhuffman.HuffmanTree;
import fr.iutfbleau.sae.mhuffman.CanonicalCode;
import fr.iutfbleau.sae.mimage.*;

import fr.iutfbleau.sae.vconverter.ConverterWindow;
public class Convertisseur {
    public static void main(String[] args) {
        // Créer et stocker la référence à la fenêtre
        ConverterWindow window = new ConverterWindow();
        // je la passe au controleur
        ConverterController controller = new ConverterController(window);

        // chemin de l'image de test
        String testIMG = "temp/test1.jpg";
        controller.loadImage(testIMG); // je charge l'image        

        // Logique de conversion dans lordre
        controller.computeFrequencies(); 
        controller.computeHuffman();
        controller.computeCanonical();
        

        


        //System.out.println("DLKSLDKSLKDSLKSLKSLDKSLDKLSdkslkdl");
    }
}