package org.openjfx;

import org.openjfx.Controller.GameEngine;
import org.openjfx.Network.GameClient;
import org.openjfx.View.MainMenu;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;


public class BreakOut extends Application {
    private GameEngine gameEngine;
    public boolean isDarkMode = false; // mode sombre ou pas ?
    private Button toggleThemeButton;

    public Button getToggleThemeButton() {
        return toggleThemeButton;
    }

    @Override
    public void start(Stage stage) throws Exception {
        GameClient.startClient();
     // Création du Canvas pour le jeu
    Canvas canvas = new Canvas(GameSettings.WIDTH, GameSettings.HEIGHT);

     // Bouton pour changer de mode (clair/sombre)
    toggleThemeButton = new Button(isDarkMode ? "Mode Clair" : "Mode Sombre");
    toggleThemeButton.setLayoutX(isDarkMode ? GameSettings.WIDTH - 565 : GameSettings.WIDTH - 585);
    toggleThemeButton.setLayoutY(450);
    toggleThemeButton.setOnAction(event -> {
        isDarkMode = !isDarkMode;
        gameEngine.setDarkMode(isDarkMode);
        toggleThemeButton.setText(isDarkMode ? "Mode Clair" : "Mode Sombre");
    });
    toggleThemeButton.setStyle("-fx-background-color: transparent; -fx-border-color: #465a0d; -fx-text-fill: #465a0d; -fx-font-weight: bold; -fx-font-size: 20px;");

     // Initialisation du moteur de jeu
     this.gameEngine = new GameEngine(canvas, isDarkMode, toggleThemeButton,stage,this);
 
     // Timeline pour mettre à jour le jeu toutes les 10 ms
    Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> gameEngine.run()));
    tl.setCycleCount(Timeline.INDEFINITE);
 
     // Gestion des interactions avec la souris
    canvas.setOnMouseMoved(e -> gameEngine.setRacketPosition(e.getX()));
    canvas.setOnMouseClicked(e -> {
         if (!gameEngine.isGameStarted()) { // Vérifie si le jeu est déjà en cours
            gameEngine.startGame();
            gameEngine.getGameState().setGameStarted(true);
 
             // Crée une nouvelle scène pour le jeu
            Pane gamePane = new Pane(canvas);
            Scene gameScene = new Scene(gamePane, GameSettings.WIDTH, GameSettings.HEIGHT);
 
             // Gestion des interactions clavier
             gameEngine.setupInputHandling(gameScene); // Configure les événements clavier
 
             // Applique la nouvelle scène au stage
             stage.setScene(gameScene);
             gameScene.getRoot().requestFocus(); // Redonne le focus
         }
     });
 
     // Création et affichage du menu principal
    MainMenu mainMenu = new MainMenu();
    Scene mainMenuScene = mainMenu.createMainMenu(stage, gameEngine,this);
 
     // Paramètres de la fenêtre principale
    stage.setTitle("Breakout");
    stage.setScene(mainMenuScene); // Définit le menu principal comme scène initiale
    stage.setResizable(false);
    stage.show();

     // Lancement de la boucle de jeu
    tl.play();
    }

    private void handleKeyPress(KeyCode code) {
    switch (code) {
        case P, SPACE -> gameEngine.handleUserInput("pause"); // Inclure SPACE pour la mise en pause
        case N -> gameEngine.handleUserInput("next");
        case R -> gameEngine.handleUserInput("retry");
        case Q -> gameEngine.handleUserInput("quit");
        case H -> gameEngine.handleUserInput("home");
        default -> throw new IllegalArgumentException("Unexpected value: " + code);
    }
}
    public static void main(String[] args) {
        launch(args);
        
    }
 }
