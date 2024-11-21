package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {
    private GameEngine gameEngine;

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(GameSettings.WIDTH, GameSettings.HEIGHT);
        this.gameEngine = new GameEngine(canvas);

        // Timeline pour mettre à jour le jeu toutes les 10 ms
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> gameEngine.run()));
        tl.setCycleCount(Timeline.INDEFINITE);

        // Gestion des interactions avec la souris
        canvas.setOnMouseMoved(e -> gameEngine.setRacketPosition(e.getX()));
        canvas.setOnMouseClicked(e -> gameEngine.startGame());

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
            case P: // Pause/Resume
                gameEngine.handleUserInput("pause");
                break;
            case N: // Niveau suivant
                gameEngine.handleUserInput("next");
                break;
            case R: // Recommencer le niveau
                gameEngine.handleUserInput("retry");
                break;
            case Q: // Quitter le jeu
                gameEngine.handleUserInput("quit");
                break;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
