package org.example.thesiswork.game.Items;

import org.example.thesiswork.ui.UI;

public abstract class Unit {

    public int x;
    public int y;

    public  Unit(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public abstract void draw (UI ui);

}
