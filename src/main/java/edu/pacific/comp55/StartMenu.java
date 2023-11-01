package edu.pacific.comp55;
import acm.graphics.GLabel;
import acm.graphics.GRect;

public class StartMenu extends MenuClass {

    public StartMenu(MainClass program) {
        super(program);

        // addMouseListeners();

        GLabel hi = new GLabel("Hello there", 10, 10);
        this.push(hi);

        GRect startButton = new GRect(program.CENTER_X, program.CENTER_Y, 100, 100);
        this.push(startButton);
    }
}
