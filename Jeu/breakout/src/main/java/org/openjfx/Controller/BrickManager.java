package org.openjfx.Controller;

import java.util.ArrayList;
import java.util.List;

import org.openjfx.GameSettings;
import org.openjfx.Model.Ball;
import org.openjfx.Model.Blaster;
import org.openjfx.Model.Brick.BonusBrick;
import org.openjfx.Model.Brick.Brick;
import org.openjfx.Model.Brick.StandardBrick;
import org.openjfx.Model.Brick.UnbreakableBrick;
import org.openjfx.Model.Level;
import org.openjfx.network.GameClient;

import javafx.scene.canvas.GraphicsContext;

/**
 * Classe gestionnaire des briques dans le jeu de casse-brique.
 * Elle est responsable de la création, du stockage, du dessin et de la gestion des collisions des briques.
 * Implémente le pattern Singleton pour garantir une instance unique.
 */
public class BrickManager {
    private static BrickManager instance; // Instance unique pour le singleton
    private Brick lastCollidedBrick; // Dernière brique en collision
    public final List<Brick> bricks = new ArrayList<>(); // Liste des briques du niveau actuel
    private int temporaryScoreBonus = 0; // Bonus temporaire accordé pour certaines collisions

    /**
     * Réinitialise toutes les briques pour un nouveau niveau en chargeant les données du niveau spécifié.
     *
     * @param levelNumber Le numéro du niveau à charger.
     */
    public void resetBricks(int levelNumber) {
        bricks.clear();
        int[][] levelData = Level.getLevel(levelNumber);
        loadLevel(levelData);
    }

    /**
     * Charge les données du niveau et initialise les briques correspondantes.
     *
     * @param levelData Données du niveau sous forme de tableau 2D.
     */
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

    /**
     * Crée une brique en fonction de son type et de ses coordonnées.
     *
     * @param type   Type de la brique (1: standard, 2: indestructible, 3: bonus).
     * @param x      Position X de la brique.
     * @param y      Position Y de la brique.
     * @param width  Largeur de la brique.
     * @param height Hauteur de la brique.
     * @return Une instance de brique correspondant au type donné.
     */
    private Brick createBrick(int type, double x, double y, int width, int height) {
        switch (type) {
            case 1 -> {
                return new StandardBrick(x, y, width, height, 3);
            }
            case 2 -> {
                return new UnbreakableBrick(x, y, width, height);
            }
            case 3 -> {
                return new BonusBrick(x, y, width, height);
            }
            default -> throw new IllegalArgumentException("Type de brique inconnu : " + type);
        }
    }

    /**
     * Dessine toutes les briques sur le contexte graphique spécifié.
     *
     * @param gc         Contexte graphique où les briques seront dessinées.
     * @param isDarkMode Indique si le mode sombre est activé.
     */
    public void drawBricks(GraphicsContext gc, Boolean isDarkMode) {
        for (Brick brick : bricks) {
            brick.draw(gc, isDarkMode);
        }
    }

    /**
     * Vérifie les collisions entre une balle et les briques.
     *
     * @param ball La balle pour laquelle vérifier les collisions.
     * @return Un code indiquant le type de collision :
     *         0: Collision verticale avec destruction,
     *         1: Collision horizontale avec destruction,
     *         2: Collision verticale sans destruction,
     *         3: Collision horizontale sans destruction,
     *         4: Aucune collision,
     *         5: Collision avec un coin (brique détruite),
     *         6: Collision avec un coin (brique non détruite).
     */
    public int checkBrickCollision(Ball ball) {
        for (Brick brick : new ArrayList<>(bricks)) {
            if (!brick.isDestroyed()) {
                double cx = ball.getXPos();
                double cy = ball.getYPos();
                double radius = ball.getRadius();
    
                // Collision avec les coins
                if (CollisionUtils.isCollidingCorner(cx, cy, radius, brick.getX(), brick.getY()) ||
                    CollisionUtils.isCollidingCorner(cx, cy, radius, brick.getX() + brick.getWidth(), brick.getY()) ||
                    CollisionUtils.isCollidingCorner(cx, cy, radius, brick.getX(), brick.getY() + brick.getHeight()) ||
                    CollisionUtils.isCollidingCorner(cx, cy, radius, brick.getX() + brick.getWidth(), brick.getY() + brick.getHeight())) {
                    ball.reverseXSpeed();
                    ball.reverseYSpeed();
                    handleBrickHit(brick);
                    return brick.isDestroyed() ? 5 : 6;
                }
    
                // Collision horizontale
                if (brick.checkCollisionFlanc(ball)) {
                    handleBrickHit(brick);
                    return brick.isDestroyed() ? 2 : 3;
                }
    
                // Collision verticale
                if (brick.checkCollision(ball)) {
                    handleBrickHit(brick);
                    return brick.isDestroyed() ? 0 : 1;
                }
            }
        }
        return 4; // Aucune collision
    }
    

    /**
     * Retourne la dernière brique en collision.
     *
     * @return La dernière brique en collision ou null si aucune collision.
     */
    public Brick getLastCollidedBrick() {
        return lastCollidedBrick;
    }

    /**
     * Retourne l'instance unique de BrickManager (Singleton).
     *
     * @return L'instance unique de BrickManager.
     */
    public static BrickManager getInstance() {
        if (instance == null) {
            instance = new BrickManager();
        }
        return instance;
    }

    /**
     * Vérifie si toutes les briques destructibles sont détruites.
     *
     * @return true si toutes les briques destructibles sont détruites, sinon false.
     */
    public boolean areAllBricksDestroyed() {
        return bricks.stream()
                     .filter(brick -> !(brick instanceof UnbreakableBrick))
                     .allMatch(Brick::isDestroyed);
    }

    /**
     * Retourne le bonus de score temporaire.
     *
     * @return Le bonus de score temporaire.
     */
    public int getTemporaryScoreBonus() {
        return temporaryScoreBonus;
    }

    /**
     * Définit le bonus de score temporaire.
     *
     * @param temporaryScoreBonus Le bonus de score temporaire à définir.
     */
    public void setTemporaryScoreBonus(int temporaryScoreBonus) {
        this.temporaryScoreBonus = temporaryScoreBonus;
    }

    /**
 * Vérifie si le blaster entre en collision avec une brique et retourne la brique en collision.
 *
 * @param blaster Le blaster dont la collision doit être vérifiée.
 * @return La brique en collision avec le blaster, ou null s'il n'y a pas de collision.
 */
public Brick checkBlasterCollision(Blaster blaster) {
    for (Brick brick : bricks) { // Parcourt la liste des briques gérées par BrickManager
        if (!brick.isDestroyed() && 
            CollisionUtils.isBlasterCollidingWithBrick(blaster, brick)) {
            return brick; // Retourne la brique en collision
        }
    }
    return null; // Pas de collision
}

private void handleBrickHit(Brick brick) {
    brick.onHit(); // Réduire la santé de la brique

    // Notifier le serveur uniquement si la brique est destructible
    if (!(brick instanceof UnbreakableBrick)) {
        notifyServerBrickHit(brick);
    }

    // Supprimer la brique si elle est détruite
    if (brick.isDestroyed()) {
        bricks.remove(brick);
    }
}




private void notifyServerBrickHit(Brick brick) {
    GameClient.sendMessage("lololo");
    String message = "BRICK_HIT " + brick.getX() + " " + brick.getY() + " " + brick.getHealth();
    System.out.println("Message envoyé au serveur : " + message);
    GameClient.sendMessage(message);

}


/**
 * Retourne la liste des briques du niveau actuel.
 *
 * @return La liste des briques.
 */
public List<Brick> getBricks() {
    return bricks;
}








    
    

    
}