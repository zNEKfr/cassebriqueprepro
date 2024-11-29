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
        title.getStyleClass().add("title"); // Applique la classe CSS "title"
        root.setTop(title);
        BorderPane.setAlignment(title, Pos.CENTER);

        // Boutons au centre
        VBox menuOptions = new VBox(20);
        Button playButton = new Button("Jouer");
        Button levelSelectButton = new Button("Sélectionner le Niveau");
        Button settingsButton = new Button("Paramètres");

        playButton.getStyleClass().add("menu-button"); // Applique la classe CSS "menu-button"
        levelSelectButton.getStyleClass().add("menu-button");
        settingsButton.getStyleClass().add("menu-button");

        menuOptions.getChildren().addAll(playButton, levelSelectButton);
        menuOptions.setAlignment(Pos.CENTER);

        root.setCenter(menuOptions);

        // Bouton des paramètres (en haut à droite)
        Button paramButton = new Button("⚙️");
        paramButton.getStyleClass().add("param-button"); // Applique la classe CSS "param-button"
        BorderPane.setAlignment(paramButton, Pos.TOP_RIGHT);
        root.setRight(paramButton);

        // Gérer les clics des boutons
        playButton.setOnAction(e -> {
            BreakOut breakout = new BreakOut();
            breakout.start(primaryStage, 1); // Commence directement au niveau 1
        });

        levelSelectButton.setOnAction(e -> openLevelSelect(primaryStage)); // Ouvrir la sélection de niveau

        paramButton.setOnAction(e -> {
            System.out.println("Ouvrir les paramètres (fonctionnalité à implémenter)");
        });

        // Créer et afficher la scène
        Scene scene = new Scene(root, GameSettings.WIDTH, GameSettings.HEIGHT);
        scene.getStylesheets().add(getClass().getResource("/org/openjfx/MenuStyle.css").toExternalForm());

        primaryStage.setTitle("Menu Principal - Casse-Brique");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void openLevelSelect(Stage primaryStage) {
        BorderPane root = new BorderPane();

        // Titre de l'écran de sélection des niveaux
        Text title = new Text("Sélectionnez un Niveau");
        title.getStyleClass().add("title");
        root.setTop(title);
        BorderPane.setAlignment(title, Pos.CENTER);

        // Boutons des niveaux
        VBox levelOptions = new VBox(20);
        levelOptions.setAlignment(Pos.CENTER);

        Button level1Button = new Button("Niveau 1");
        Button level2Button = new Button("Niveau 2");

        level1Button.getStyleClass().add("menu-button");
        level2Button.getStyleClass().add("menu-button");

        levelOptions.getChildren().addAll(level1Button, level2Button);
        root.setCenter(levelOptions);

        // Retour au menu principal
        Button backButton = new Button("Retour");
        backButton.getStyleClass().add("menu-button");
        backButton.setOnAction(e -> start(primaryStage));

        root.setBottom(backButton);
        BorderPane.setAlignment(backButton, Pos.CENTER);

        // Gestion des clics sur les niveaux
        level1Button.setOnAction(e -> startLevel(primaryStage, 1));
        level2Button.setOnAction(e -> startLevel(primaryStage, 2));

        // Charger la scène
        Scene scene = new Scene(root, GameSettings.WIDTH, GameSettings.HEIGHT);
        scene.getStylesheets().add(getClass().getResource("/org/openjfx/MenuStyle.css").toExternalForm());
        primaryStage.setScene(scene);
    }

    private void startLevel(Stage primaryStage, int level) {
        BreakOut breakout = new BreakOut();
        breakout.start(primaryStage, level); // Passer le niveau sélectionné
    }

    public static void main(String[] args) {
        launch(args); // Lancer JavaFX
    }
}
