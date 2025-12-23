package fr.iutfbleau.sae.mimage;

public class RGBImage {

    private int width;
    private int height;
    private Pixel [] pixels;

    public RGBImage (int lar, int haut){
        this.width=lar;
        this.height=haut;
        int[][] matrice = new int[this.width][this.height];
    }



    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Pixel[] getPixels() {
        return pixels;
    }

    public void setPixels(Pixel[] pixels) {
        this.pixels = pixels;
    }
}