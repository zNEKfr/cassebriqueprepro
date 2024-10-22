package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class BrickManager {
    private final boolean[][] bricks = new boolean[GameSettings.BRICK_ROWS][GameSettings.BRICK_COLS];
    private Image brickTexture;

    public BrickManager() {
        // Charger la texture depuis le dossier de ressources si elle existe
        brickTexture = new Image(getClass().getResourceAsStream("/org/openjfx/brick1.png"));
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
                    // Dessiner la texture de la brique
                    gc.drawImage(brickTexture, brickX, brickY, GameSettings.BRICK_WIDTH, GameSettings.BRICK_HEIGHT);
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
                    if (ball.xPos + ball.size >= brickX && ball.xPos <= brickX + GameSettings.BRICK_WIDTH
                            && ball.yPos + ball.size >= brickY && ball.yPos <= brickY + GameSettings.BRICK_HEIGHT) {
                        bricks[i][j] = false;
                        return true;
                    }
                }
            }
        }
        return false;
    }
}