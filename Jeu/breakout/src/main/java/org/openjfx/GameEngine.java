package org.openjfx;

import java.util.ArrayList;
import java.util.List;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.scene.image.Image;

public class GameEngine {
    private final GraphicsContext gc;
    private Ball ball;
    private Racket racket;
    private final BrickManager brickManager;

    private boolean gameStarted = false;
    private boolean gamePaused = false; // Pause spécifique pour niveaux terminés
    private boolean paused = false; // Nouveau : pause générale
    private int score = 0;
    private int currentLevel = 1;
    private final int maxLevels = 2;

    public GameEngine(Canvas canvas) {
        this.gc = canvas.getGraphicsContext2D();
        this.ball = new Ball();
        this.racket = new Racket();
        this.brickManager = new BrickManager();
    }

    public void setRacketPosition(double x) {
        if (!paused && !gamePaused) {
            racket.setXPos(x);
        }
    }

    public void handleUserInput(String input) {
   
            if (paused) { // Si le jeu est déjà en pause
                if ("pause".equals(input)) {
                    paused = false; // Reprendre le jeu
                } else if ("menu".equals(input)) {
                    goToMainMenu(); // Retourner au menu principal
                }
            } else { // Si le jeu n'est pas en pause
                if ("pause".equals(input)) {
                    paused = true; // Mettre le jeu en pause
                }
            }
        
        if (gamePaused) { // Quand le jeu est en pause (niveau terminé)
            switch (input) {
                case "next" -> {
                    currentLevel++;
                    if (currentLevel > maxLevels) {
                        goToMainMenu(); // Retour au menu si tous les niveaux sont terminés
                    } else {
                        loadLevel(); // Charger le niveau suivant
                    }
                    gamePaused = false;
                }
                case "retry" -> {
                    loadLevel(); // Recommencer le niveau
                    gamePaused = false;
                }
                case "menu" -> goToMainMenu(); // Retour au menu principal
                case "quit" -> System.exit(0); // Quitter le jeu
            }
        }
    }
    
private void goToMainMenu() {
    Stage stage = (Stage) gc.getCanvas().getScene().getWindow(); // Obtenir la fenêtre actuelle
    MainMenu mainMenu = new MainMenu();
    try {
        mainMenu.start(stage); // Charger le menu principal
    } catch (Exception e) {
        e.printStackTrace(); // Traiter les erreurs pour voir ce qui ne va pas
    }
}
    


    public void startGame() {
        gameStarted = true;
        gamePaused = false;
        paused = false;
        resetGame();
    }

    public void run() {
        if (!gameStarted) {
            renderStartScreen();
            return;
        }

        if (paused) {
            renderPauseScreenGeneral(); // Rendu spécifique pour la pause générale
            return;
        }

        if (gamePaused) {
            renderPauseScreen(); // Rendu spécifique pour les options après un niveau
            return;
        }

        updateGameLogic();
        renderScene();
    }

    private void resetGame() {
        score = 0;
        currentLevel = 1;
        loadLevel();
        ball.reset();
    }

    private void loadLevel() {
        brickManager.resetBricks(currentLevel);
        score=0;
        ball.reset();
    }

    public boolean isGameStarted() {
        return gameStarted;
    } 

    private void updateGameLogic() {
        ball.move();
        ball.checkWallCollision();
        handleBonusCollisions();
        handleBallCollisions();
        handleBrickCollisions();
        handleLevelProgression();
    }

    private void handleBallCollisions() {
        if (ball.checkRacketCollision(racket)) {
            score += 5;
        }

        if (ball.isOutOfBound()) {
            gameStarted = false;
        }
    }

    private void handleBrickCollisions() {
        if (brickManager.checkBrickCollision(ball)==0) {
            ball.reverseYSpeed();
            score += 10;
        }else if(brickManager.checkBrickCollision(ball)==1){
            ball.reverseYSpeed();
        }
    }

    private void handleLevelProgression() {
        if (brickManager.areAllBricksDestroyed()) {
            gamePaused = true;
        }
    }

    private void renderScene() {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);

        racket.draw(gc);
        ball.draw(gc);
        brickManager.drawBricks(gc);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText("Score: " + score, 20, 30);
        gc.fillText("Niveau: " + currentLevel, GameSettings.WIDTH - 150, 30);
    }

    private void renderStartScreen() {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Cliquez pour démarrer", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
    }

    private void renderPauseScreen() {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Niveau terminé !", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 3);
        gc.fillText("Appuyez sur :", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
        gc.fillText("[N] pour le niveau suivant", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2 + 30);
        gc.fillText("[R] pour recommencer", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2 + 60);
        gc.fillText("[Q] pour quitter", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2 + 90);
    }

    private void renderPauseScreenGeneral() {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);
    
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Jeu en pause", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
        gc.fillText("Appuyez sur [Espace] pour reprendre", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2 + 40);
        gc.fillText("Appuyez sur [M] pour revenir au menu principal", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2 + 80);
    }
    
    

    private void handleBonusCollisions() {
    List<Bonus> toRemove = new ArrayList<>();
    for (Bonus bonus : brickManager.getBonuses()) {
        bonus.move();
        if (bonus.checkRacketCollision(racket)) {
            bonus.applyEffect(this); // Applique l'effet spécifique
            toRemove.add(bonus);
        } else if (bonus.isOutOfBound()) {
            toRemove.add(bonus);
        }
    }
    brickManager.getBonuses().removeAll(toRemove);
}


    public Ball getBall() {
        return ball;
    }

    public void setBall(Ball ball) {
        this.ball = ball;
    }

    public Racket getRacket() {
        return racket;
    }

    public void setRacket(Racket racket) {
        this.racket = racket;
    }
    public void setCurrentLevel(int level) {
        this.currentLevel = level; // Définit le niveau actuel
        loadLevel(); // Charge le niveau correspondant
    }
    
}

