package org.openjfx.Model;

import java.util.Random;

import org.openjfx.Controller.CollisionUtils;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Classe représentant un bonus dans le jeu de casse-brique.
 * Les bonus descendent depuis une brique et peuvent être attrapés par la raquette
 * pour déclencher divers effets temporaires.
 */
public class Bonus {
    private double x, y; // Position du bonus
    private final double radius = 10; // Rayon du bonus
    private final double speedY = 2; // Vitesse de descente du bonus
    private final int type; // Type d'effet du bonus
    private double duration; // Durée de l'effet du bonus en secondes
    public static final int BONUS_TYPE_COUNT = 5; // Nombre total de types d'effets possibles

    /**
     * Constructeur de la classe Bonus.
     *
     * @param x Position X initiale du bonus.
     * @param y Position Y initiale du bonus.
     */
    public Bonus(double x, double y) {
        this.x = x;
        this.y = y;

        // Génère un type d'effet aléatoire et détermine la durée associée
        Random random = new Random();
        this.type = random.nextInt(0,5);
        switch (type) {
            case 0 -> this.duration = 8; // Agrandissement de la raquette
            case 1 -> this.duration = 5; // Ralentissement de la balle
            case 2 -> this.duration = 10; // Augmentation du score
            case 3 -> this.duration = 5; //Agrandissement de la balle
            case 4 -> this.duration=10; //Utilisation du blaster 
            default -> throw new IllegalArgumentException("Type de bonus inconnu : " + type);
        }
    }

    /**
     * Met à jour la position du bonus en le faisant descendre.
     */
    public void update() {
        y += speedY;
    }

    /**
     * Dessine le bonus sur le contexte graphique.
     *
     * @param gc Le contexte graphique sur lequel dessiner.
     */
    public void draw(GraphicsContext gc) {
        gc.setFill(Color.YELLOW);
        gc.fillOval(x - radius, y - radius, radius * 2, radius * 2);
    }

    /**
     * Vérifie si le bonus est en collision avec une raquette.
     *
     * @param racket La raquette à tester pour la collision.
     * @return true si une collision est détectée, sinon false.
     */
    public boolean checkCollision(Racket racket) {
        return CollisionUtils.isCircleCollidingWithRectangle(
                x, y, radius,
                racket.getXPos() - racket.getWidth() / 2,
                racket.getYPos(),
                racket.getWidth(),
                racket.getHeight()
        );
    }

    /**
     * Vérifie si le bonus est sorti de l'écran.
     *
     * @param screenHeight La hauteur de l'écran.
     * @return true si le bonus est hors de l'écran, sinon false.
     */
    public boolean isOutOfScreen(double screenHeight) {
        return y - radius > screenHeight;
    }

    /**
     * Retourne le type du bonus.
     *
     * @return Le type du bonus (0: agrandissement de la raquette, 1: ralentissement de la balle, 2: augmentation du score).
     */
    public int getType() {
        return type;
    }

    /**
     * Retourne la durée restante de l'effet du bonus.
     *
     * @return La durée restante du bonus en secondes.
     */
    public double getDuration() {
        return duration;
    }

    /**
     * Réduit la durée restante du bonus.
     *
     * @param deltaTime Temps écoulé à soustraire de la durée.
     */
    public void reduceDuration(double deltaTime) {
        duration -= deltaTime;
    }

    /**
     * Vérifie si le bonus a expiré (durée épuisée).
     *
     * @return true si le bonus a expiré, sinon false.
     */
    public boolean isExpired() {
        return duration <= 0;
    }
}