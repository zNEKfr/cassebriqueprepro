package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Brick {
    private double x;
    private double y;
    private int width;
    private int height;
    private int health; // Points de vie de la brique
    private Color color;

    public Brick(double x, double y, int width, int height, int health) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.health = health;
        updateColor();
    }

    public void hit() {
        if (health > 0) {
            health--; // Réduit la santé de la brique lors d’un impact
            updateColor(); // Met à jour la couleur en fonction des points de vie restants
        }
    }

    public boolean isDestroyed() {
        return health <= 0;
    }

    private void updateColor() {
        switch (health) {
            case 3: color = Color.RED; break;
            case 2: color = Color.ORANGE; break;
            case 1: color = Color.YELLOW; break;
            default: color = Color.TRANSPARENT;
        }
    }

    public void draw(GraphicsContext gc) {
        if (!isDestroyed()) {
            gc.setFill(color);
            gc.fillRect(x, y, width, height);
        }
    }

    public boolean checkCollision(Ball ball) {
        return CollisionUtils.isColliding(ball.getXPos(), ball.getYPos(), ball.getSize(), ball.getSize(), x, y, width, height);
    }

    // Méthodes d'accès pour x et y
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
