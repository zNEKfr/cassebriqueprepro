package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Ball {
    public double xPos = GameSettings.WIDTH / 2;
    public double yPos = GameSettings.HEIGHT / 2;
    private double xSpeed = 3;
    private double ySpeed = 3;
    public final int size = 10;

    public void move() {
        xPos += xSpeed;
        yPos += ySpeed;
    }

    public void reverseYSpeed() {
        ySpeed = -ySpeed;
    }

    public boolean checkRacketCollision(Racket racket) {
        return yPos + size >= racket.getYPos() && xPos + size >= racket.getXPos() - racket.getWidth() / 2
                && xPos <= racket.getXPos() + racket.getWidth() / 2;
    }

    public void checkWallCollision() {
        if (xPos <= 0 || xPos >= GameSettings.WIDTH - size) {
            Audio.playSound("/org/openjfx/audio/mur.wav");
            xSpeed = -xSpeed;
        }

        if (yPos <= 0) {
            Audio.playSound("/org/openjfx/audio/mur.wav");
            ySpeed = -ySpeed;
        }
    }

    public boolean isOutOfBound() {
        return yPos > GameSettings.HEIGHT;
    }

    public void draw(GraphicsContext gc, Boolean isDarkMode) {
        gc.setFill(isDarkMode ? Color.WHITE : Color.BLACK);
        gc.fillOval(xPos, yPos, size, size);
    }

    public void reset() {
        xPos = GameSettings.WIDTH / 2;
        yPos = GameSettings.HEIGHT / 2;
    }
}


    //Getters

    /*public int getSize() {
        return size;
    }

    public double getXPos() {
        return xPos;
    }

    public double getYPos() {
        return xPos;
    }*/
