package org.openjfx.View;

import org.openjfx.Controller.GameState;
import org.openjfx.GameSettings;
import org.openjfx.Model.Bonus;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class GameRenderer {
    private final GraphicsContext gc;
    private final GameState gameState;
    private boolean isDarkMode;
    private final Button toggleThemeButton;

    public GameRenderer(GraphicsContext gc, GameState gameState, boolean isDarkMode, Button toggleThemeButton) {
        this.gc = gc;
        this.gameState = gameState;
        this.isDarkMode = isDarkMode;
        this.toggleThemeButton = toggleThemeButton;
    }

    public void setDarkMode(boolean isDarkMode) {
        this.isDarkMode = isDarkMode;
    }

    public void renderScene() {
        toggleThemeButton.setVisible(false);
        Color backgroundColor = isDarkMode ? Color.BLACK : Color.WHITE;
        Color textColor = isDarkMode ? Color.WHITE : Color.BLACK;

        // Effacer l'écran
        gc.setFill(backgroundColor);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);

        // Dessiner les éléments du jeu
        gameState.getRacket().draw(gc, isDarkMode);

        if (gameState.isMultiplayer()) {
            gameState.getRacketPlayer2().draw(gc, isDarkMode); // Dessiner la raquette du joueur 2 en mode multijoueur
        }

        gameState.getBall().draw(gc, isDarkMode);
        gameState.getBrickManager().drawBricks(gc, isDarkMode);
        if (gameState.getBlaster().getblasterbonus()) {
            gameState.getBlaster().draw(gc);
        }
        // Afficher les informations du jeu
        gc.setFill(textColor);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText("Score: " + gameState.getScore(), 20, 30);
        gc.fillText("Niveau: " + gameState.getCurrentLevel(), GameSettings.WIDTH - 150, 30);
        gc.fillText("Temps: " + gameState.getDisplayedTime() + "s", 20, 60);
        gc.fillText("Record: " + (gameState.getBestTime() == Long.MAX_VALUE ? "N/A" : gameState.getBestTime() + "s"), 20, 90);

        // Dessiner les bonus actifs
        for (Bonus bonus : gameState.getActiveBonuses()) {
            bonus.draw(gc);
            
        }

        // Afficher le message du bonus actif
        if (!gameState.getActiveBonusMessage().isEmpty()) {
            gc.setFill(textColor);
            gc.setFont(Font.font(30));
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText(gameState.getActiveBonusMessage(), GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
        }
    }

    public void renderStartScreen() {
        toggleThemeButton.setVisible(true);
        Color backgroundColor = isDarkMode ? Color.BLACK : Color.WHITE;
        Color textColor = isDarkMode ? Color.WHITE : Color.BLACK;
        gameState.getBlaster().desactiverblaster();
        gc.setFill(backgroundColor);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);
        gc.setFill(textColor);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Cliquez pour démarrer", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
    }

    public void renderPauseScreen() {
        Color backgroundColor = isDarkMode ? Color.BLACK : Color.WHITE;
        Color textColor = isDarkMode ? Color.WHITE : Color.BLACK;

        gc.setFill(backgroundColor);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);
        gameState.getBlaster().desactiverblaster();
        gc.setFill(textColor);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Niveau terminé !", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 3);
        gc.fillText("Appuyez sur :", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
        gc.fillText("[N] pour le niveau suivant", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2 + 30);
        gc.fillText("[R] pour recommencer", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2 + 60);
        gc.fillText("[A] pour quitter", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2 + 90);
    }

    public void renderPauseScreenGame() {
        Color backgroundColor = isDarkMode ? Color.BLACK : Color.WHITE;
        Color textColor = isDarkMode ? Color.WHITE : Color.BLACK;

        gc.setFill(backgroundColor);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);
        gameState.getBlaster().desactiverblaster();
        gc.setFill(textColor);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Jeu en pause", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
        gc.fillText("Appuyez sur [P] ou [ESPACE] pour reprendre", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2 + 40);
        gc.fillText("Appuyez sur [H] pour retourner à l'accueil", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2 + 80);
        gc.fillText("Appuyez sur [Q] pour quitter", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2 + 120); // Ajouté
    }
    
}