package org.openjfx;

import java.util.Random;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;

/**
 * Classe représentant la balle dans le jeu de casse-brique.
 * Elle gère les mouvements, collisions et l'affichage graphique de la balle.
 */
public class Ball {
    private double xPos; // Position horizontale de la balle
    private double yPos; // Position verticale de la balle
    private double xSpeed; // Vitesse horizontale de la balle
    private double ySpeed; // Vitesse verticale de la balle
    private final int size; // Taille de la balle
    private final Random random = new Random(); // Générateur de nombre aléatoire pour les variations
    private double radius; // Rayon de la balle

    /**
     * Constructeur par défaut. Initialise la balle avec ses paramètres initiaux.
     * La position est définie aléatoirement au centre de l'écran.
     */
    public Ball() {
        this.size = GameSettings.BALL_SIZE;
        this.xSpeed = GameSettings.INITIAL_X_SPEED;
        this.ySpeed = GameSettings.INITIAL_Y_SPEED;
        this.radius = size / 2;

        reset();
    }

    /**
     * Réinitialise la position et la direction de la balle.
     * Place la balle au centre avec une direction initiale aléatoire.
     */
    public void reset() {
        xPos = GameSettings.HEIGHT / 2;
        yPos = GameSettings.HEIGHT / 2;

        xSpeed = GameSettings.INITIAL_X_SPEED * (random.nextBoolean() ? 1 : -1);
        ySpeed = GameSettings.INITIAL_Y_SPEED;
    }

    /**
     * Met à jour la position de la balle en fonction de sa vitesse.
     */
    public void move() {
        xPos += xSpeed;
        yPos += ySpeed;
    }

    /**
     * Inverse la direction verticale de la balle.
     */
    public void reverseYSpeed() {
        ySpeed = -ySpeed;
    }

    /**
     * Inverse la direction horizontale de la balle.
     */
    public void reverseXSpeed() {
        xSpeed = -xSpeed;
    }

    /**
     * Vérifie et gère la collision entre la balle et une raquette.
     *
     * @param racket La raquette à tester pour une collision.
     * @return true si une collision est détectée, sinon false.
     */
    public boolean checkRacketCollision(Racket racket) {
        double ballX = xPos;
        double ballY = yPos;
        double radius = size / 2.0;

        boolean isColliding = CollisionUtils.isCircleCollidingWithRectangle(
            ballX, ballY, radius,
            racket.getXPos() - racket.getWidth() / 2, // Position X du bord gauche de la raquette
            racket.getYPos() - racket.getHeight() / 2, // Position Y du bord supérieur de la raquette
            racket.getWidth(), // Largeur de la raquette
            racket.getHeight() // Hauteur de la raquette
        );

        if (isColliding) {
            // Calculer la position relative du point d'impact sur la raquette
            double ImpactZone = (ballX - (racket.getXPos() - racket.getWidth() / 2)) / racket.getWidth();
<<<<<<< HEAD
=======
    
            // Déterminer la zone de collision sur 9 zones
            if (ImpactZone < 1.0 / 10.0) {
                xSpeed = -Math.abs(GameSettings.INITIAL_X_SPEED * 1.5);
            } else if (ImpactZone < 2.0 / 9.0) {
                xSpeed = -Math.abs(GameSettings.INITIAL_X_SPEED);
            } else if (ImpactZone < 3.0 / 9.0) {
                xSpeed = -Math.abs(GameSettings.INITIAL_X_SPEED / 1.5);
            } else if (ImpactZone < 4.0 / 9.0) {
                xSpeed = -Math.abs(GameSettings.INITIAL_X_SPEED / 2);
            } else if (ImpactZone < 5.0 / 9.0) {
                xSpeed = 0;
            } else if (ImpactZone < 6.0 / 9.0) {
                xSpeed = Math.abs(GameSettings.INITIAL_X_SPEED / 2);
            } else if (ImpactZone < 7.0 / 9.0) {
                xSpeed = Math.abs(GameSettings.INITIAL_X_SPEED / 1.5);
            } else if (ImpactZone < 8.0 / 9.0) {
                xSpeed = Math.abs(GameSettings.INITIAL_X_SPEED);
            } else {
                xSpeed = Math.abs(GameSettings.INITIAL_X_SPEED * 1.5);
            }
    
            // Toujours inverser la vitesse verticale
            ySpeed = -Math.abs(ySpeed);
    
            // Placer la balle juste au-dessus de la raquette
            yPos = racket.getYPos() - size;
        }
>>>>>>> 67695a564e03ffbf25abe07448c73b0c9f7f33cf
    
            // Déterminer la zone de collision sur 9 zones
            if (ImpactZone < 1.0 / 10.0) {
                xSpeed = -Math.abs(GameSettings.INITIAL_X_SPEED * 1.5);
            } else if (ImpactZone < 2.0 / 9.0) {
                xSpeed = -Math.abs(GameSettings.INITIAL_X_SPEED);
            } else if (ImpactZone < 3.0 / 9.0) {
                xSpeed = -Math.abs(GameSettings.INITIAL_X_SPEED / 1.5);
            } else if (ImpactZone < 4.0 / 9.0) {
                xSpeed = -Math.abs(GameSettings.INITIAL_X_SPEED / 2);
            } else if (ImpactZone < 5.0 / 9.0) {
                xSpeed = 0;
            } else if (ImpactZone < 6.0 / 9.0) {
                xSpeed = Math.abs(GameSettings.INITIAL_X_SPEED / 2);
            } else if (ImpactZone < 7.0 / 9.0) {
                xSpeed = Math.abs(GameSettings.INITIAL_X_SPEED / 1.5);
            } else if (ImpactZone < 8.0 / 9.0) {
                xSpeed = Math.abs(GameSettings.INITIAL_X_SPEED);
            } else {
                xSpeed = Math.abs(GameSettings.INITIAL_X_SPEED * 1.5);
            }
    
            // Toujours inverser la vitesse verticale
            ySpeed = -Math.abs(ySpeed);
    
            // Placer la balle juste au-dessus de la raquette
            yPos = racket.getYPos() - size;
        }

        return isColliding;
    }

    /**
     * Vérifie et gère les collisions de la balle avec les murs de l'écran.
     * Les murs inversent les directions correspondantes.
     */
    public void checkWallCollision() {
        if (xPos - radius <= 0) {
            Audio.playSound("/org/openjfx/audio/mur.wav");
            xPos = radius + 1;
            reverseXSpeed();
        }

        if (xPos + radius >= GameSettings.WIDTH) {
            Audio.playSound("/org/openjfx/audio/mur.wav");
            xPos = GameSettings.WIDTH - radius - 1;
            reverseXSpeed();
        }

        if (yPos - radius <= 0) {
            Audio.playSound("/org/openjfx/audio/mur.wav");
            yPos = radius + 1;
            reverseYSpeed();
        }
    }

    /**
     * Vérifie si la balle est hors des limites de l'écran (par le bas).
     *
     * @return true si la balle est hors des limites, sinon false.
     */
    public boolean isOutOfBound() {
        return yPos > GameSettings.HEIGHT;
    }

    /**
     * Dessine la balle sur le contexte graphique avec un gradient radial.
     *
     * @param gc         Le contexte graphique sur lequel dessiner.
     * @param isDarkMode Indique si le mode sombre est activé.
     */
    public void draw(GraphicsContext gc, Boolean isDarkMode) {
        RadialGradient gradient = isDarkMode
            ? new RadialGradient(0, 0, xPos, yPos, radius, false,
                CycleMethod.NO_CYCLE, new Stop(0, Color.RED), new Stop(1, Color.ORANGE))
            : new RadialGradient(0, 0, xPos, yPos, radius, false,
                CycleMethod.NO_CYCLE, new Stop(0, Color.ORANGE), new Stop(1, Color.RED));

        gc.setFill(gradient);
        gc.fillOval(xPos - radius, yPos - radius, radius * 2, radius * 2);
    }

    // Getters and setters

    /**
     * @return La taille de la balle.
     */
    public int getSize() {
        return size;
    }

    /**
     * @return La position X de la balle.
     */
    public double getXPos() {
        return xPos;
    }

    /**
     * @return La position Y de la balle.
     */
    public double getYPos() {
        return yPos;
    }

    /**
     * @return La vitesse horizontale de la balle.
     */
    public double getXSpeed() {
        return xSpeed;
    }

    /**
     * @return La vitesse verticale de la balle.
     */
    public double getYSpeed() {
        return ySpeed;
    }

    /**
     * @return Le rayon de la balle.
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Définit la position X de la balle.
     *
     * @param xPos Nouvelle position X.
     */
    public void setXPos(double xPos) {
        this.xPos = xPos;
    }

    /**
     * Définit la position Y de la balle.
     *
     * @param yPos Nouvelle position Y.
     */
    public void setYPos(double yPos) {
        this.yPos = yPos;
    }

    /**
     * Définit la vitesse horizontale de la balle.
     *
     * @param xSpeed Nouvelle vitesse horizontale.
     */
    public void setXSpeed(double xSpeed) {
        this.xSpeed = xSpeed;
    }

    /**
     * Définit la vitesse verticale de la balle.
     *
     * @param ySpeed Nouvelle vitesse verticale.
     */
    public void setYSpeed(double ySpeed) {
        this.ySpeed = ySpeed;
    }

    /**
     * Définit simultanément les vitesses horizontale et verticale.
     *
     * @param ySpeed Nouvelle vitesse verticale.
     * @param xSpeed Nouvelle vitesse horizontale.
     */
    public void setSpeed(double ySpeed, double xSpeed) {
        this.ySpeed = ySpeed;
        this.xSpeed = xSpeed;
    }
}