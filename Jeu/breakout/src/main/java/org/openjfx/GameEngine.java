package org.openjfx;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class GameEngine {
    private final GraphicsContext gc;
    private Ball ball;
    private Racket racket;
    private final BrickManager brickManager = BrickManager.getInstance();
    private boolean gameStarted = false;
    private boolean gamePaused = false;
    private boolean paused = false;
    private int score = 0;
    private int currentLevel = 1;
    private final int maxLevels = 2;
    private boolean isDarkMode;
    private Button toggleThemeButton;

    public GameEngine(Canvas canvas, boolean isDarkMode,gcd . Button toggleThemeButton) {
        this.gc = canvas.getGraphicsContext2D();
        this.ball = new Ball();
        this.racket = new Racket();
        this.isDarkMode = isDarkMode;
        this.toggleThemeButton = toggleThemeButton;
    }

    public void setRacketPosition(double x) {
        if (!paused && !gamePaused) {
            racket.setXPos(x);
        }
    }

    public void handleUserInput(String input) {
        if (paused) {
            if ("pause".equals(input)) {
                paused = false;
            } else if ("menu".equals(input)) {
                goToMainMenu();
            }
        } else {
            if ("pause".equals(input)) {
                paused = true;
            }
        }

        if (gamePaused) {
            switch (input) {
                case "next" -> {
                    currentLevel++;
                    if (currentLevel > maxLevels) {
                        goToMainMenu();
                    } else {
                        loadLevel();
                    }
                    gamePaused = false;
                }
                case "retry" -> {
                    loadLevel();
                    gamePaused = false;
                }
                case "menu" -> goToMainMenu();
                case "quit" -> System.exit(0);
            }
        }
    }

    private void goToMainMenu() {
        Stage stage = (Stage) gc.getCanvas().getScene().getWindow();
        MainMenu mainMenu = new MainMenu();
        try {
            mainMenu.start(stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setDarkMode(boolean isDarkMode) {
        this.isDarkMode = isDarkMode;
    }

    public void startGame() {
        gameStarted = true;
        gamePaused = false;
        paused = false;
        resetGame();
    }

    public void run() {
        if (!gameStarted) {
            toggleThemeButton.setVisible(true);
            renderStartScreen();
            return;
        }

        if (paused) {
            renderPauseScreenGeneral();
            return;
        }

        if (gamePaused) {
            renderPauseScreen();
            return;
        }

        updateGameLogic();
        renderScene();
    }

    private void resetGame() {
        score = 0;
        currentLevel = 1;
        loadLevel();
        ball.reset();
    }

    private void loadLevel() {
        brickManager.resetBricks(currentLevel);
        score = 0;
        ball.reset();
    }

    private void updateGameLogic() {
        ball.move();
        ball.checkWallCollision();
        handleBallCollisions();
        handleBrickCollisions();
        handleLevelProgression();
    }

    private void handleBallCollisions() {
        if (ball.checkRacketCollision(racket)) {
            score += 5;
        }

        if (ball.isOutOfBound()) {
            gameStarted = false;
        }
    }

    private void handleBrickCollisions() {
        int collisionType = brickManager.checkBrickCollision(ball);
        Brick collidedBrick = brickManager.getLastCollidedBrick();
        switch (collisionType) {
            case 0, 1 -> ball.reverseYSpeed();
            case 2, 3 -> ball.reverseXSpeed();
            case 5, 6 -> {
                ball.reverseXSpeed();
                ball.reverseYSpeed();
                handleBonus(collidedBrick);
            }
        }
    }

    private void handleBonus(Brick collidedBrick) {
        if (collidedBrick instanceof BonusBrick) {
            score += 10;
            // Ajoutez ici des actions spécifiques au bonus
        } else {
            score += 5;
        }
    }

    private void handleLevelProgression() {
        if (brickManager.areAllBricksDestroyed()) {
            gamePaused = true;
        }
    }

    private void renderScene() {
        gc.setFill(isDarkMode ? Color.BLACK : Color.WHITE);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);
        racket.draw(gc, isDarkMode);
        ball.draw(gc, isDarkMode);
        brickManager.drawBricks(gc, isDarkMode);
    }

    private void renderStartScreen() {
        gc.setFill(isDarkMode ? Color.BLACK : Color.WHITE);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);
        gc.setFill(isDarkMode ? Color.WHITE : Color.BLACK);
        gc.setFont(Font.font(30));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Cliquez pour démarrer", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
    }

    private void renderPauseScreenGeneral() {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Jeu en pause", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
    }

    private void renderPauseScreen() {
        gc.setFill(isDarkMode ? Color.BLACK : Color.WHITE);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);
        gc.setFill(isDarkMode ? Color.WHITE : Color.BLACK);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Niveau terminé !", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
    }
}
