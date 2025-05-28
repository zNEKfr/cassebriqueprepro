package org.openjfx;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openjfx.Controller.GameEngine;
import org.openjfx.View.MainMenu;

import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainTests {

    private static JFXPanel fxPanel;

    @BeforeAll
    public static void init() {
        // Initialise JavaFX Toolkit
        fxPanel = new JFXPanel();
    }

    @Test
    public void testMainMenuCreation() {
        MainMenu mainMenu = new MainMenu();
        Stage mockStage = new Stage();
        GameEngine mockEngine = new GameEngine(new javafx.scene.canvas.Canvas(1024, 768), false, new Button("Test"));
        Scene scene = mainMenu.createMainMenu(mockStage, mockEngine);

        assertNotNull(scene, "La scène du menu principal ne doit pas être null.");
        assertTrue(scene.getRoot() instanceof VBox, "La racine de la scène devrait être un VBox.");
    }

    @Test
    public void testStartGameButtonAction() {
        MainMenu mainMenu = new MainMenu();
        Stage mockStage = new Stage();
        GameEngine mockEngine = new GameEngine(new javafx.scene.canvas.Canvas(1024, 768), false, new Button("Test"));
        Scene scene = mainMenu.createMainMenu(mockStage, mockEngine);

        Button startGameButton = (Button) ((VBox) scene.getRoot()).getChildren().get(0);
        assertEquals("Démarrer une partie", startGameButton.getText(), "Le texte du bouton de démarrage est incorrect.");

        startGameButton.fire();
        assertTrue(mockEngine.isGameStarted(), "Le jeu aurait dû commencer après l'appui sur le bouton.");
    }

    @Test
    public void testGameEngineInitialization() {
        GameEngine gameEngine = new GameEngine(new javafx.scene.canvas.Canvas(1024, 768), false, new Button("Test"));
        assertNotNull(gameEngine, "L'instance de GameEngine ne doit pas être null.");
        assertFalse(gameEngine.isGameStarted(), "Le jeu ne devrait pas commencer par défaut.");
    }

    @Test
    public void testBreakOutApplicationLaunch() {
        BreakOut app = new BreakOut();
        assertNotNull(app, "L'instance de BreakOut ne doit pas être null.");
    }
}
