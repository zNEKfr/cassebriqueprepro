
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
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);

        if (gameStarted) {
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(25));
            gc.fillText("Score: " + score, GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2 );

            ball.move();
            ball.checkWallCollision();
            racket.draw(gc);
            brickManager.drawBricks(gc);

            if (ball.checkRacketCollision(racket)) {
                ball.reverseYSpeed();
            }

            if (brickManager.checkBrickCollision(ball)) {
                ball.reverseYSpeed();
                score += 10;
            }

            ball.draw(gc);

            if (brickManager.areAllBricksDestroyed()) {
                gameStarted = false;
                gc.setFill(Color.GREEN);
                gc.setTextAlign(TextAlignment.CENTER);
                gc.fillText("You Win! Click to Restart", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
                ball.reset();
                brickManager.resetBricks();
            } else if (ball.isOutOfBound()) {
                gameStarted = false;
                gc.setFill(Color.RED);
                gc.setTextAlign(TextAlignment.CENTER);
                gc.fillText("Game Over! Click to Restart", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
                ball.reset();
                brickManager.resetBricks();
                score = 0;
            }
        } else {
            gc.setStroke(Color.YELLOW);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.strokeText("Click to Restart", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
            ball.reset();
        }
    }
}
