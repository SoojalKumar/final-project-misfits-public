package edu.pacific.comp55;

import java.awt.Color;
import acm.graphics.GCompound;
import acm.graphics.GRect;

public class CenteredGRect extends GCompound {
    private GRect rect;

    public CenteredGRect(GRect rect) {
        double width = rect.getWidth();
        double height = rect.getHeight();

        rect.setLocation(-width/2, -height/2);
        add(rect);
        this.rect = rect;
    }

    public CenteredGRect(double width, double height) {
        GRect rect = new GRect(width, height);

        rect.setLocation(-width/2, -height/2);
        add(rect);
        this.rect = rect;
    }

    public void setFilled(boolean fill) {
        rect.setFilled(fill);
    }

    public boolean isFilled() {
        return rect.isFilled();
    }

    public void setFillColor(Color color) {
        rect.setFillColor(color);
    }

    public Color getFillColor() {
        return rect.getFillColor();
    }
}
