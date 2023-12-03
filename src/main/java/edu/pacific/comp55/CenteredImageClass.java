package edu.pacific.comp55;
import java.awt.Image;
import acm.graphics.GCompound;
import acm.graphics.GDimension;
import acm.graphics.GImage;

/*
 * Class for creating a GCompound (a GObject) containing an image that is offset
 * such that its anchor point is at the image's center
 */
public class CenteredImageClass extends GCompound {

    private GImage image = null;

    public CenteredImageClass(GImage image) {
        super();
        setCenteredImage(image);
    }

    public CenteredImageClass(String imageName) {
        super();
        GImage image = new GImage(imageName);
        setCenteredImage(image);
    }

    public CenteredImageClass(GImage image, double x, double y) {
        super();
        setCenteredImage(image);
        this.setLocation(x, y);
    }

    public CenteredImageClass(String imageName, double x, double y) {
        super();
        GImage image = new GImage(imageName);
        setCenteredImage(image);
        this.setLocation(x, y);
    }

    public void setCenteredImage(GImage newImage) {
        if (this.image != null) {
            remove(this.image);
        }

        add(newImage);
        this.image = newImage;
        centerImage();
    }

    public void centerImage() {
        double width = image.getWidth();
        double height = image.getHeight();
        image.setLocation(-width/2, -height/2);
    }

    // Compatibility function for Images and BufferedImages (different from
    // GImages)
    public void setImage(Image newImage) {
        GImage GNewImage = new GImage(newImage);
        setCenteredImage(GNewImage);
    }

    public final void setSize(double width, double height) {
        image.setSize(width, height);
        centerImage();
    }

    public final void setSize(GDimension size) {
        image.setSize(size.getWidth(), size.getHeight());
        centerImage();
    }
}
