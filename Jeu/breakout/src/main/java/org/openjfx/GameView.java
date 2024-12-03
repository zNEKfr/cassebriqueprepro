package org.openjfx;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class GameView {
    private final GraphicsContext gc;
    private boolean isDarkMode;

    public GameView(GraphicsContext gc, boolean isDarkMode) {
        this.gc = gc;
        this.isDarkMode = isDarkMode;
    }

    public void renderStartScreen() {
        gc.setFill(isDarkMode ? Color.BLACK : Color.WHITE);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);

        gc.setFill(isDarkMode ? Color.WHITE : Color.BLACK);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Cliquez pour démarrer", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
    }

    public void renderPauseScreen() {
        gc.setFill(isDarkMode ? Color.BLACK : Color.WHITE);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);

        gc.setFill(isDarkMode ? Color.WHITE : Color.BLACK);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Jeu en pause", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
    }

    public void renderScene(GameState gameState, Ball ball, Racket racket, BrickManager brickManager, List<Bonus> bonuses) {
        gc.setFill(isDarkMode ? Color.BLACK : Color.WHITE);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);

        racket.draw(gc, isDarkMode);
        ball.draw(gc, isDarkMode);
        brickManager.drawBricks(gc, isDarkMode);

        gc.setFill(isDarkMode ? Color.WHITE : Color.BLACK);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText("Score: " + gameState.getScore(), 20, 30);
        gc.fillText("Niveau: " + gameState.getCurrentLevel(), GameSettings.WIDTH - 150, 30);

        for (Bonus bonus : bonuses) {
            bonus.draw(gc);
        }
    }
}