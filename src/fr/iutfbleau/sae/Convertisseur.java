package fr.iutfbleau.sae;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

import fr.iutfbleau.sae.vconverter.CodeTablePanel;
import fr.iutfbleau.sae.vconverter.ConverterWindow;
public class Convertisseur {
    public static void main(String[] args) {
        // Créer et stocker la référence à la fenêtre
        ConverterWindow window = new ConverterWindow();
        
        // Exemple d'utilisation pour les codes Huffman
        Map<Integer, String> codesRouge = new HashMap<>();
        codesRouge.put(255, "1010");
        codesRouge.put(128, "010");

        Map<Integer, String> codesVert = new HashMap<>();
        codesVert.put(255, "110");
        codesVert.put(128, "01");
        Map<Integer, String> codesBleu = new HashMap<>();
        codesBleu.put(255, "0");
        codesBleu.put(128, "10");

        // Appeler la méthode sur l'instance de la fenêtre
        window.setCanonicalTable(codesRouge, codesVert, codesBleu);
        System.out.println("DLKSLDKSLKDSLKSLKSLDKSLDKLSdkslkdl");
    }
}