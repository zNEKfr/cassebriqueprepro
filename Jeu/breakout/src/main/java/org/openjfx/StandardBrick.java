package org.openjfx;

import javafx.scene.paint.Color;
public class StandardBrick extends Brick {
    public StandardBrick(double x, double y, int width, int height, int health) {
        super(x, y, width, height, health);
    }

    @Override
    protected void updateColor() {
        switch (health) {
            case 3: color = Color.RED; break;
            case 2: color = Color.ORANGE; break;
            case 1: color = Color.YELLOW; break;
            default: color = Color.TRANSPARENT;
        }
    }

    @Override
    public void onHit() {
        if (health > 0) {
            health--;
            updateColor();
        }
    }
}
