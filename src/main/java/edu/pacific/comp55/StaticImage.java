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

    public static final int[] emptyRGB = new int[540*720];
    static {
        for (int i = 0; i < emptyRGB.length; i++) {
            emptyRGB[i] = 0x00_00_00_00;
        }
    }

    private BufferedImage buffer;
    private GImage image;
    private Random randGen = new Random();
    private String file;

    public StaticImage(String file) {
        this.file = file;
        resetBuffer();
        this.image = new GImage(file);
        this.add(image);
    }

    public StaticImage(String file, double x, double y) {
        this.file = file;
        resetBuffer();
        this.image = new GImage(file);
        this.add(image);
        image.setLocation(x, y);
    }

    public void createRandomPixel() {
        int width = buffer.getWidth();
        int height = buffer.getHeight();

        int x = randGen.nextInt(width);
        int y = randGen.nextInt(height);

        float r = randGen.nextFloat(0.7f);
        int rgb = Color.HSBtoRGB(0, 0.0f, r);

        buffer.setRGB(x, y, rgb);
        this.image.setImage(buffer);
    }

    public void createRandomPixel(int count) {
        for (int i = 0; i < count; i++) {
            this.createRandomPixel();
        }
    }

    public void resetRegion(int x, int y, int width, int height) {
        try {
            this.buffer.setRGB(x, y, width, height, emptyRGB, 0, 0);
        } catch (Exception e) {

        }
    }

    public void resetBuffer() {
        try {
            this.buffer = ImageIO.read(new File(file));
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Failed to read image!");
        }

        if (this.image != null) {
            this.image.setImage(buffer);
        }
    }
}
