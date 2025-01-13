package org.openjfx;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainMenu{
public Scene createMainMenu(Stage stage, GameEngine gameEngine) {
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
        Pane gamePane = new Pane(gameEngine.getCanvas());
        Scene gameScene = new Scene(gamePane, GameSettings.WIDTH, GameSettings.HEIGHT);
        stage.setScene(gameScene);
    });

    chooseLevelButton.setOnAction(e -> {
        // Ajouter la logique pour choisir le niveau
        System.out.println("Fonctionnalité: Choisir le niveau");
    });

    localMultiplayerButton.setOnAction(e -> {
        // Ajouter la logique pour le multijoueur
        System.out.println("Fonctionnalité: Multijoueur local");
    });

    settingsButton.setOnAction(e -> {
        // Ajouter la logique pour les réglages
        System.out.println("Fonctionnalité: Réglages");
    });

    menuLayout.getChildren().addAll(startGameButton, chooseLevelButton, localMultiplayerButton, settingsButton);

    return new Scene(menuLayout, GameSettings.WIDTH, GameSettings.HEIGHT);
}
}