package org.openjfx.Controller;

import java.util.Timer;
import java.util.TimerTask;

import org.openjfx.BreakOut;
import org.openjfx.Model.Ball;
import org.openjfx.Model.Racket;
import org.openjfx.Network.GameClient;
import org.openjfx.View.GameRenderer;
import org.openjfx.View.MainMenu;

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
    private Timer ballSyncTimer;
    private Timer RacketSyncTimer;
    private BreakOut breakOut;
    private Stage stage;

    public GameEngine(Canvas canvas, boolean isDarkMode, Button toggleThemeButton,Stage stage, BreakOut breakOut) {
        this.breakOut = breakOut;
        this.canvas=canvas;
        this.isDarkMode = isDarkMode;
        this.toggleThemeButton = toggleThemeButton;
        this.gameState = new GameState();
        this.gameState.setGameEngine(this);
        this.stage = stage;

        this.gameRenderer = new GameRenderer(canvas.getGraphicsContext2D(), gameState, isDarkMode, toggleThemeButton);
        this.levelManager = new LevelManager(gameState);
        this.bonusManager = new BonusManager(gameState);
        this.collisionUtils = new CollisionUtils(gameState, bonusManager);
        this.inputHandler = new InputHandler(gameState, levelManager,stage,this,breakOut);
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
            stopBallSync();
            stopRacketSync();
            return;
        }
    
        if (gameState.isGamePaused()) { // Pause manuelle
            gameRenderer.renderPauseScreenGame(); // Affiche le menu de pause
            stopBallSync();
            stopRacketSync();
            return;
        }
    
        // Si aucune pause n'est active, continuez la logique du jeu
        updateGameLogic();
        gameRenderer.renderScene();
    }
    public GameState getGameState(){
        return this.gameState;
    }

    public void setMultiplayer(boolean isMultiplayer) {
        gameState.setMultiplayer(isMultiplayer);
        if (isMultiplayer) {    
            gameState.initializeMultiplayer();
        }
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

    public void startBallSync() {
        stopBallSync(); // Arrêter tout timer précédent
    
        ballSyncTimer = new Timer(true);
        ballSyncTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                Ball ball = gameState.getBall();
                GameClient.sendBallPosition(ball.getXPos(), ball.getYPos());
            }
        }, 0, 50);
    }
    public void startRacketSync() {
         // Arrêter tout timer précédent
         stopRacketSync();
        RacketSyncTimer = new Timer(true);
        RacketSyncTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                Racket racket = gameState.getRacket();
                GameClient.sendRacketPosition(racket.getXPos(), racket.getYPos());
            }
        }, 0, 50);
    }

    public void stopBallSync() {
        if (ballSyncTimer != null) {
            ballSyncTimer.cancel();
            ballSyncTimer = null;
        }
    }
    public void stopRacketSync() {
        if (RacketSyncTimer != null) {
            RacketSyncTimer.cancel();
            RacketSyncTimer = null;
        }
    }
    

    public void setupInputHandling(Scene scene) {
        if(scene!=null){
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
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
                case W -> gameState.getRacketPlayer2().moveLeft();
                case C -> gameState.getRacketPlayer2().moveRight();

                case A -> handleUserInput("quit");
                case Q -> {
                System.out.println("Quitter le jeu.");
                System.exit(0);
                }
                case H -> {
                        setMultiplayer(false);
                        System.out.println("Retour au menu principal.");
                        gameState.resetState(); // Réinitialise l'état du jeu
                        MainMenu mainMenu = new MainMenu();
                        Scene mainMenuScene = mainMenu.createMainMenu(stage, gameState.getGameEngine(),breakOut);
                        setupInputHandling(mainMenuScene); // Configure les événements clavier
                        stage.setScene(mainMenuScene);
                        mainMenuScene.getRoot().requestFocus(); // Redonne le focus
                }
                default -> System.out.println("Touche non prise en charge : " + event.getCode());
            }
        });
        }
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
        gameState.setGameStarted(false);
        gameState.setGamePaused(false);
        gameState.setPaused(false);
        levelManager.resetGame();
        if (gameState.isMultiplayer()) {
            gameState.getRacketPlayer2().reset(); // Réinitialiser la raquette du joueur 2
        }

        gameState.getRacket().reset();  // Réinitialise la raquette
        gameState.getBall().reset();    // Réinitialise la balle
        startBallSync();
        startRacketSync();
    }
    public void startGameAtLevel(int level) {
        gameState.setGameStarted(false);  // Démarrer le jeu
        gameState.setGamePaused(false); // Débloquer le jeu
        gameState.setPaused(false);     // Désactiver la pause
        gameState.setCurrentLevel(level); // Fixer le niveau choisi
        levelManager.loadLevel();
        if (gameState.isMultiplayer()) {
            gameState.getRacketPlayer2().reset();
        }
        setupInputHandling(canvas.getScene());

    
        levelManager.resetGame();       // Réinitialiser les composants du jeu
        gameState.getRacket().reset();
        gameState.getBall().reset();
        startBallSync();
        startRacketSync();
    }
    
}