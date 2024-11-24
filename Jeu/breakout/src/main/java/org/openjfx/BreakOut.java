package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut {
    private GameEngine gameEngine;

    public void start(Stage stage, int level) {
        Canvas canvas = new Canvas(GameSettings.WIDTH, GameSettings.HEIGHT);
        this.gameEngine = new GameEngine(canvas);

        gameEngine.setCurrentLevel(level); // Définit le niveau sélectionné

        // Timeline pour mettre à jour le jeu toutes les 10 ms
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> gameEngine.run()));
        tl.setCycleCount(Timeline.INDEFINITE);

        // Gestion des interactions avec la souris
        canvas.setOnMouseMoved(e -> gameEngine.setRacketPosition(e.getX()));
        canvas.setOnMouseClicked(e -> {
            if (!gameEngine.isGameStarted()) {
                gameEngine.startGame();
            }
        });

        // Gestion des interactions clavier
        Scene scene = new Scene(new StackPane(canvas), GameSettings.WIDTH, GameSettings.HEIGHT);
        scene.setOnKeyPressed(e -> handleKeyPress(e.getCode()));

        // Configuration de la fenêtre
        stage.setTitle("Breakout");
        stage.setScene(scene);
        stage.show();

        // Démarrer la boucle de jeu
        tl.play();
    }

    private void handleKeyPress(KeyCode code) {
        switch (code) {
            case SPACE -> gameEngine.handleUserInput("pause"); // Pause/Unpause avec Espace
            case M -> gameEngine.handleUserInput("menu");      // Retour au menu principal
            case N -> gameEngine.handleUserInput("next");      // Niveau suivant
            case R -> gameEngine.handleUserInput("retry");     // Recommencer
            case Q -> gameEngine.handleUserInput("quit");      // Quitter le jeu
        }
    }
}
