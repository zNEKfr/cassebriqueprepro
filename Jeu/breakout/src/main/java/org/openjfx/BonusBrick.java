package org.openjfx;
import javafx.scene.paint.Color;
public class BonusBrick extends Brick {
    public BonusBrick(double x, double y, int width, int height) {
        super(x, y, width, height, 1);
    }

    @Override
    protected void updateColor() {
        colordark = Color.GREEN; // Couleur pour indiquer un bonus
        colornodark = Color.GREEN;
    }

    @Override
    public void onHit() {
        health = 0;
    }

    public Bonus generateBonus() {
        if (isDestroyed()) {
            return new Bonus(x + width / 2, y + height); // Position centrale de la brique
        }
        return null;
    }
}