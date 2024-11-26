package org.openjfx;


import java.util.ArrayList;
import java.util.List;

import javafx.scene.canvas.GraphicsContext;

public class BrickManager {
    private static BrickManager instance;
    private Brick lastCollidedBrick;
    private final List<Brick> bricks = new ArrayList<>();
    private int temporaryScoreBonus = 0;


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
                    Brick brick = createBrick(type, j * (brickWidth + 1), i * (brickHeight + 1), brickWidth, brickHeight);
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
    public void drawBricks(GraphicsContext gc, Boolean isDarkMode) {
        for (Brick brick : bricks) {
            brick.draw(gc, isDarkMode);
        }
    }

    //0 collision verticale brique détruite; 2 collision verticale;
    //1 collision horizontale(sur le flanc) brique détruite; 3 collision horizontale(sur le flanc); 4 équivalent false
    public int checkBrickCollision(Ball ball) {
        for (Brick brick : new ArrayList<>(bricks)) {
            if (!brick.isDestroyed()) {
                double cx = ball.getXPos();
                double cy = ball.getYPos();
                double radius = ball.getRadius();
    
                // Vérifier les collisions avec les coins
                if (CollisionUtils.isCollidingCorner(cx, cy, radius, brick.getX(), brick.getY()) ||
                    CollisionUtils.isCollidingCorner(cx, cy, radius, brick.getX() + brick.getWidth(), brick.getY()) ||
                    CollisionUtils.isCollidingCorner(cx, cy, radius, brick.getX(), brick.getY() + brick.getHeight()) ||
                    CollisionUtils.isCollidingCorner(cx, cy, radius, brick.getX() + brick.getWidth(), brick.getY() + brick.getHeight())) {
                    ball.reverseXSpeed(); // Rebondir en diagonale
                    ball.reverseYSpeed();
                    brick.onHit();
                    lastCollidedBrick = brick;
                    if (brick.isDestroyed()) {
                        bricks.remove(brick);
                        System.out.println("Collision avec un coin, brique détruite");
                        return 5; // Cas spécial pour les coins
                    } else {
                        System.out.println("Collision avec un coin, brique non détruite");
                        return 6; // Cas spécial pour les coins
                    }
                }
    
                // Vérifier d'abord les flancs pour les collisions horizontales
                if (brick.checkCollisionFlanc(ball)) {
                    brick.onHit();
                    lastCollidedBrick = brick;
                    if (brick.isDestroyed()) {
                        bricks.remove(brick);
                        System.out.println("1Collision horizontale, brique détruite (2)");
                        return 2;
                    } else {
                        System.out.println("aCollision horizontale, brique non détruite (3)");
                        return 3;
                    }
                }
    
                // Vérifier les collisions verticales
                if (brick.checkCollision(ball)) {
                    brick.onHit();
                    lastCollidedBrick = brick;
                    if (brick.isDestroyed()) {
                        bricks.remove(brick);
                        System.out.println("Collision verticale, brique détruite (0)");
                        return 0;
                    } else {
                        System.out.println("Collision verticale, brique non détruite (1)");
                        return 1;
                    }
                }
            }
        }
    
        //System.out.println("Aucune collision détectée (4)");
        return 4;
    }
    
    
    public Brick getLastCollidedBrick() {
        return lastCollidedBrick;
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

    public int getTemporaryScoreBonus() {
        return temporaryScoreBonus;
    }

    public void setTemporaryScoreBonus(int temporaryScoreBonus) {
        this.temporaryScoreBonus = temporaryScoreBonus;
    }
    
}
