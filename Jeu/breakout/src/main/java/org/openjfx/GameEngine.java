package org.openjfx;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class GameEngine {
    private final GameState gameState;
    private final GameRenderer gameRenderer;
    private final InputHandler inputHandler;
    private final BonusManager bonusManager;
    private final CollisionUtils collisionUtils;
    private final LevelManager levelManager;
    private final TimeManager timeManager;
    private boolean isDarkMode;
    private final Button toggleThemeButton;
    private final Canvas canvas;

    public GameEngine(Canvas canvas, boolean isDarkMode, Button toggleThemeButton,Stage stage) {
        this.canvas=canvas;
        this.isDarkMode = isDarkMode;
        this.toggleThemeButton = toggleThemeButton;
        this.gameState = new GameState();
        this.gameState.setGameEngine(this);

        this.gameRenderer = new GameRenderer(canvas.getGraphicsContext2D(), gameState, isDarkMode, toggleThemeButton);
        this.levelManager = new LevelManager(gameState);
        this.bonusManager = new BonusManager(gameState);
        this.collisionUtils = new CollisionUtils(gameState, bonusManager);
        this.inputHandler = new InputHandler(gameState, levelManager,stage,this);
        this.timeManager = new TimeManager(gameState);
    }

    public void run() {
        if (!gameState.isGameStarted()) {
            toggleThemeButton.setVisible(true);
            gameRenderer.renderStartScreen();
            return;
        }
    
        if (gameState.isPaused()) {
            System.out.println("Le jeu est en pause générale.");
            gameRenderer.renderPauseScreen();
            return;
        }
    
        if (gameState.isGamePaused()) {
            System.out.println("Affichage du menu de fin de niveau.");
            gameRenderer.renderPauseScreenGame(); // Menu de fin de niveau
            return;
        }
    
        updateGameLogic();
        gameRenderer.renderScene();
    }
    

    private void updateGameLogic() {
        gameState.getBall().move();
        gameState.getBall().checkWallCollision();
        collisionUtils.handleCollisions();
        levelManager.handleLevelProgression();
        bonusManager.updateBonuses();
        timeManager.updateTime();
        gameState.updateBlaster();
    }

    // Méthodes pour interagir avec InputHandler
    public void setRacketPosition(double x) {
        inputHandler.setRacketPosition(x);
    }

    public void handleUserInput(String input) {
        inputHandler.handleUserInput(input);
    }


    public void setupInputHandling(Scene scene) {
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case P, SPACE -> handleUserInput("pause");
                case N -> {
                    if (gameState.isGamePaused() || !gameState.isGameStarted()) {
                        handleUserInput("next");
                    } else {
                        System.out.println("Action 'Niveau suivant' désactivée en pleine partie.");
                    }
                }
                case R -> {
                    if (gameState.isGamePaused() || !gameState.isGameStarted()) {
                        handleUserInput("retry");
                    } else {
                        System.out.println("Action 'Recommencer' désactivée en pleine partie.");
                    }
                }
                case Q -> handleUserInput("quit");
                case H -> {
                    if (gameState.isGamePaused() || !gameState.isGameStarted()) {
                        handleUserInput("home");
                    } else {
                        System.out.println("Action 'Retour au menu principal' désactivée en pleine partie.");
                    }
                }
                default -> System.out.println("Key not handled: " + event.getCode());
            }
        });
    }
    

    // Méthodes pour configurer le mode sombre
    public void setDarkMode(boolean isDarkMode) {
        this.isDarkMode = isDarkMode;
        gameRenderer.setDarkMode(isDarkMode);
    }
    public boolean isGameStarted() {
        return gameState.isGameStarted();
    }
    public Canvas getCanvas() {
        return canvas;
    }

    public void startGame() {
        gameState.setGameStarted(true);
        gameState.setGamePaused(false);
        gameState.setPaused(false);
        levelManager.resetGame();
        gameState.getRacket().reset();  // Réinitialise la raquette
        gameState.getBall().reset();    // Réinitialise la balle
    }
    public void startGameAtLevel(int level) {
        gameState.setGameStarted(true);  // Démarrer le jeu
        gameState.setGamePaused(false); // Débloquer le jeu
        gameState.setPaused(false);     // Désactiver la pause
        gameState.setCurrentLevel(level); // Fixer le niveau choisi
        levelManager.loadLevel();
    
        levelManager.resetGame();       // Réinitialiser les composants du jeu
        gameState.getRacket().reset();
        gameState.getBall().reset();
    }
    
}