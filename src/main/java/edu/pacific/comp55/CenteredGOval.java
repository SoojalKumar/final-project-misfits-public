package edu.pacific.comp55;

import acm.graphics.GCompound;
import acm.graphics.GOval;
import java.awt.Color;

public class CenteredGOval extends GCompound {

    private GOval oval;

    public CenteredGOval(GOval oval) {
        double width = oval.getWidth();
        double height = oval.getHeight();

        oval.setLocation(-width/2, -height/2);
        add(oval);
        this.oval = oval;
    }

    public CenteredGOval(double width, double height) {
        GOval oval = new GOval(width, height);

        oval.setLocation(-width/2, -height/2);
        add(oval);
        this.oval = oval;
    }

    public void setFilled(boolean fill) {
        oval.setFilled(fill);
    }

    public boolean isFilled() {
        return oval.isFilled();
    }

    public void setFillColor(Color color) {
        oval.setFillColor(color);
    }

    public Color getFillColor() {
        return oval.getFillColor();
    }
}
