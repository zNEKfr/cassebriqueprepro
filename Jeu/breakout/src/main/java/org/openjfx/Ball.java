
package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Ball {
    private double xPos = GameSettings.WIDTH / 2;
    private double yPos = GameSettings.HEIGHT / 2;
    private int xSpeed = GameSettings.INITIAL_X_SPEED;
    private int ySpeed = GameSettings.INITIAL_Y_SPEED;
    private final int size = GameSettings.BALL_SIZE;

    public void move() {
        xPos += xSpeed;
        yPos += ySpeed;
    }

    public void reverseYSpeed() {
        ySpeed = -ySpeed;
    }

    public boolean checkRacketCollision(Racket racket) {
        if (yPos + size >= racket.getYPos() && yPos < racket.getYPos() + racket.getHeight()) {
            if (xPos + size >= racket.getXPos() - racket.getWidth() / 2
                && xPos <= racket.getXPos() + racket.getWidth() / 2) {
                yPos = racket.getYPos() - size;  // Ensure the ball stays above the racket
                return true;
            }
        }
        return false;
    }

    public void checkWallCollision() {
        if (xPos <= 0 || xPos >= GameSettings.WIDTH - size) {
            xSpeed = -xSpeed;
        }

        if (yPos <= 0) {
            ySpeed = -ySpeed;
        }
    }

    public boolean isOutOfBound() {
        return yPos > GameSettings.HEIGHT;
    }

    public void draw(GraphicsContext gc) {
        gc.setFill(Color.WHITE);
        gc.fillOval(xPos, yPos, size, size);
    }

    public void reset() {
        xPos = GameSettings.WIDTH / 2;
        yPos = GameSettings.HEIGHT / 2;
        xSpeed = GameSettings.INITIAL_X_SPEED;
        ySpeed = GameSettings.INITIAL_Y_SPEED;
    }

    // Getters and setters
    public int getSize() {
        return size;
    }

    public double getXPos() {
        return xPos;
    }

    public double getYPos() {
        return yPos;
    }

    public void setXPos(double xPos) {
        this.xPos = xPos;
    }

    public void setYPos(double yPos) {
        this.yPos = yPos;
    }

    public int getXSpeed() {
        return xSpeed;
    }

    public void setXSpeed(int xSpeed) {
        this.xSpeed = xSpeed;
    }

    public int getYSpeed() {
        return ySpeed;
    }

    public void setYSpeed(int ySpeed) {
        this.ySpeed = ySpeed;
    }
}
