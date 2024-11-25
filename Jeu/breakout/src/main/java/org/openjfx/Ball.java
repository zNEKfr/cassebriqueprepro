package org.openjfx;

import java.util.Random;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;

public class Ball {
    private double xPos;
    private double yPos;
    private double xSpeed;
    private double ySpeed;
    private final int size;
    private final Random random = new Random();

    public Ball() {
        this.size = GameSettings.BALL_SIZE;
        this.xSpeed = GameSettings.INITIAL_X_SPEED;
        this.ySpeed = GameSettings.INITIAL_Y_SPEED;
        reset(); // Initialisation avec une position aléatoire dès la création
    }

    public void reset() {
        // Position x aléatoire entre les bords gauche et droit
        xPos = GameSettings.HEIGHT / 2;
        
        // Position y proche du haut pour que la balle descende au début
        yPos = GameSettings.HEIGHT / 2; // Par exemple, un quart de la hauteur

        // Vitesse initiale
        xSpeed = GameSettings.INITIAL_X_SPEED * (random.nextBoolean() ? 1 : -1); // Direction aléatoire
        ySpeed = GameSettings.INITIAL_Y_SPEED;
    }

    public void move() {
        xPos += xSpeed;
        yPos += ySpeed;
    }

    public void reverseYSpeed() {
        ySpeed = -ySpeed;
    }

    public void reverseXSpeed() {
        xSpeed = -xSpeed;
    }

    public boolean checkRacketCollision(Racket racket) {
        boolean isColliding = CollisionUtils.isColliding(
            xPos, yPos, size, size,
            racket.getXPos() - racket.getWidth() / 2, racket.getYPos(), racket.getWidth(), racket.getHeight()
        );

        if (isColliding) {
            if (ySpeed > 0) {
                ySpeed = -Math.abs(ySpeed);
            }
            xSpeed += Math.random() * 1.5 - 0.75;
            yPos = racket.getYPos() - size;
        }
        
        return isColliding;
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
        RadialGradient gradient = isDarkMode ? new RadialGradient(0, 0, xPos + size / 2, yPos + size / 2, size / 2, false,
                CycleMethod.NO_CYCLE, new Stop(0, Color.RED), new Stop(1, Color.ORANGE)) : new RadialGradient(0, 0, xPos + size / 2, yPos + size / 2, size / 2, false,
                CycleMethod.NO_CYCLE, new Stop(0, Color.ORANGE), new Stop(1, Color.RED));
        gc.setFill(gradient);
        gc.fillOval(xPos, yPos, size, size);
    }

    // Getters
    public int getSize() {
        return size;
    }

    public double getXPos() {
        return xPos;
    }

    public double getYPos() {
        return yPos;
    }

    public double getXSpeed() {
        return xSpeed;
    }

    public double getYSpeed() {
        return ySpeed;
    }

    // Setters
    public void setXPos(double xPos) {
        this.xPos = xPos;
    }

    public void setYPos(double yPos) {
        this.yPos = yPos;
    }

    public void setXSpeed(double xSpeed) {
        this.xSpeed = xSpeed;
    }

    public void setYSpeed(double ySpeed) {
        this.ySpeed = ySpeed;
    }

    public void setSpeed(double ySpeed, double xSpeed) {
        this.ySpeed = ySpeed;
        this.xSpeed = xSpeed;
    }
}
