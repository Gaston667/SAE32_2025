package fr.iutfbleau.sae.util;

public class GestErreur {
    public static void erreur(String message) {
        System.err.println("Erreur : " + message);
        System.exit(1);
    }
}