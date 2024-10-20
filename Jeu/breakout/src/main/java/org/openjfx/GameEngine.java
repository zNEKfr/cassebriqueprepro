
package org.openjfx;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;


public class GameEngine {
    private final GraphicsContext gc;
    private final Ball ball;
    private final Racket racket;
    private final BrickManager brickManager;
    private boolean gameStarted = false;
    private int score = 0;

    public GameEngine(Canvas canvas) {
        this.gc = canvas.getGraphicsContext2D();
        this.ball = new Ball();
        this.racket = new Racket();
        this.brickManager = new BrickManager();
    }

    public void setRacketPosition(double x) {
        racket.setXPos(x);
    }

    public void startGame() {
        gameStarted = true;
    }

    public void run() {
    // Effacer le fond de l'écran pour redessiner chaque frame.
    gc.setFill(Color.BLACK);
    gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);

    if (gameStarted) {
        // Affichage du score en haut de l'écran pour éviter la superposition avec les briques.
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));
        gc.fillText("Score: " + score, GameSettings.WIDTH/2,GameSettings.HEIGHT/2);

        // Déplacer et gérer la balle.
        ball.move();
        ball.checkWallCollision();
        ball.draw(gc);

        // Dessiner la raquette.
        racket.draw(gc);

        // Dessiner les briques et les bonus.
        brickManager.drawBricks(gc);
        brickManager.moveBonuses();

        // Vérifier la collision de la balle avec la raquette.
        if (ball.checkRacketCollision(racket)) {
            ball.reverseYSpeed();
        }

        // Vérifier la collision de la balle avec les briques.
        if (brickManager.checkBrickCollision(ball)) {
            ball.reverseYSpeed();
            score += 10;
        }

        // Vérifier les collisions des bonus avec la raquette.
        for (Bonus bonus : brickManager.getBonuses()) {
            if (bonus.checkRacketCollision(racket)) {
                System.out.println("Bonus attrapé !");
                brickManager.getBonuses().remove(bonus);
                break;
            }
        }

        // Vérifier si toutes les briques ont été détruites.
        if (brickManager.areAllBricksDestroyed()) {
            gameStarted = false;
            gc.setFill(Color.GREEN);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("You Win! Click to Restart", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
            ball.reset();
            brickManager.resetBricks();
        } 
        // Vérifier si la balle est sortie de l'écran.
        else if (ball.isOutOfBound()) {
            gameStarted = false;
            gc.setFill(Color.RED);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText("Game Over! Click to Restart", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
            ball.reset();
            brickManager.resetBricks();
            score = 0;
        }
    } 
    // Si le jeu n'a pas encore démarré.
    else {
        gc.setStroke(Color.YELLOW);
        gc.setTextAlign(TextAlignment.CENTER);
        gc.strokeText("Click to Restart", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
        ball.reset();
    }
}


}
