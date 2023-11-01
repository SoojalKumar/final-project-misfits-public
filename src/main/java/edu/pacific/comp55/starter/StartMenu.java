package edu.pacific.comp55.starter;
import acm.graphics.GLabel;

public class StartMenu extends MenuClass {

    public StartMenu(MainClass program) {
        super(program);

        GLabel hi = new GLabel("Hello there", 10, 10);
        this.push(hi);
    }
}
