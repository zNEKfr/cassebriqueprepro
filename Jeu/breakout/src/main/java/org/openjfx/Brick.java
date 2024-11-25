package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public abstract class Brick {
    protected double x, y;
    protected int width, height;
    protected int health;
    protected Color colordark, colornodark;

    public Brick(double x, double y, int width, int height, int health) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.health = health;
        updateColor();
    }

    protected abstract void updateColor();

    public abstract void onHit(); // Surchargée dans les sous-classes

    public boolean isDestroyed() {
        return health <= 0;
    }

    public void draw(GraphicsContext gc, Boolean isDarkMode) {
        if (!isDestroyed()) {
            gc.setFill(isDarkMode ? colordark : colornodark);
            gc.fillRect(x, y, width, height);
        }
    }

    public boolean checkCollision(Ball ball) {
        return CollisionUtils.isColliding(ball.getXPos(), ball.getYPos(), ball.getSize(), ball.getSize(), x, y, width, height);
    }

    public boolean checkCollisionFlanc(Ball ball) {
        return CollisionUtils.isCollidingFlanc(ball.getXPos(), ball.getYPos(), ball.getSize(), ball.getSize(), x, y, width, height);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
