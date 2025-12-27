package fr.iutfbleau.sae;
import java.util.HashMap;
import java.util.Map;

import fr.iutfbleau.sae.vconverter.ConverterWindow;
public class Convertisseur {
    public static void main(String[] args) {
        // Créer et stocker la référence à la fenêtre
        ConverterWindow window = new ConverterWindow();

        // je la passe au controleur
        ConverterController controller = new ConverterController(window);
        controller.loadImage("C:\\Magasin\\COURS\\BUT2\\SAES3\\SAE32_2025\\temp");
        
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

        // Exemple d'utilisation pour les tables de fréquence : ne pas tenir compte des valeurs !!

        int[] freqR = new int[256];
        freqR[0] = 20078;
        freqR[1] = 4789622;
        // ........
        freqR[155] = 2246666;

        int[] freqG = new int[256];
        freqG[0] = 1255752;
        freqG[2] = 622;
        // ........
        freqG[200] = 0;


        int[] freqB = new int[256];
        freqB[3] = 12;
        // .....

        freqB[100] = 212;


        // Appeler la méthode sur l'instance de la fenêtre
        window.setCanonicalTable(codesRouge, codesVert, codesBleu);
        window.setFrequencyTable(freqR,freqG,freqB);
        System.out.println("DLKSLDKSLKDSLKSLKSLDKSLDKLSdkslkdl");
    }
}