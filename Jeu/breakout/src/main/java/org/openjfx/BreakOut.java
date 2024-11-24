// Source code is decompiled from a .class file using FernFlower decompiler.
package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.image.Image;

public class BreakOut extends Application {
   private static final int width = 1024;
   private static final int height = 768;
   private int racketWidth = 50;
   private int racketHeight = 10;
   private double racketXPos = 512.0;
   private double racketYPos = 728.0;
   private double ballXPos = 512.0;
   private double ballYPos = 384.0;
   private double ballXPos2 = 512.0; //Position pour une deuxieme balle
   private double ballYPos2 = 584.0;
   private int ballYSpeed = 1;
   private int ballXSpeed = 1;
   private int ballYSpeed2 = 1;
   private int ballXSpeed2 = 1;
   private int ballSize = 10;
   private boolean gameStarted = false;
   private final int brickRows = 5;
   private final int brickCols = 12;
   private final double brickWidth = 80.0;
   private final double brickHeight = 20.0;
   private boolean[][] bricks = new boolean[5][12];
   private int score = 0;
   private int heightlaser= 50;
   private int widthlaser=20;

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(GameSettings.WIDTH, GameSettings.HEIGHT);
        this.gameEngine = new GameEngine(canvas);

        // Timeline pour mettre à jour le jeu toutes les 10 ms
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> gameEngine.run()));
        tl.setCycleCount(Timeline.INDEFINITE);

        // Gestion des interactions avec la souris
        canvas.setOnMouseMoved(e -> gameEngine.setRacketPosition(e.getX()));
        canvas.setOnMouseClicked(e -> {
            if (!gameEngine.isGameStarted()) { // Vérifie si le jeu est déjà en cours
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
