package org.openjfx.Model;

import org.openjfx.GameSettings;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

public class Racket {
    private double xPos = GameSettings.WIDTH / 2;
    private final double yPos = GameSettings.HEIGHT - 40;
    private int width = 80;
    private int height = 10;

    public void setXPos(double xPos) {
        // Limiter la position de la raquette aux bords de l'écran
        this.xPos = Math.max(width / 2, Math.min(xPos, GameSettings.WIDTH - width / 2));
    }

    public double getXPos() {
        return xPos;
    }

    public double getYPos() {
        return yPos;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void draw(GraphicsContext gc, Boolean isDarkMode) {
        // Dégradé pour effet métallique
        LinearGradient gradient = isDarkMode ? new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.GRAY), new Stop(1, Color.LIGHTGRAY)) : new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.LIGHTGRAY), new Stop(1, Color.GRAY));
        gc.setFill(gradient);
        gc.fillRect(xPos - width / 2, yPos - height / 2, width, height);
    }

    public void setWidth(int width){
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }
    public void moveLeft(){
        this.xPos-=40;
    }
    public void moveRight(){
        this.xPos+=40;
    }


     /**
     * Réinitialise la raquette à ses paramètres par défaut.
     */
    public void reset() {
        this.xPos = GameSettings.WIDTH / 2;
        this.width = 80;
        this.height = 10;
    }
}

