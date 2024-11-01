package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BreakOut extends Application {
    private GameEngine gameEngine;
    private boolean isDarkMode = false;//mode sombre ou pas ?

    public void start(Stage stage) throws Exception {
        Canvas canvas = new Canvas(GameSettings.WIDTH, GameSettings.HEIGHT);

        Button toggleThemeButton = new Button(isDarkMode ? "Mode Clair" : "Mode Sombre");//création d'un bouton pour changer de mode
        // Positionner le bouton à une position précise
        toggleThemeButton.setLayoutX(isDarkMode ? GameSettings.WIDTH - 565 : GameSettings.WIDTH - 585); // Ajustez la position X
        toggleThemeButton.setLayoutY(450); // Ajustez la position Y
        toggleThemeButton.setOnAction(event -> {
            isDarkMode = !isDarkMode;
            gameEngine.setDarkMode(isDarkMode);
            toggleThemeButton.setText(isDarkMode ? "Mode Clair" : "Mode Sombre");
            // Positionner le bouton à une position précise
            toggleThemeButton.setLayoutX(isDarkMode ? GameSettings.WIDTH - 565 : GameSettings.WIDTH - 585); // Ajustez la position X
        });

        toggleThemeButton.setStyle("-fx-background-color: transparent; -fx-border-color: #465a0d; -fx-text-fill: #465a0d; -fx-font-weight: bold; -fx-font-size: 20px;");

        this.gameEngine = new GameEngine(canvas, isDarkMode,toggleThemeButton);
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> gameEngine.run()));
        tl.setCycleCount(Timeline.INDEFINITE);

        canvas.setOnMouseMoved(e -> gameEngine.setRacketPosition(e.getX()));
        canvas.setOnMouseClicked(e -> gameEngine.startGame());

        Pane root = new Pane();//méthode la + flexible pour positionner précisement
        root.getChildren().addAll(canvas, toggleThemeButton);

        stage.setTitle("Breakout");
        stage.setScene(new Scene(root, GameSettings.WIDTH, GameSettings.HEIGHT));
        stage.setResizable(false);
        stage.show();

        tl.play();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

