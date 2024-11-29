package org.openjfx;
import javafx.scene.paint.Color;
public class UnbreakableBrick extends Brick {
    public UnbreakableBrick(double x, double y, int width, int height) {
        super(x, y, width, height, Integer.MAX_VALUE);
    }

    @Override
    protected void updateColor() {
        colordark = Color.GRAY;
        colornodark = Color.DARKGRAY; // Couleur fixe
    }

    @Override
    public void onHit() {
        // Aucun effet sur cette brique
    }
}
