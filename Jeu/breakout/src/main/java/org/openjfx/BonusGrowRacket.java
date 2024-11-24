package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
public class BonusGrowRacket extends Bonus {
    public BonusGrowRacket (double x, double y) {
        super(x, y);
    }

    @Override
    public void applyEffect(GameEngine gameEngine) {
        Racket racket = gameEngine.getRacket();
        racket.setWidth(racket.getWidth() + 50);
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(Color.GREEN);
        gc.fillRect(x, y, width, height);
    }
}
