package org.openjfx.Controller;

import org.openjfx.BreakOut;
import org.openjfx.View.MainMenu;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class InputHandler {
    private final GameState gameState;
    private final LevelManager levelManager;
    private final Stage stage; // Ajout de la référence à Stage
    private final GameEngine gameEngine; // Ajout de la référence à GameEngine
    private BreakOut breakOut;

    public InputHandler(GameState gameState, LevelManager levelManager,Stage stage,GameEngine gameEngine, BreakOut breakOut) {
        this.gameState = gameState;
        this.levelManager = levelManager;
        this.stage=stage;
        this.gameEngine=gameEngine;
        this.breakOut=breakOut;
    }

    public void handleUserInput(String input) {
        switch (input) {
            case "pause" -> {
                if (gameState.isGamePaused()) {
                    System.out.println("Reprise du jeu depuis la pause manuelle.");
                    gameState.setGamePaused(false); // Reprend le jeu
                } else if (gameState.isGameStarted()) {
                    System.out.println("Mise en pause du jeu.");
                    gameState.setGamePaused(true); // Met le jeu en pause
                }
                stage.getScene().getRoot().requestFocus(); // Redonne le focus après la pause
            }
            case "next" -> {
                if (gameState.isPaused()) { // Vérifiez que le jeu est en pause générale
                    System.out.println("Passage au niveau suivant.");
                    gameState.setPaused(false); // Désactive la pause générale
                    gameState.setGamePaused(false); // Par sécurité, désactive aussi la pause manuelle
                    gameState.setCurrentLevel(gameState.getCurrentLevel() + 1); // Passe au niveau suivant
    
                    if (gameState.getCurrentLevel() > gameState.getMaxLevels()) {
                        System.out.println("Tous les niveaux ont été terminés !");
                        gameState.setGameStarted(false); // Termine le jeu si tous les niveaux sont terminés
                    } else {
                        levelManager.loadLevel(); // Charge le nouveau niveau
                        System.out.println("Niveau " + gameState.getCurrentLevel() + " chargé.");
                    }
                } else {
                    System.out.println("Action 'Niveau suivant' désactivée en pleine partie.");
                }
            }
            case "retry" -> {
                if (gameState.isPaused()) { // Réinitialise uniquement si le jeu est en pause générale
                    System.out.println("Recommencer le niveau.");
                    levelManager.loadLevel();
                    gameState.setPaused(false); // Désactive la pause générale
                } else {
                    System.out.println("Action 'Recommencer' désactivée en pleine partie.");
                }
            }
            case "quit" -> {
                System.out.println("Quitter le jeu.");
                System.exit(0);
            }
            case "home" -> {
                if (gameState.isPaused() || !gameState.isGameStarted() || !gameState.isGamePaused()) {
                    System.out.println("Retour au menu principal.");
                    gameState.resetState(); // Réinitialise l'état du jeu
                    gameEngine.setMultiplayer(false);
                    MainMenu mainMenu = new MainMenu();
                    Scene mainMenuScene = mainMenu.createMainMenu(stage, gameState.getGameEngine(),breakOut);
                    gameEngine.setupInputHandling(mainMenuScene); // Configure les événements clavier
                    stage.setScene(mainMenuScene);
                    mainMenuScene.getRoot().requestFocus(); // Redonne le focus
                } else {
                    System.out.println("Action 'Retour au menu principal' désactivée en pleine partie.");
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