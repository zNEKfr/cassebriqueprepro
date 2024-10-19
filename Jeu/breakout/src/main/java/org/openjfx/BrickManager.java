package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class BrickManager {
    private final boolean[][] bricks = new boolean[GameSettings.BRICK_ROWS][GameSettings.BRICK_COLS];

    public BrickManager() {
        resetBricks();
    }

    public void resetBricks() {
        for (int i = 0; i < GameSettings.BRICK_ROWS; i++) {
            for (int j = 0; j < GameSettings.BRICK_COLS; j++) {
                bricks[i][j] = true;
            }
        }
    }

    public void drawBricks(GraphicsContext gc) {
        for (int i = 0; i < GameSettings.BRICK_ROWS; i++) {
            for (int j = 0; j < GameSettings.BRICK_COLS; j++) {
                if (bricks[i][j]) {
                    double brickX = j * (GameSettings.BRICK_WIDTH + 5);
                    double brickY = i * (GameSettings.BRICK_HEIGHT + 5);
                    gc.setFill(Color.BLUE);
                    gc.fillRect(brickX, brickY, GameSettings.BRICK_WIDTH, GameSettings.BRICK_HEIGHT);
                }
            }
        }
    }

    public boolean checkBrickCollision(Ball ball) {
        for (int i = 0; i < GameSettings.BRICK_ROWS; i++) {
            for (int j = 0; j < GameSettings.BRICK_COLS; j++) {
                if (bricks[i][j]) {
                    double brickX = j * (GameSettings.BRICK_WIDTH + 5);
                    double brickY = i * (GameSettings.BRICK_HEIGHT + 5);
                    if (ball.getXPos() + ball.getSize() >= brickX && ball.getXPos() <= brickX + GameSettings.BRICK_WIDTH
                            && ball.getYPos() + ball.getSize() >= brickY && ball.getYPos() <= brickY + GameSettings.BRICK_HEIGHT) {
                        bricks[i][j] = false;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean areAllBricksDestroyed() {
        for (int i = 0; i < GameSettings.BRICK_ROWS; i++) {
            for (int j = 0; j < GameSettings.BRICK_COLS; j++) {
                if (bricks[i][j]) {
                    return false; // Si on trouve une brique intacte, on retourne false.
                }
            }
        }
        return true; // Toutes les briques sont détruites, on retourne true.
    }
}