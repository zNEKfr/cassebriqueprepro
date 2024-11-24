package org.openjfx;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class BonusSlowDown extends Bonus {
    public BonusSlowDown(double x, double y) {
        super(x, y);
    }

    @Override
    public void applyEffect(GameEngine gameEngine) {
        Ball ball = gameEngine.getBall();
        ball.setXSpeed(Math.max(1, ball.getXSpeed() - 2));
        ball.setYSpeed(Math.max(1, ball.getYSpeed() - 2));
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(Color.BLUE);
        gc.fillRect(x, y, width, height);
    }
}