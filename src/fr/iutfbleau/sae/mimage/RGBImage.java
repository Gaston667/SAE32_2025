package fr.iutfbleau.sae.mimage;

public class RGBImage {

    private int width;
    private int height;
    private Pixel [] pixels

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