package org.openjfx;

import javafx.scene.paint.Color;
public class StandardBrick extends Brick {
    public StandardBrick(double x, double y, int width, int height, int health) {
        super(x, y, width, height, health);
    }

    @Override
    protected void updateColor() {
        colordark = switch (health) {
            case 3 -> Color.RED;
            case 2 -> Color.ORANGE;
            case 1 -> Color.YELLOW;
            default -> Color.TRANSPARENT;
        };
        colornodark = switch (health) {
            case 3 -> Color.BLACK;
            case 2 -> Color.PURPLE;
            case 1 -> Color.DARKBLUE;
            default -> Color.TRANSPARENT;
        };
    }

    @Override
    public void onHit() {
        if (health > 0) {
            health--;
            updateColor();
        }
    }
}
