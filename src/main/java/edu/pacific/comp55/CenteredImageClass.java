package edu.pacific.comp55;
import java.awt.Image;

import acm.graphics.GCompound;
import acm.graphics.GImage;
import acm.graphics.GImageTools;

/*
 * Class for creating a GCompound (a GObject) containing an image that is offset
 * such that its anchor point is at the image's center
 */
public class CenteredImageClass extends GCompound {

    private GImage image = null;

    public CenteredImageClass(GImage image) {
        super();
        setImage(image);
    }

    public CenteredImageClass(String imageName) {
        super();
        GImage image = new GImage(imageName);
        setImage(image);
    }

    public void setImage(GImage newImage) {
        if (this.image != null) {
            remove(this.image);
        }

        double width = newImage.getWidth();
        double height = newImage.getHeight();
        add(newImage, -width/2, -height/2);
        this.image = newImage;
    }

    // Compatibility function for Images and BufferedImages (different from
    // GImages)
    public void setImage(Image newImage) {
        GImage GNewImage = new GImage(newImage);
        setImage(GNewImage);
    }

}
