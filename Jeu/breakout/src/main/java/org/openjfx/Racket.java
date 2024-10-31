package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Racket {
    private double xPos = GameSettings.WIDTH / 2;
    private final double yPos = GameSettings.HEIGHT - 40;
    private final int width = 50;
    private final int height = 10;

    public void setXPos(double xPos) {
        this.xPos = xPos;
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

    public int getHeight(){
        return height;
    }

    public void draw(GraphicsContext gc) {
        gc.setFill(Color.WHITE);
        gc.fillRect(xPos - width / 2, yPos - height / 2, width, height);
    }
}
