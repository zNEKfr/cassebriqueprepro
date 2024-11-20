package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Bonus {
    private double xPos;
    private double yPos;
    private double size = GameSettings.BONUS_SIZE;
    private double speed = GameSettings.BONUS_SPEED;

    public Bonus(double x, double y) {
        this.xPos = x;
        this.yPos = y;
    }

    public void move() {
        yPos += speed;
    }

    public void draw(GraphicsContext gc) {
        gc.setFill(Color.YELLOW);
        gc.fillOval(xPos, yPos, size, size);
    }

    public boolean checkRacketCollision(Racket racket) {
        return CollisionUtils.isColliding(
            xPos, yPos, size, size,
            racket.getXPos() - racket.getWidth() / 2, racket.getYPos(), racket.getWidth(), racket.getHeight()
        );
    }

    public boolean isOutOfScreen() {
        return yPos > GameSettings.HEIGHT;
    }

    public double getYPos() {
        return yPos;
    }
}


