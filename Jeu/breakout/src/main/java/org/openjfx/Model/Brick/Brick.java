package org.openjfx.Model.Brick;

import org.openjfx.Controller.CollisionUtils;
import org.openjfx.Model.Ball;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Classe abstraite représentant une brique dans le jeu de casse-brique.
 * Cette classe fournit les propriétés et comportements de base pour une brique, 
 * telles que la position, la taille, la santé, les couleurs, ainsi que les méthodes 
 * de gestion des collisions et de rendu.
 */
public abstract class Brick {
    protected double x, y; // Position de la brique
    protected int width, height; // Dimensions de la brique
    protected int health; // Points de vie de la brique
    protected Color colordark, colornodark; // Couleurs pour les modes sombre et clair

    /**
     * Constructeur de la classe Brick.
     *
     * @param x      Position X de la brique.
     * @param y      Position Y de la brique.
     * @param width  Largeur de la brique.
     * @param height Hauteur de la brique.
     * @param health Points de vie initiaux de la brique.
     */
    public Brick(double x, double y, int width, int height, int health) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.health = health;
        updateColor();
    }

    /**
     * Met à jour la couleur de la brique en fonction de son état ou de son type.
     * Cette méthode doit être implémentée par les sous-classes.
     */
    protected abstract void updateColor();

    /**
     * Méthode appelée lorsqu'une brique est touchée par une balle.
     * Cette méthode doit être implémentée par les sous-classes.
     */
    public abstract void onHit();

    /**
     * Vérifie si la brique est détruite (c'est-à-dire si sa santé est inférieure ou égale à 0).
     *
     * @return true si la brique est détruite, sinon false.
     */
    public boolean isDestroyed() {
        return health <= 0;
    }

    /**
     * Dessine la brique sur un contexte graphique donné.
     *
     * @param gc         Le contexte graphique sur lequel dessiner.
     * @param isDarkMode Indique si le mode sombre est activé.
     */
    public void draw(GraphicsContext gc, Boolean isDarkMode) {
        if (!isDestroyed()) {
            gc.setFill(isDarkMode ? colordark : colornodark);
            gc.fillRect(x, y, width, height);
        }
    }

    /**
     * Vérifie si une balle entre en collision avec la brique.
     *
     * @param ball La balle à tester pour une collision.
     * @return true si une collision est détectée, sinon false.
     */
    public boolean checkCollision(Ball ball) {
        double ballX = ball.getXPos();
        double ballY = ball.getYPos();
        double radius = ball.getRadius();
        return CollisionUtils.isCircleCollidingWithRectangle(ballX, ballY, radius, x, y, width, height);
    }

    /**
     * Vérifie si une balle entre en collision avec les flancs de la brique.
     * Si une collision est détectée, la vitesse horizontale de la balle est inversée
     * et sa position est ajustée.
     *
     * @param ball La balle à tester pour une collision.
     * @return true si une collision est détectée, sinon false.
     */
    public boolean checkCollisionFlanc(Ball ball) {
        boolean isColliding = CollisionUtils.isCircleCollidingWithFlanc(
                ball.getXPos(), ball.getYPos(), ball.getRadius(),
                x, y, width, height
        );
    
        if (isColliding) {
            // Si une collision est détectée avec un flanc, inverser la vitesse horizontale
            ball.reverseXSpeed();
    
            // Ajustement de la position pour éviter que la balle reste coincée
            if (ball.getXPos() < x) { // Collision avec le flanc gauche
                ball.setXPos(x - ball.getRadius() - 1); // Positionner la balle légèrement à gauche
            } else { // Collision avec le flanc droit
                ball.setXPos(x + width + ball.getRadius() + 1); // Positionner la balle légèrement à droite
            }
        }
    
        return isColliding;
    }


    // Getters

    /**
     * Retourne la position X de la brique.
     *
     * @return La position X.
     */
    public double getX() {
        return x;
    }

    /**
     * Retourne la position Y de la brique.
     *
     * @return La position Y.
     */
    public double getY() {
        return y;
    }

    /**
     * Retourne la largeur de la brique.
     *
     * @return La largeur.
     */
    public int getWidth() {
        return width;
    }

    /**
     * Retourne la hauteur de la brique.
     *
     * @return La hauteur.
     */
    public int getHeight() {
        return height;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }
}