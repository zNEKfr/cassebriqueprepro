package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BrickManager {
    private final boolean[][] bricks = new boolean[GameSettings.BRICK_ROWS][GameSettings.BRICK_COLS];
    private final List<Bonus> bonuses = new ArrayList<>();
    private final Random random = new Random();

    public BrickManager() {
        resetBricks();
    }

    public void resetBricks() {
        for (int i = 0; i < GameSettings.BRICK_ROWS; i++) {
            for (int j = 0; j < GameSettings.BRICK_COLS; j++) {
                bricks[i][j] = true;
            }
        }
        bonuses.clear();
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

        // Dessiner tous les bonus
        for (Bonus bonus : bonuses) {
            bonus.draw(gc);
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

                        // Générer un bonus avec une chance sur 5
                        if (random.nextInt(5) == 0) {
                            bonuses.add(new Bonus(brickX + GameSettings.BRICK_WIDTH / 2, brickY + GameSettings.BRICK_HEIGHT));
                        }

                        return true;
                    }
                }
            }
        }
        return false;
    }


    public boolean checkBrickCollisionblaster(Blaster blaster){
        for (int i = 0; i < GameSettings.BRICK_ROWS; i++) {
            for (int j = 0; j < GameSettings.BRICK_COLS; j++) {
                if (bricks[i][j]) {
                    double brickX = j * (GameSettings.BRICK_WIDTH + 5);
                    double brickY = i * (GameSettings.BRICK_HEIGHT + 5);
                    if ( blaster.getPositionx()+100>= brickX && blaster.getPositionx() <= brickX + GameSettings.BRICK_WIDTH-50
                    && blaster.getPositiony() >= brickY && blaster.getPositiony() <= brickY + GameSettings.BRICK_HEIGHT) {
                        bricks[i][j] = false;
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public void moveBonuses() {
        for (Bonus bonus : bonuses) {
            bonus.move();
        }

        // Supprimer les bonus qui sortent de l'écran
        bonuses.removeIf(bonus -> bonus.getYPos() > GameSettings.HEIGHT);
    }

    public List<Bonus> getBonuses() {
        return bonuses;
    }
}
    

   


