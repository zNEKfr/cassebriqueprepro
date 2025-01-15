package org.openjfx.Controller;

import org.openjfx.View.GameRenderer;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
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
    
        if (gameState.isPaused()) { // Pause générale (fin de niveau)
            gameRenderer.renderPauseScreen(); // Affiche le menu de fin de niveau
            return;
        }
    
        if (gameState.isGamePaused()) { // Pause manuelle
            gameRenderer.renderPauseScreenGame(); // Affiche le menu de pause
            return;
        }
    
        // Si aucune pause n'est active, continuez la logique du jeu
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

    public GameState getGameState(){
        return this.gameState;
    }

    // Méthodes pour interagir avec InputHandler
    public void setRacketPosition(double x) {
        inputHandler.setRacketPosition(x);
    }

    public void handleUserInput(String input) {
        inputHandler.handleUserInput(input);
    }

    public void setMultiplayer(boolean isMultiplayer) {
        gameState.setMultiplayer(isMultiplayer);
        if (isMultiplayer) {    
            gameState.initializeMultiplayer();
        }
    }


    public void setupInputHandling(Scene scene) {
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {

                case Q -> gameState.getRacketPlayer2().moveLeft();
                case D -> gameState.getRacketPlayer2().moveRight();
                case P -> handleUserInput("pause");
                case N -> {
                    if (gameState.isPaused()) {
                        handleUserInput("next");
                    } else {
                        System.out.println("Action 'Niveau suivant' désactivée en pleine partie.");
                    }
                }
                case R -> {
                    if (gameState.isPaused()) {
                        handleUserInput("retry");
                    } else {
                        System.out.println("Action 'Recommencer' désactivée en pleine partie.");
                    }
                }
                case L -> handleUserInput("quit");
                case H -> {
                    if (gameState.isPaused()) {
                        handleUserInput("home");
                    } else {
                        System.out.println("Action 'Retour au menu principal' désactivée en pleine partie.");
                    }
                }
                default -> System.out.println("Touche non prise en charge : " + event.getCode());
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
        if (gameState.isMultiplayer()) {
            gameState.getRacketPlayer2().reset(); // Réinitialiser la raquette du joueur 2
        }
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
        if (gameState.isMultiplayer()) {
            gameState.getRacketPlayer2().reset();
        }
        gameState.getBall().reset();
        setupInputHandling(canvas.getScene());
    }
    
}