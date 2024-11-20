package org.openjfx;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javafx.scene.canvas.GraphicsContext;

public class BrickManager {
    private final List<Brick> bricks = new ArrayList<>();
    private final List<Bonus> bonuses = new ArrayList<>(); // Liste des bonus actifs
    private final Random random = new Random();

    public BrickManager() {
        resetBricks(); // Initialisation des briques au début
    }

    // Réinitialise les briques et les bonus
    public void resetBricks() {
        bricks.clear();
        bonuses.clear(); // Vider les bonus existants
        int rows = GameSettings.BRICK_ROWS;
        int cols = GameSettings.BRICK_COLS;
        int brickWidth = (int) GameSettings.BRICK_WIDTH;
        int brickHeight = (int) GameSettings.BRICK_HEIGHT;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int health = (int) (Math.random() * 3) + 1; // Attribue entre 1 et 3 points de vie
                Brick brick = new Brick(j * (brickWidth + 5), i * (brickHeight + 5), brickWidth, brickHeight, health);
                bricks.add(brick);
            }
        }
    }

    public void drawBricks(GraphicsContext gc) {
        for (Brick brick : bricks) {
            brick.draw(gc);
        }
        for (Bonus bonus : bonuses) {
            bonus.draw(gc); // Dessiner chaque bonus
        }
    }

    public boolean checkBrickCollision(Ball ball) {
        for (Brick brick : bricks) {
            if (!brick.isDestroyed() && brick.checkCollision(ball)) {
                brick.hit();
                if (brick.isDestroyed()) {
                    bricks.remove(brick);

                    // Génération de bonus aléatoire
                    if (random.nextInt(5) == 0) { // 20% de chance de générer un bonus
                        Bonus bonus = new Bonus(brick.getX() + GameSettings.BRICK_WIDTH / 2, brick.getY() + GameSettings.BRICK_HEIGHT);
                        bonuses.add(bonus);
                    }
                }
                return true;
            }
        }
        return false;
    }

    // Déplace les bonus vers le bas
    public void moveBonuses() {
        for (Bonus bonus : bonuses) {
            bonus.move();
        }
        bonuses.removeIf(Bonus::isOutOfScreen); // Supprime les bonus qui sortent de l'écran
    }

    // Retourne la liste des bonus actifs
    public List<Bonus> getBonuses() {
        return bonuses;
    }
}
    

    public boolean areAllBricksDestroyed() {
        return bricks.stream().allMatch(Brick::isDestroyed);
    }
}
