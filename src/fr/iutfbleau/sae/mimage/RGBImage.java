package fr.iutfbleau.sae.mimage;

public class RGBImage {

    private int width;
    private int height;
    private Pixel [][] pixels;

    public RGBImage (int lar, int haut){
        this.width=lar;
        this.height=haut;
        this.pixels = new Pixel[this.width][this.height];
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setPixel(int x, int y, Pixel p) {
        this.pixels[x][y] = p;
    }

    public Pixel getPixel(int x, int y) {
        return this.pixels[x][y];
    }
}