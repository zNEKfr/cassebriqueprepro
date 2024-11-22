package org.openjfx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class MainMenu extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Conteneur principal
        BorderPane root = new BorderPane();

        // Titre ou message principal
        Text title = new Text("Casse-Brique");
        title.setStyle("-fx-font-size: 36px; -fx-font-weight: bold;");
        root.setTop(title);
        BorderPane.setAlignment(title, Pos.CENTER);

        // Boutons au centre
        VBox menuOptions = new VBox(20);
        Button playButton = new Button("Jouer");
        Button levelSelectButton = new Button("Sélectionner le Niveau");
        Button settingsButton = new Button("Paramètres");

        playButton.setStyle("-fx-font-size: 18px;");
        levelSelectButton.setStyle("-fx-font-size: 18px;");
        settingsButton.setStyle("-fx-font-size: 18px;");

        menuOptions.getChildren().addAll(playButton, levelSelectButton);
        menuOptions.setAlignment(Pos.CENTER);

        root.setCenter(menuOptions);

        // Bouton des paramètres (en haut à droite)
        Button paramButton = new Button("⚙️");
        paramButton.setStyle("-fx-font-size: 16px;");
        BorderPane.setAlignment(paramButton, Pos.TOP_RIGHT);
        root.setRight(paramButton);

        // Gérer les clics des boutons
        playButton.setOnAction(e -> {
            BreakOut breakout = new BreakOut();
            breakout.start(primaryStage); // Lancer le jeu après le menu
        });

        levelSelectButton.setOnAction(e -> {
            System.out.println("Ouvrir la sélection des niveaux (fonctionnalité à implémenter)");
        });

        paramButton.setOnAction(e -> {
            System.out.println("Ouvrir les paramètres (fonctionnalité à implémenter)");
        });

        // Créer et afficher la scène
        Scene scene = new Scene(root, GameSettings.WIDTH, GameSettings.HEIGHT);
        primaryStage.setTitle("Menu Principal - Casse-Brique");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args); // Lancer JavaFX
    }
}
