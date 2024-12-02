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
        double ballX = ball.getXPos();
        double ballY = ball.getYPos();
        double radius = ball.getRadius();
        // Vérification si le cercle (balle) intersecte le rectangle (brique)
        return CollisionUtils.isCircleCollidingWithRectangle(ballX, ballY, radius, x, y, width, height);
    }

    public boolean checkCollisionFlanc(Ball ball) {
        boolean isColliding = CollisionUtils.isCircleCollidingWithFlanc(
                ball.getXPos(), ball.getYPos(), ball.getRadius(),
                x, y, width, height
        );
    
        if (isColliding) {
            // Si une collision est détectée avec un flanc, inverser la vitesse horizontale
            Audio.playSound("/org/openjfx/audio/casse.wav");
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
