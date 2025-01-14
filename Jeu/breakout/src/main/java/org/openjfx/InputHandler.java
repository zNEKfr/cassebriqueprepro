package org.openjfx;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class InputHandler {
    private final GameState gameState;
    private final LevelManager levelManager;
    private final Stage stage; // Ajout de la référence à Stage
    private final GameEngine gameEngine; // Ajout de la référence à GameEngine

    public InputHandler(GameState gameState, LevelManager levelManager,Stage stage,GameEngine gameEngine) {
        this.gameState = gameState;
        this.levelManager = levelManager;
        this.stage=stage;
        this.gameEngine=gameEngine;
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
                // Passer au niveau suivant uniquement si le jeu est en pause ou terminé
                if (gameState.isGamePaused() || !gameState.isGameStarted()) {
                    gameState.setCurrentLevel(gameState.getCurrentLevel() + 1);
                    if (gameState.getCurrentLevel() > gameState.getMaxLevels()) {
                        gameState.setGameStarted(false);
                    } else {
                        levelManager.loadLevel();
                    }
                    gameState.setGamePaused(false);
                } else {
                    System.out.println("Impossible de passer au niveau suivant en pleine partie.");
                }
            }
            case "retry" -> {
                // Recommencer uniquement si le jeu est en pause ou terminé
                if (gameState.isGamePaused() || !gameState.isGameStarted()) {
                    levelManager.loadLevel();
                    gameState.setGamePaused(false);
                } else {
                    System.out.println("Impossible de recommencer en pleine partie.");
                }
            }
            case "quit" -> System.exit(0); // Quitter à tout moment
            case "home" -> {
                // Retour au menu principal uniquement si le jeu est en pause ou terminé
                if (gameState.isGamePaused() || !gameState.isGameStarted()) {
                    gameState.resetState(); // Réinitialise l'état du jeu
                    MainMenu mainMenu = new MainMenu();
                    Scene mainMenuScene = mainMenu.createMainMenu(stage, gameState.getGameEngine());
                    gameEngine.setupInputHandling(mainMenuScene); // Configure les événements clavier
                    stage.setScene(mainMenuScene);
                    mainMenuScene.getRoot().requestFocus(); // Redonne le focus
                } else {
                    System.out.println("Impossible de retourner au menu principal en pleine partie.");
                }
            }
            default -> System.out.println("Input non pris en charge : " + input);
        }
    }
    
    
    

    public void setRacketPosition(double x) {
        if (!gameState.isPaused() && !gameState.isGamePaused()) {
            gameState.getRacket().setXPos(x);
        }
    }
}