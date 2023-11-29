package edu.pacific.comp55;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

import acm.graphics.GCompound;
import acm.graphics.GImage;

public class StaticImage extends GCompound {
    public static final String FILENAME = "images/Player/space man.png";
    private BufferedImage buffer;
    private CenteredImageClass image;
    private Random randGen = new Random();

    // public StaticImage() {
    //     try {
    //         this.buffer = ImageIO.read(new File(FILENAME));
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //         System.out.println("Failed to read image!");
    //     }

    //     add(image);
    //     image.scale(0.8);
    // }


    public StaticImage(String file, double x, double y) {
        try {
            this.buffer = ImageIO.read(new File(file));
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Failed to read image!");
        }
        this.image = new CenteredImageClass(file);
        add(image);
        image.setLocation(x, y);
    }

    public void update() {
        int width = buffer.getWidth();
        int height = buffer.getHeight();

        int x = randGen.nextInt(width);
        int y = randGen.nextInt(height);

        float r = randGen.nextFloat();
        int rgb = Color.HSBtoRGB(r, 1.0f, 1.0f);

        // System.out.println(x);
        // System.out.println(y);

        buffer.setRGB(x, y, rgb);
        this.image.setImage(buffer);
    }
}
