package org.openjfx;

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
    private boolean isDarkMode = false; // mode sombre ou pas ?
 
    public void start(Stage stage) throws Exception {
     // Création du Canvas pour le jeu
     Canvas canvas = new Canvas(GameSettings.WIDTH, GameSettings.HEIGHT);
 
     // Bouton pour changer de mode (clair/sombre)
     Button toggleThemeButton = new Button(isDarkMode ? "Mode Clair" : "Mode Sombre");
     toggleThemeButton.setLayoutX(isDarkMode ? GameSettings.WIDTH - 565 : GameSettings.WIDTH - 585);
     toggleThemeButton.setLayoutY(450);
     toggleThemeButton.setOnAction(event -> {
         isDarkMode = !isDarkMode;
         gameEngine.setDarkMode(isDarkMode);
         toggleThemeButton.setText(isDarkMode ? "Mode Clair" : "Mode Sombre");
     });
     toggleThemeButton.setStyle("-fx-background-color: transparent; -fx-border-color: #465a0d; -fx-text-fill: #465a0d; -fx-font-weight: bold; -fx-font-size: 20px;");
 
     // Initialisation du moteur de jeu
     this.gameEngine = new GameEngine(canvas, isDarkMode, toggleThemeButton);
 
     // Timeline pour mettre à jour le jeu toutes les 10 ms
     Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> gameEngine.run()));
     tl.setCycleCount(Timeline.INDEFINITE);
 
     // Gestion des interactions avec la souris
     canvas.setOnMouseMoved(e -> gameEngine.setRacketPosition(e.getX()));
     canvas.setOnMouseClicked(e -> {
         if (!gameEngine.isGameStarted()) { // Vérifie si le jeu est déjà en cours
             gameEngine.startGame();
 
             // Crée une nouvelle scène pour le jeu
             Pane gamePane = new Pane(canvas);
             Scene gameScene = new Scene(gamePane, GameSettings.WIDTH, GameSettings.HEIGHT);
 
             // Gestion des interactions clavier
             gameScene.setOnKeyPressed(event -> handleKeyPress(event.getCode()));
 
             // Applique la nouvelle scène au stage
             stage.setScene(gameScene);
         }
     });
 
     // Création et affichage du menu principal
     MainMenu mainMenu = new MainMenu();
     Scene mainMenuScene = mainMenu.createMainMenu(stage, gameEngine);
 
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
            case P -> // Pause/Resume
                gameEngine.handleUserInput("pause");
            case N -> // Niveau suivant
                gameEngine.handleUserInput("next");
            case R -> // Recommencer le niveau
                gameEngine.handleUserInput("retry");
            case Q -> // Quitter le jeu
                gameEngine.handleUserInput("quit");
            default -> throw new IllegalArgumentException("Unexpected value: " + code);
        }
    }
 
    public static void main(String[] args) {
        launch(args);
    }
 }
