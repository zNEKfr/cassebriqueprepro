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
    private boolean isDarkMode = false;

    public void start(Stage stage) throws Exception {
        Canvas canvas = new Canvas(GameSettings.WIDTH, GameSettings.HEIGHT);

        Button toggleThemeButton = new Button(isDarkMode ? "Mode Clair" : "Mode Sombre");
        toggleThemeButton.setLayoutX(GameSettings.WIDTH - 585);
        toggleThemeButton.setLayoutY(450);
        toggleThemeButton.setOnAction(event -> {
            isDarkMode = !isDarkMode;
            gameEngine.setDarkMode(isDarkMode);
            toggleThemeButton.setText(isDarkMode ? "Mode Clair" : "Mode Sombre");
        });

        gameEngine = new GameEngine(canvas, isDarkMode, toggleThemeButton);

        Pane root = new Pane();
        root.getChildren().addAll(canvas, toggleThemeButton);

        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> gameEngine.run()));
        tl.setCycleCount(Timeline.INDEFINITE);

        Scene scene = new Scene(root, GameSettings.WIDTH, GameSettings.HEIGHT);
        scene.setOnKeyPressed(e -> handleKeyPress(e.getCode()));
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        tl.play();
    }

    private void handleKeyPress(KeyCode code) {
        switch (code) {
            case SPACE -> gameEngine.handleUserInput("pause");
            case M -> gameEngine.handleUserInput("menu");
            case N -> gameEngine.handleUserInput("next");
            case R -> gameEngine.handleUserInput("retry");
            case Q -> gameEngine.handleUserInput("quit");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
