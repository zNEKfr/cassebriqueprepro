package org.openjfx;


import java.util.ArrayList;
import java.util.List;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class BrickManager {
    private static BrickManager instance;
    private final List<Brick> bricks = new ArrayList<>();
    private final List<Bonus> bonuses = new ArrayList<>();

    public void resetBricks(int levelNumber) {
        bricks.clear();
        int[][] levelData = Level.getLevel(levelNumber);
        loadLevel(levelData);
    }

    private void loadLevel(int[][] levelData) {
        int rows = levelData.length;
        int cols = levelData[0].length;
        int brickWidth = (int) GameSettings.BRICK_WIDTH;
        int brickHeight = (int) GameSettings.BRICK_HEIGHT;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int type = levelData[i][j];
                if (type != 0) {
                    Brick brick = createBrick(type, j * (brickWidth + 5), i * (brickHeight + 5), brickWidth, brickHeight);
                    bricks.add(brick);
                }
            }
        }
    }

    private Brick createBrick(int type, double x, double y, int width, int height) {
        switch (type) {
            case 1 -> {
                return new StandardBrick(x, y, width, height, 3); // Brique standard
            }
            case 2 -> {
                return new UnbreakableBrick(x, y, width, height); // Brique indestructible
            }
            case 3 -> {
                return new BonusBrick(x, y, width, height); // Brique bonus
            }
            default -> throw new IllegalArgumentException("Type de brique inconnu : " + type);
        }
    }

    // Méthode pour dessiner toutes les briques
    public void drawBricks(GraphicsContext gc) {
        for (Brick brick : bricks) {
            brick.draw(gc);
        }
    }

    //0 collision verticale brique détruite; 2 collision verticale;
    //1 collision horizontale(sur le flanc) brique détruite; 3 collision horizontale(sur le flanc); 4 équivalent false
    public int checkBrickCollision(Ball ball) {
        for (Brick brick : bricks) {
            if (!brick.isDestroyed() && brick.checkCollision(ball)) {
                brick.onHit();
                if (brick.isDestroyed()) {
                    bricks.remove(brick);
                    return 0;
                }else{
                    return 1;
                }
            }
            if (!brick.isDestroyed() && brick.checkCollisionFlanc(ball)) {
                brick.onHit();
                if (brick.isDestroyed()) {
                    bricks.remove(brick);
                    return 2;
                }else{
                    return 3;
                }
            }
        }
        return 4;
    }

    public List<Bonus> getBonuses() {
        return bonuses;
    }
    
    public void addBonus(Bonus bonus) {
        bonuses.add(bonus);
    }
    
    public void drawBonuses(GraphicsContext gc) {
        for (Bonus bonus : bonuses) {
            bonus.draw(gc);
        }
    }
    
    public void moveBonuses() {
        bonuses.forEach(Bonus::move);
    }

    public static BrickManager getInstance() {
        if (instance == null) {
            instance = new BrickManager();
        }
        return instance;
    }

    // Méthode pour vérifier si toutes les briques sont détruites
    public boolean areAllBricksDestroyed() {
        return bricks.stream()
                     .filter(brick -> !(brick instanceof UnbreakableBrick)) // Ignore les briques indestructibles
                     .allMatch(Brick::isDestroyed); // Vérifie si toutes les briques destructibles sont détruites
    }
    
}
