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
    private double radius;


    public Ball() {
        this.size = GameSettings.BALL_SIZE;
        this.xSpeed = GameSettings.INITIAL_X_SPEED;
        this.ySpeed = GameSettings.INITIAL_Y_SPEED;
        this.radius=size/2;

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
        double ballX = xPos; // Position horizontale du centre de la balle
        double ballY = yPos; // Position verticale du centre de la balle
        double radius = size / 2.0; // Rayon de la balle
    
        boolean isColliding = CollisionUtils.isCircleCollidingWithRectangle(
            ballX, ballY, radius,
            racket.getXPos() - racket.getWidth() / 2, // Position X du bord gauche de la raquette
            racket.getYPos(), // Position Y de la raquette
            racket.getWidth(), // Largeur de la raquette
            racket.getHeight() // Hauteur de la raquette
        );
    
        if (isColliding) {
            if (ySpeed > 0) {
                ySpeed = -Math.abs(ySpeed); // Inverse la vitesse verticale si la balle descend
            }
            xSpeed += Math.random() * 1.5 - 0.75; // Ajoute une variation aléatoire à la vitesse horizontale
            yPos = racket.getYPos() - size; // Replace la balle juste au-dessus de la raquette
        }
    
        return isColliding;
    }
    

    public void checkWallCollision() {
        // Collision avec le mur gauche
        if (xPos - radius <= 0) {
            Audio.playSound("/org/openjfx/audio/mur.wav");
            xPos = radius + 1; // Position légèrement à droite du mur gauche
            reverseXSpeed();
        }
    
        // Collision avec le mur droit
        if (xPos + radius >= GameSettings.WIDTH) {
            Audio.playSound("/org/openjfx/audio/mur.wav");
            xPos = GameSettings.WIDTH - radius - 1; // Position légèrement à gauche du mur droit
            reverseXSpeed();
        }
    
        // Collision avec le mur supérieur
        if (yPos - radius <= 0) {
            Audio.playSound("/org/openjfx/audio/mur.wav");
            yPos = radius + 1; // Position légèrement en dessous du mur supérieur
            reverseYSpeed();
        }
    }
    

    public boolean isOutOfBound() {
        return yPos > GameSettings.HEIGHT;
    }

    public void draw(GraphicsContext gc, Boolean isDarkMode) {
        RadialGradient gradient = isDarkMode
            ? new RadialGradient(0, 0, xPos, yPos, radius, false,
                CycleMethod.NO_CYCLE, new Stop(0, Color.RED), new Stop(1, Color.ORANGE))
            : new RadialGradient(0, 0, xPos, yPos, radius, false,
                CycleMethod.NO_CYCLE, new Stop(0, Color.ORANGE), new Stop(1, Color.RED));
    
        gc.setFill(gradient);
        gc.fillOval(xPos - radius, yPos - radius, radius * 2, radius * 2);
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
    public double getRadius() {
        return radius;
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
