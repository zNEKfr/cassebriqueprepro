package org.openjfx;

import java.util.Random;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Bonus {
    private double x, y; // Position du bonus
    private final double radius = 10; // Rayon du bonus
    private final double speedY = 2; // Vitesse de descente
    private final int type; // Type de l'effet
    private double duration; // Durée en secondes
    public static final int BONUS_BLASTER = 3;
    public static final int BONUS_TYPE_COUNT = 4; // Nombre total d'effets possibles

    public Bonus(double x, double y) {
        this.x = x;
        this.y = y;

        // Générer un type d'effet aléatoire
        Random random = new Random();
        this.type = random.nextInt(BONUS_TYPE_COUNT); 
        switch (type) {
            case 0 -> this.duration = 8; // Durée pour l'agrandissement de la raquette
            case 1 -> this.duration = 5;  // Durée pour le ralentissement de la balle
            case 2 -> this.duration = 10;  // Durée pour l'effet d'augmentation du score
            case BONUS_BLASTER -> this.duration = 3;
            default -> throw new IllegalArgumentException("Type de bonus inconnu : " + type);
        }
    }

    public void update() {
        y += speedY; // Descente verticale
    }

    public void draw(GraphicsContext gc) {
        gc.setFill(Color.YELLOW);
        gc.fillOval(x - radius, y - radius, radius * 2, radius * 2);
    }

    public boolean checkCollision(Racket racket) {
        return CollisionUtils.isCircleCollidingWithRectangle(
                x, y, radius, // Position et rayon du cercle
                racket.getXPos() - racket.getWidth() / 2, // Position X corrigée de la raquette (centre -> coin gauche)
                racket.getYPos(),                         // Position Y de la raquette
                racket.getWidth(),                        // Largeur de la raquette
                racket.getHeight()                        // Hauteur de la raquette
        );
    }
    

    public boolean isOutOfScreen(double screenHeight) {
        return y - radius > screenHeight;
    }

    public int getType() {
        return type;
    }

    public double getDuration() {
        return duration;
    }

    public void reduceDuration(double deltaTime) {
        duration -= deltaTime; // Réduit la durée restante du bonus
    }

    public boolean isExpired() {
        return duration <= 0; // Vérifie si le bonus a expiré
    }
}