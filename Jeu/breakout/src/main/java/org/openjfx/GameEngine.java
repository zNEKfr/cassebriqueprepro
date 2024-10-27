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
    private boolean firstGame = true;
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
        if (firstGame) {
            firstGame = false; 
        }
        gameStarted = true;
    }

    public void run() {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);

        if (gameStarted) {
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(25));
            gc.fillText("Score: " + score, GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);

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
            
            if (ball.isOutOfBound()) {
                gameStarted = false;
                brickManager.resetBricks();
                score = 0;
            }
        } else {
            gc.setStroke(Color.YELLOW);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.setFont(Font.font(25));
            if(firstGame){
                gc.strokeText("Click to Start", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
            } else {
                gc.strokeText("Click to Restart", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
            }
                ball.reset();
        }
    }
}
