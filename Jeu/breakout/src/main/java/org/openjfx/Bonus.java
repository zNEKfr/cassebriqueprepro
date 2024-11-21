package org.openjfx;

import javafx.scene.canvas.GraphicsContext;

public abstract class Bonus {
    protected double x, y;
    protected int width = GameSettings.BONUS_SIZE;
    protected int height = GameSettings.BONUS_SIZE;
    protected final int speed = GameSettings.BONUS_SPEED;

    public Bonus(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void move() {
        y += speed;
    }

    public boolean isOutOfBound() {
        return y > GameSettings.HEIGHT;
    }

    public boolean checkRacketCollision(Racket racket) {
        return CollisionUtils.isColliding(x, y, width, height, 
                racket.getXPos() - racket.getWidth() / 2, 
                racket.getYPos() - racket.getHeight() / 2, 
                racket.getWidth(), 
                racket.getHeight());
    }

    public abstract void applyEffect(GameEngine gameEngine);

    public abstract void draw(GraphicsContext gc);

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }
}