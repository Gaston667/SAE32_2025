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
        //controller.loadImage("C:\\Magasin\\COURS\\BUT2\\SAES3\\SAE32_2025\\temp"); 
        // à changer selon votre OS en conséquence !
        String s = "temp/photo.jpg";
        controller.loadImage(s);
        RGBImage image = controller.getImage();


        // Exemple d'utilisation pour les codes Huffman
        /*Map<Integer, String> codesRouge = new HashMap<>();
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

        freqB[100] = 212;*/


        // Appeler la méthode sur l'instance de la fenêtre 
        // Essayons d'appeler les méthodes sur une vrai image désormais :

        // Premierement essayons la table de fréquence : 


        FrequencyTable frequence = new FrequencyTable();
        frequence.computeFromImage(image);
        int[] freqR = frequence.getRed();
        int[] freqG = frequence.getGreen();
        int[] freqB = frequence.getBlue();
        window.setFrequencyTable(freqR,freqG,freqB);

        // Passons désormais aux codes Huffman : 

        HuffmanTree arbreR = new HuffmanTree(freqR);
        Map<Integer,String> codesHuffR = arbreR.generateCodes();

        HuffmanTree arbreG = new HuffmanTree(freqG);
        Map<Integer,String> codesHuffG = arbreG.generateCodes();

        HuffmanTree arbreB = new HuffmanTree(freqB);
        Map<Integer,String> codesHuffB = arbreB.generateCodes();
        window.setHuffmanTable(codesHuffR,codesHuffG,codesHuffB);

        // Passons désormais aux codes canoniques : 

        CanonicalCode codeCanoniques = new CanonicalCode();

        Map<Integer,String> codesCanoniqueRouges = codeCanoniques.generateCodes(codesHuffR);
        Map<Integer,String> codesCanoniqueGreen = codeCanoniques.generateCodes(codesHuffG);
        Map<Integer,String> codesCanoniqueBleu = codeCanoniques.generateCodes(codesHuffB);

        window.setCanonicalTable(codesCanoniqueRouges, codesCanoniqueGreen, codesCanoniqueBleu);
        


        //System.out.println("DLKSLDKSLKDSLKSLKSLDKSLDKLSdkslkdl");
    }
}