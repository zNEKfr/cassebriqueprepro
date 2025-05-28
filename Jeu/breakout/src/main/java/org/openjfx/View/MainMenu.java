package org.openjfx.View;

import org.openjfx.Controller.GameEngine;
import org.openjfx.*;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainMenu{
    private BreakOut breakOut;
public Scene createMainMenu(Stage stage, GameEngine gameEngine, BreakOut breakOut) {
    this.breakOut = breakOut;
    VBox menuLayout = new VBox(20); // Espacement entre les boutons
    menuLayout.setStyle("-fx-alignment: center; -fx-background-color: #333;");

    Button startGameButton = new Button("Démarrer une partie");
    Button chooseLevelButton = new Button("Choisir le niveau");
    Button localMultiplayerButton = new Button("Multijoueur local");
    Button settingsButton = new Button("Réglages");

    // Styles pour les boutons
    startGameButton.setStyle("-fx-font-size: 16px; -fx-background-color: #444; -fx-text-fill: white;");
    chooseLevelButton.setStyle("-fx-font-size: 16px; -fx-background-color: #444; -fx-text-fill: white;");
    localMultiplayerButton.setStyle("-fx-font-size: 16px; -fx-background-color: #444; -fx-text-fill: white;");
    settingsButton.setStyle("-fx-font-size: 16px; -fx-background-color: #444; -fx-text-fill: white;");

    // Actions des boutons
    startGameButton.setOnAction(e -> {
        gameEngine.startGame(); // Démarre la partie
        Pane gamePane = new Pane(gameEngine.getCanvas(), breakOut.getToggleThemeButton());
        Scene gameScene = new Scene(gamePane, GameSettings.WIDTH, GameSettings.HEIGHT);
        gameEngine.setupInputHandling(gameScene); // Configure les événements clavier
        stage.setScene(gameScene);
        gameScene.getRoot().requestFocus();
    });

    chooseLevelButton.setOnAction(e -> {
        Scene levelSelectionScene = createLevelSelectionMenu(stage, gameEngine);
        stage.setScene(levelSelectionScene);
        System.out.println("Fonctionnalité: Choisir le niveau");
    });

    localMultiplayerButton.setOnAction(e -> {
        gameEngine.setMultiplayer(true); // Activer le mode multijoueur
        gameEngine.startGame(); // Démarrer la partie
    
        // Création d'une scène pour le jeu multijoueur
        Pane gamePane = new Pane(gameEngine.getCanvas(),breakOut.getToggleThemeButton());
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

    settingsButton.setOnAction(e -> {
        // Ajouter la logique pour les réglages
        System.out.println("Fonctionnalité: Réglages");
    });

    menuLayout.getChildren().addAll(startGameButton, chooseLevelButton, localMultiplayerButton, settingsButton);

    return new Scene(menuLayout, GameSettings.WIDTH, GameSettings.HEIGHT);
}
public Scene createLevelSelectionMenu(Stage stage, GameEngine gameEngine) {
    VBox levelSelectionLayout = new VBox(20);
    levelSelectionLayout.setStyle("-fx-alignment: center; -fx-background-color: #333;");

    Label title = new Label("Choisissez un niveau");
    title.setStyle("-fx-font-size: 24px; -fx-text-fill: white;");

    // Ajout des boutons pour les niveaux
    for (int i = 1; i <= 10; i++) {
        int level = i; // Capture du niveau
        Button levelButton = new Button("Niveau " + i);
        levelButton.setStyle("-fx-font-size: 16px; -fx-background-color: #444; -fx-text-fill: white;");
        levelButton.setOnAction(e -> {
            // Définir le niveau sélectionné
            gameEngine.startGameAtLevel(level);
            Pane gamePane = new Pane(gameEngine.getCanvas(), breakOut.getToggleThemeButton());
            Scene gameScene = new Scene(gamePane, GameSettings.WIDTH, GameSettings.HEIGHT);

            // Gestion des interactions clavier
            gameEngine.setupInputHandling(gameScene); // Configure les événements clavier
            // Passer à la scène du jeu
            stage.setScene(gameScene);
            gameScene.getRoot().requestFocus(); // Redonne le focus

        });
        levelSelectionLayout.getChildren().add(levelButton);
    }

    Button backButton = new Button("Retour au menu principal");
    backButton.setStyle("-fx-font-size: 16px; -fx-background-color: #444; -fx-text-fill: white;");
    backButton.setOnAction(e -> {
        // Retour au menu principal
        Scene mainMenuScene = createMainMenu(stage, gameEngine,breakOut);
        gameEngine.setupInputHandling(mainMenuScene); // Configure les événements clavier
        stage.setScene(mainMenuScene);
        mainMenuScene.getRoot().requestFocus(); // Redonne le focus

    });

    levelSelectionLayout.getChildren().addAll(title, backButton);

    return new Scene(levelSelectionLayout, GameSettings.WIDTH, GameSettings.HEIGHT);
}

}