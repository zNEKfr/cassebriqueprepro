package org.openjfx.View;

import org.openjfx.Controller.GameEngine;
import org.openjfx.GameSettings;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainMenu {

    public Scene createMainMenu(Stage stage, GameEngine gameEngine) {
        VBox menuLayout = new VBox(30); // Augmentation de l'espacement entre les boutons
        menuLayout.setStyle("-fx-alignment: center; " +
                "-fx-background-color: black; " +
                "-fx-padding: 0; -fx-height: 100vh; -fx-overflow: hidden;");

        Button startGameButton = new Button("Démarrer une partie");
        Button chooseLevelButton = new Button("Choisir le niveau");
        Button localMultiplayerButton = new Button("Multijoueur local");
        Button settingsButton = new Button("Réglages");

        // Styles des boutons
        String buttonStyle = "-fx-background-color: black; " +
                "-fx-text-fill: white; " +
                "-fx-border-color: #0000FF; " +
                "-fx-border-width: 3px; " +
                "-fx-border-radius: 15px; " +
                "-fx-padding: 20px 40px; " +
                "-fx-font-size: 1.7rem; " +
                "-fx-font-family: 'Press Start 2P'; " +
                "-fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(0, 0, 255, 0.75), 10, 0, 0, 0);";

        startGameButton.setStyle(buttonStyle);
        chooseLevelButton.setStyle(buttonStyle);
        localMultiplayerButton.setStyle(buttonStyle);
        settingsButton.setStyle(buttonStyle);

        startGameButton.setOnMouseEntered(e -> startGameButton.setStyle("-fx-background-color: #0000FF; " +
                "-fx-text-fill: white; " +
                "-fx-border-color: #0000FF; " +
                "-fx-border-width: 3px; " +
                "-fx-border-radius: 15px; " +
                "-fx-padding: 20px 40px; " +
                "-fx-font-size: 1.7rem; " +
                "-fx-font-family: 'Press Start 2P'; " +
                "-fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(0, 0, 255, 1), 20, 0, 0, 0);"));
        startGameButton.setOnMouseExited(e -> startGameButton.setStyle(buttonStyle));

        chooseLevelButton.setOnMouseEntered(e -> chooseLevelButton.setStyle("-fx-background-color: #0000FF; " +
                "-fx-text-fill: white; " +
                "-fx-border-color: #0000FF; " +
                "-fx-border-width: 3px; " +
                "-fx-border-radius: 15px; " +
                "-fx-padding: 20px 40px; " +
                "-fx-font-size: 1.7rem; " +
                "-fx-font-family: 'Press Start 2P'; " +
                "-fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(0, 0, 255, 1), 20, 0, 0, 0);"));
        chooseLevelButton.setOnMouseExited(e -> chooseLevelButton.setStyle(buttonStyle));

        localMultiplayerButton.setOnMouseEntered(e -> localMultiplayerButton.setStyle("-fx-background-color: #0000FF; " +
                "-fx-text-fill: white; " +
                "-fx-border-color: #0000FF; " +
                "-fx-border-width: 3px; " +
                "-fx-border-radius: 15px; " +
                "-fx-padding: 20px 40px; " +
                "-fx-font-size: 1.7rem; " +
                "-fx-font-family: 'Press Start 2P'; " +
                "-fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(0, 0, 255, 1), 20, 0, 0, 0);"));
        localMultiplayerButton.setOnMouseExited(e -> localMultiplayerButton.setStyle(buttonStyle));

        settingsButton.setOnMouseEntered(e -> settingsButton.setStyle("-fx-background-color: #0000FF; " +
                "-fx-text-fill: white; " +
                "-fx-border-color: #0000FF; " +
                "-fx-border-width: 3px; " +
                "-fx-border-radius: 15px; " +
                "-fx-padding: 20px 40px; " +
                "-fx-font-size: 1.7rem; " +
                "-fx-font-family: 'Press Start 2P'; " +
                "-fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(0, 0, 255, 1), 20, 0, 0, 0);"));
        settingsButton.setOnMouseExited(e -> settingsButton.setStyle(buttonStyle));

        startGameButton.setOnAction(e -> {
            gameEngine.startGame();
            Pane gamePane = new Pane(gameEngine.getCanvas());
            Scene gameScene = new Scene(gamePane, GameSettings.WIDTH, GameSettings.HEIGHT);
            stage.setScene(gameScene);
            gameScene.getRoot().requestFocus();
        });

        chooseLevelButton.setOnAction(e -> {
            Scene levelSelectionScene = createLevelSelectionMenu(stage, gameEngine);
            stage.setScene(levelSelectionScene);
        });

        localMultiplayerButton.setOnAction(e -> {
            gameEngine.setMultiplayer(true); // Activer le mode multijoueur
            gameEngine.startGame(); // Démarrer la partie
        
            // Création d'une scène pour le jeu multijoueur
            Pane gamePane = new Pane(gameEngine.getCanvas());
            Scene multiplayerScene = new Scene(gamePane, GameSettings.WIDTH, GameSettings.HEIGHT);
        
            // Configurer les contrôles pour le multijoueur
            multiplayerScene.setOnKeyPressed(event -> {
                switch (event.getCode()) {
                    // Contrôles du joueur 2
                    case Q -> gameEngine.getGameState().getRacketPlayer2().moveLeft();  // Joueur 2 : Gauche
                    case D -> gameEngine.getGameState().getRacketPlayer2().moveRight(); // Joueur 2 : Droite
        
                    // Pause
                    case P -> {
                        gameEngine.handleUserInput("pause");
                    }
                }
            });
        
            // Basculer vers la scène multijoueur
            stage.setScene(multiplayerScene);
            multiplayerScene.getRoot().requestFocus(); // Redonner le focus à la scène
        });

        settingsButton.setOnAction(e -> System.out.println("Fonctionnalité: Réglages"));

        menuLayout.getChildren().addAll(startGameButton, chooseLevelButton, localMultiplayerButton, settingsButton);

        Scene scene = new Scene(menuLayout, GameSettings.WIDTH, GameSettings.HEIGHT);
        stage.setTitle("Menu Principal - Casse-Brique");
        stage.setScene(scene);
        stage.show();

        return scene;
    }

    public Scene createLevelSelectionMenu(Stage stage, GameEngine gameEngine) {
        VBox levelSelectionLayout = new VBox(30);
        levelSelectionLayout.setStyle("-fx-alignment: center; " +
                "-fx-background-color: black; " +
                "-fx-padding: 0; -fx-height: 100vh; -fx-overflow: hidden;");

        Label title = new Label("Choisissez un niveau");
        title.setStyle("-fx-font-size: 24px; " +
                "-fx-text-fill: linear-gradient(to right, #ff0080, #8000ff); " +
                "-fx-font-family: 'Press Start 2P';");

        for (int i = 1; i <= 10; i++) {
            int level = i;
            Button levelButton = new Button("Niveau " + i);
            levelButton.setStyle("-fx-background-color: black; " +
                    "-fx-text-fill: white; " +
                    "-fx-border-color: #800080; " +
                    "-fx-border-width: 3px; " +
                    "-fx-border-radius: 15px; " +
                    "-fx-padding: 10px 40px; " +
                    "-fx-font-size: 1.7rem; " +
                    "-fx-font-family: 'Press Start 2P'; " +
                    "-fx-cursor: hand;");

            levelButton.setOnMouseEntered(e -> levelButton.setStyle("-fx-background-color: #8000FF; " +
                    "-fx-text-fill: white; " +
                    "-fx-border-color: #800080; " +
                    "-fx-border-width: 3px; " +
                    "-fx-border-radius: 15px; " +
                    "-fx-padding: 10px 40px; " +
                    "-fx-font-size: 1.7rem; " +
                    "-fx-font-family: 'Press Start 2P'; " +
                    "-fx-cursor: hand; " +
                    "-fx-effect: dropshadow(gaussian, rgba(128, 0, 128, 1), 20, 0, 0, 0);"));

            levelButton.setOnMouseExited(e -> levelButton.setStyle("-fx-background-color: black; " +
                    "-fx-text-fill: white; " +
                    "-fx-border-color: #800080; " +
                    "-fx-border-width: 3px; " +
                    "-fx-border-radius: 15px; " +
                    "-fx-padding: 10px 40px; " +
                    "-fx-font-size: 1.7rem; " +
                    "-fx-font-family: 'Press Start 2P'; " +
                    "-fx-cursor: hand;"));

            levelButton.setOnAction(e -> {
                gameEngine.startGameAtLevel(level);
                Pane gamePane = new Pane(gameEngine.getCanvas());
                Scene gameScene = new Scene(gamePane, GameSettings.WIDTH, GameSettings.HEIGHT);
                stage.setScene(gameScene);
                gameScene.getRoot().requestFocus();
            });

            levelSelectionLayout.getChildren().add(levelButton);
        }

        Button backButton = new Button("Retour au menu principal");
        backButton.setStyle("-fx-background-color: black; " +
                "-fx-text-fill: white; " +
                "-fx-border-color: #800080; " +
                "-fx-border-width: 3px; " +
                "-fx-border-radius: 15px; " +
                "-fx-padding: 10px 40px; " +
                "-fx-font-size: 1.7rem; " +
                "-fx-font-family: 'Press Start 2P'; " +
                "-fx-cursor: hand;");

        backButton.setOnMouseEntered(e -> backButton.setStyle("-fx-background-color: #8000FF; " +
                "-fx-text-fill: white; " +
                "-fx-border-color: #800080; " +
                "-fx-border-width: 3px; " +
                "-fx-border-radius: 15px; " +
                "-fx-padding: 10px 40px; " +
                "-fx-font-size: 1.7rem; " +
                "-fx-font-family: 'Press Start 2P'; " +
                "-fx-cursor: hand; " +
                "-fx-effect: dropshadow(gaussian, rgba(128, 0, 128, 1), 20, 0, 0, 0);"));

        backButton.setOnMouseExited(e -> backButton.setStyle("-fx-background-color: black; " +
                "-fx-text-fill: white; " +
                "-fx-border-color: #800080; " +
                "-fx-border-width: 3px; " +
                "-fx-border-radius: 15px; " +
                "-fx-padding: 10px 40px; " +
                "-fx-font-size: 1.7rem; " +
                "-fx-font-family: 'Press Start 2P'; " +
                "-fx-cursor: hand;"));

        backButton.setOnAction(e -> {
            Scene mainMenuScene = createMainMenu(stage, gameEngine);
            stage.setScene(mainMenuScene);
            mainMenuScene.getRoot().requestFocus();
        });

        levelSelectionLayout.getChildren().add(backButton);

        Scene scene = new Scene(levelSelectionLayout, GameSettings.WIDTH, GameSettings.HEIGHT);
        stage.setTitle("Sélection du Niveau - Casse-Brique");
        stage.setScene(scene);
        stage.show();

        return scene;
    }
}
