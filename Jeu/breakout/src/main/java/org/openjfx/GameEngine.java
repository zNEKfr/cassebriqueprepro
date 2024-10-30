package org.openjfx;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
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
    private boolean isDarkMode;
    private Button toggleThemeButton;

    public GameEngine(Canvas canvas, boolean isDarkMode, Button toggleThemeButton) {
        this.gc = canvas.getGraphicsContext2D();
        this.ball = new Ball();
        this.racket = new Racket();
        this.brickManager = new BrickManager();
        this.isDarkMode=isDarkMode;
        this.toggleThemeButton=toggleThemeButton;
    }
    public void setRacketPosition(double x) {
        double halfWidth = racket.getWidth() / 2;
        // Vérification des limites gauche et droite
        if (x - halfWidth < 0) {
            x = halfWidth; // Limite gauche
        } else if (x + halfWidth > GameSettings.WIDTH) {
            x = GameSettings.WIDTH - halfWidth; // Limite droite
        }
        racket.setXPos(x);
    }

    public void setDarkMode(boolean isDarkMode) {
        this.isDarkMode = isDarkMode;
    }

    public void startGame() {
        if (firstGame) {
            firstGame = false; 
        }
        gameStarted = true;
    }

    public void run() {
        Color backgroundColor = isDarkMode ? Color.BLACK : Color.WHITE;//ajustement en fonction du mode
        Color textColor = isDarkMode ? Color.WHITE : Color.BLACK;//ajustement en fonction du mode
        gc.setFill(backgroundColor);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);

        if (gameStarted) {
            toggleThemeButton.setVisible(false);//bouton de changement de mode qui disparait
            gc.setFill(textColor);
            gc.setFont(Font.font(25));
            gc.fillText("Score: " + score, GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);

            ball.move();
            ball.checkWallCollision();
            racket.draw(gc,isDarkMode);
            brickManager.drawBricks(gc,isDarkMode);

            if (ball.checkRacketCollision(racket)) {
                ball.reverseYSpeed();
            }

            if (brickManager.checkBrickCollision(ball)) {
                Audio.playSound("/org/openjfx/audio/casse.wav");
                ball.reverseYSpeed();
                score += 1;//incrémentation du score de 1
            }

            ball.draw(gc,isDarkMode);
            if (ball.isOutOfBound()) {
                gameStarted = false;
                brickManager.resetBricks();
                score = 0;
            }
        } else {
            toggleThemeButton.setVisible(true);
            gc.setStroke(Color.web("#465a0d"));//modification couleur
            gc.setTextAlign(TextAlignment.CENTER);
            gc.setFont(Font.font(50));//modification taille
            if(firstGame){
                gc.strokeText("Click to Start", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
            } else {
                    gc.strokeText("Click to Restart", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);//affichage différent entre la 1ère et les autres parties
            }
                ball.reset();
        }
    }
}
