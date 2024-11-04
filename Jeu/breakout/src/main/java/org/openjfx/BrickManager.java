package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class BrickManager {
    private final Brick[][] bricks = new Brick[GameSettings.BRICK_ROWS][GameSettings.BRICK_COLS];
    private Image brickTexture;

    // Constructeur
    public BrickManager() {
        // Charger la texture depuis le dossier de ressources si elle existe
        brickTexture = new Image(getClass().getResourceAsStream("/org/openjfx/brick1.png"));
        resetBricks();
    }

    // Réinitialisation des briques (toutes les briques sont présentes et ont 3 coups à recevoir)
    public void resetBricks() {
        for (int i = 0; i < GameSettings.BRICK_ROWS; i++) {
            for (int j = 0; j < GameSettings.BRICK_COLS; j++) {
                bricks[i][j] = new Brick();  // Crée une nouvelle brique pour chaque position
            }
        }
    }

    // Méthode pour dessiner toutes les briques
    public void drawBricks(GraphicsContext gc) {
        for (int i = 0; i < GameSettings.BRICK_ROWS; i++) {
            for (int j = 0; j < GameSettings.BRICK_COLS; j++) {
                Brick brick = bricks[i][j];
                if (!brick.isDestroyed()) {  // Ne dessine que les briques qui ne sont pas encore détruites
                    double brickX = j * (GameSettings.BRICK_WIDTH + 5);
                    double brickY = i * (GameSettings.BRICK_HEIGHT + 5);
                    // Dessiner la texture de la brique
                    gc.drawImage(brickTexture, brickX, brickY, GameSettings.BRICK_WIDTH, GameSettings.BRICK_HEIGHT);
                }
            }
        }
    }

    // Méthode pour gérer les collisions entre la balle et les briques
    public int checkBrickCollision(Ball ball) {
        for (int i = 0; i < GameSettings.BRICK_ROWS; i++) {
            for (int j = 0; j < GameSettings.BRICK_COLS; j++) {
                Brick brick = bricks[i][j];
                if (!brick.isDestroyed()) {  // Vérifie uniquement les briques non détruites
                    double brickX = j * (GameSettings.BRICK_WIDTH + 5);
                    double brickY = i * (GameSettings.BRICK_HEIGHT + 5);

                    // Vérifie si la balle touche une brique
                    if (ball.xPos + ball.size >= brickX && ball.xPos <= brickX + GameSettings.BRICK_WIDTH
                            && ball.yPos + ball.size >= brickY && ball.yPos <= brickY + GameSettings.BRICK_HEIGHT) {

                        brick.hit();  // Diminue le nombre de coups restants pour cette brique
                        if(brick.isDestroyed()){
                            return 0;
                        }else{
                            return 1;
                        }
                    }
                }
            }
        }
        return 2;
    }
}
