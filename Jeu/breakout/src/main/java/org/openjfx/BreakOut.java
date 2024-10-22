package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.image.Image;

public class BreakOut extends Application {
    private GameEngine gameEngine;

    public void start(Stage stage) throws Exception {
        Canvas canvas = new Canvas(GameSettings.WIDTH, GameSettings.HEIGHT);
        this.gameEngine = new GameEngine(canvas);
        Timeline tl = new Timeline(new KeyFrame(Duration.millis(10), e -> gameEngine.run()));
        tl.setCycleCount(Timeline.INDEFINITE);

        canvas.setOnMouseMoved(e -> gameEngine.setRacketPosition(e.getX()));
        canvas.setOnMouseClicked(e -> gameEngine.startGame());

        stage.setTitle("Breakout");
        stage.setScene(new Scene(new StackPane(canvas), GameSettings.WIDTH, GameSettings.HEIGHT));
        stage.show();

        tl.play();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
