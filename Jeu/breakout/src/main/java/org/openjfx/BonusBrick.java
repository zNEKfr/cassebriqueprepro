package org.openjfx;
import javafx.scene.paint.Color;
public class BonusBrick extends Brick {
    public BonusBrick(double x, double y, int width, int height) {
        super(x, y, width, height, 1);
    }

    @Override
    protected void updateColor() {
        color = Color.GREEN; // Couleur pour indiquer un bonus
    }

    @Override
    public void onHit() {
        health = 0; // Se détruit immédiatement
        // TODO : Générer un bonus à cet emplacement
    }
}