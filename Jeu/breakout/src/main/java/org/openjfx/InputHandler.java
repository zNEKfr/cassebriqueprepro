package org.openjfx;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class InputHandler {
    private final GameState gameState;
    private final LevelManager levelManager;
    private final Stage stage; // Ajout de la référence à Stage

    public InputHandler(GameState gameState, LevelManager levelManager,Stage stage) {
        this.gameState = gameState;
        this.levelManager = levelManager;
        this.stage=stage;
    }

    public void handleUserInput(String input) {
        if ("pause".equals(input)) {
            // Si le jeu est en pause, reprenez-le
            if (gameState.isGamePaused()) {
                gameState.setGamePaused(false); // Désactive le menu pause
                System.out.println("Le jeu reprend !");
            } else if (gameState.isGameStarted()) {
                gameState.setGamePaused(true); // Active le menu pause
                System.out.println("Le jeu est en pause !");
            }
            stage.getScene().getRoot().requestFocus(); // Redonne le focus après la pause
            return; // Arrête ici pour éviter de continuer dans le switch
        }
            switch (input) {
                case "next" -> {
                    gameState.setCurrentLevel(gameState.getCurrentLevel() + 1);
                    if (gameState.getCurrentLevel() > gameState.getMaxLevels()) {
                        gameState.setGameStarted(false);
                    } else {
                        levelManager.loadLevel();
                    }
                    gameState.setGamePaused(false);
                }
                case "retry" -> {
                    levelManager.loadLevel();
                    gameState.setGamePaused(false);
                }
                case "quit" -> System.exit(0);
                case "home" -> {
                    gameState.resetState(); // Réinitialise l'état du jeu
                    MainMenu mainMenu = new MainMenu();
                    Scene mainMenuScene = mainMenu.createMainMenu(stage, gameState.getGameEngine()); // Passez GameEngine
                    stage.setScene(mainMenuScene);
                    mainMenuScene.getRoot().requestFocus(); // Redonne le focus
                }
                default -> throw new IllegalArgumentException("Input non pris en charge : " + input);
            }
    }
    
    

    public void setRacketPosition(double x) {
        if (!gameState.isPaused() && !gameState.isGamePaused()) {
            gameState.getRacket().setXPos(x);
        }
    }
}