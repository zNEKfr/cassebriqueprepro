package org.openjfx;
import org.openjfx.GameSettings;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Bonus {
    private double xPos;
    private double yPos;
    private double size = GameSettings.BONUS_SIZE; // Taille du bonus
    private double speed = GameSettings.BONUS_SPEED; // Vitesse de chute

    public Bonus(double x, double y) {
        this.xPos = x;
        this.yPos = y;
    }

    // Méthode pour faire descendre le bonus
    public void move() {
        yPos += speed;
    }

    // Méthode pour dessiner le bonus
    public void draw(GraphicsContext gc) {
        gc.setFill(Color.YELLOW);
        gc.fillOval(xPos, yPos, size, size);
    }

    // Vérifie si le bonus a été attrapé par la raquette
    public boolean checkRacketCollision(Racket racket) {
        return (yPos + size >= racket.getYPos() && yPos <= racket.getYPos() + racket.getHeight() &&
                xPos + size >= racket.getXPos() - racket.getWidth() / 2 &&
                xPos <= racket.getXPos() + racket.getWidth() / 2);
    }

    // Getter pour la position Y, utile pour savoir si le bonus est sorti de l'écran
    public double getYPos() {
        return yPos;
    }
}

