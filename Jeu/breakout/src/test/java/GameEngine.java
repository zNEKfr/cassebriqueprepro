package org.openjfx;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class GameEngine {
    // Attributs liés au jeu
    private Ball ball;
    private Racket racket;
    private final BrickManager brickManager;
    private final List<Bonus> activeBonuses = new ArrayList<>(); // Liste des bonus actifs

    // Attributs liés à l'état du jeu
    private boolean gameStarted = false;
    private boolean gamePaused = false; // Pause spécifique pour niveaux terminés
    private boolean paused = false; // Pause générale

    // Attributs liés au score et au temps
    private int score = 0;
    private int currentLevel = 1;
    private final int maxLevels = 2;
    private long levelStartTime; // Moment où le niveau commence
    private long elapsedTime;    // Temps écoulé en secondes
    private long displayedTime;  // Temps affiché, mis à jour une fois par seconde
    private long bestTime = Long.MAX_VALUE; // Meilleur temps (record)

    // Attributs liés à l'affichage
    private final GraphicsContext gc;
    private boolean isDarkMode;
    private final Button toggleThemeButton;
    private String activeBonusMessage = ""; // Message du bonus actif
    private double bonusMessageDuration = 0; // Durée restante d'affichage du message

    public GameEngine(Canvas canvas, boolean isDarkMode, Button toggleThemeButton) {
        this.gc = canvas.getGraphicsContext2D();
        this.ball = new Ball();
        this.racket = new Racket();
        this.brickManager = new BrickManager();
        this.isDarkMode = isDarkMode;
        this.toggleThemeButton = toggleThemeButton;
    }

    // Méthodes de gestion de la raquette
    public void setRacketPosition(double x) {
        if (!paused && !gamePaused) {
            racket.setXPos(x);
        }
    }

    // Méthodes de gestion des entrées utilisateur
    public void handleUserInput(String input) {
        if (gamePaused) {
            switch (input) {
                case "next" -> {
                    currentLevel++;
                    if (currentLevel > maxLevels) {
                        gameStarted = false;
                    } else {
                        loadLevel();
                    }
                    gamePaused = false;
                }
                case "retry" -> {
                    loadLevel();
                    gamePaused = false;
                }
                case "quit" -> System.exit(0);
            }
        }
        if ("pause".equals(input)) {
            paused = !paused; // Active ou désactive la pause
        }
    }

    // Méthodes de configuration du jeu
    public void setDarkMode(boolean isDarkMode) {
        this.isDarkMode = isDarkMode;
    }

    public void startGame() {
        gameStarted = true;
        gamePaused = false;
        paused = false;
        resetGame();
    }

    private void resetGame() {
        score = 0;
        currentLevel = 1;
        loadLevel();
        ball.reset();
    }

    private void loadLevel() {
        brickManager.resetBricks(currentLevel);
        score = 0;
        ball.reset();
        activeBonuses.clear(); // Efface tous les bonus avant de charger le nouveau niveau
        levelStartTime = System.currentTimeMillis(); // Enregistre le temps actuel
        elapsedTime = 0;
    }

    public boolean isGameStarted() {
        return gameStarted;
    }

    // Méthode principale de mise à jour du jeu
    public void run() {
        if (!gameStarted) {
            toggleThemeButton.setVisible(true);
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

    // Méthodes de mise à jour de la logique du jeu
    private void updateGameLogic() {
        ball.move();
        ball.checkWallCollision();
        handleBallCollisions();
        handleBrickCollisions();
        handleLevelProgression();
        updateBonuses();
        updateTime();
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
        int collisionType = brickManager.checkBrickCollision(ball);
        Brick collidedBrick = brickManager.getLastCollidedBrick();

        switch (collisionType) {
            case 0 -> { // Collision verticale, brique détruite
                Audio.playSound("/org/openjfx/audio/casse.wav");
                System.out.println("Collision verticale, brique détruite (0)");
                handleBonus(collidedBrick);
                ball.reverseYSpeed();
            }
            case 1 -> { // Collision verticale, brique non détruite
                Audio.playSound("/org/openjfx/audio/casse.wav");
                ball.reverseYSpeed();
                System.out.println("Collision verticale, brique non détruite (1)");
            }
            case 2 -> { // Collision horizontale, brique détruite
                Audio.playSound("/org/openjfx/audio/casse.wav");
                System.out.println("Collision horizontale, brique détruite (2)");
                handleBonus(collidedBrick);
                // ball.reverseYSpeed();
            }
            case 3 -> { // Collision horizontale, brique non détruite
                // ball.reverseYSpeed();
                // System.out.println("Collision horizontale, brique non détruite (3)");
            }
            case 5 -> { // Collision avec un coin, brique détruite
                ball.reverseXSpeed();
                Audio.playSound("/org/openjfx/audio/casse.wav");
                ball.reverseYSpeed();
                handleBonus(collidedBrick);
                adjustBallPositionAfterCornerCollision(ball, collidedBrick);
                System.out.println("Collision avec un coin (5)");
            }
            case 6 -> { // Collision avec un coin, brique non détruite
                Audio.playSound("/org/openjfx/audio/casse.wav");
                ball.reverseXSpeed();
                ball.reverseYSpeed();
                adjustBallPositionAfterCornerCollision(ball, collidedBrick);
                System.out.println("Collision avec un coin (6)");
            }
            default -> {
                // Pas de collision
                // System.out.println("Aucune collision détectée (4)");
            }
        }
    }

    private void handleLevelProgression() {
        if (brickManager.areAllBricksDestroyed()) {
            gamePaused = true;
            activeBonuses.clear(); // Supprime tous les bonus actifs
            if (elapsedTime < bestTime) {
                bestTime = elapsedTime;
                System.out.println("Nouveau record ! Temps : " + bestTime + " secondes");
            }
        }
    }

    private void updateTime() {
        long currentTime = System.currentTimeMillis(); // Temps actuel
        elapsedTime = (currentTime - levelStartTime) / 1000; // Temps écoulé en secondes

        // Afficher uniquement si une nouvelle seconde s'est écoulée
        if (elapsedTime != displayedTime) {
            displayedTime = elapsedTime;
            System.out.println("Temps écoulé : " + displayedTime + " secondes");
        }
    }

    // Méthodes de gestion des bonus
    private void handleBonus(Brick collidedBrick) {
        if (collidedBrick instanceof BonusBrick) {
            score += 10; // Ajoute un score pour les briques bonus
            Bonus bonus = ((BonusBrick) collidedBrick).generateBonus();
            if (bonus != null) {
                activeBonuses.add(bonus); // Ajoute le bonus généré à la liste des bonus actifs
            }
        } else {
            score += 10; // Ajoute un score pour les autres types de briques
        }
    }

    private void updateBonuses() {
        for (Iterator<Bonus> iterator = activeBonuses.iterator(); iterator.hasNext(); ) {
            Bonus bonus = iterator.next();
            bonus.update();

            if (bonus.checkCollision(racket)) {
                activateBonus(bonus); // Applique le bonus
                iterator.remove();    // Supprime le bonus collecté
                continue;
            }

            bonus.reduceDuration(0.016); // Réduit la durée du bonus (~60 FPS)

            if (bonus.isExpired() || bonus.isOutOfScreen(GameSettings.HEIGHT)) {
                iterator.remove(); // Supprime les bonus expirés ou hors écran
            }
        }

        // Réduit la durée d'affichage du message
        if (bonusMessageDuration > 0) {
            bonusMessageDuration -= 0.016; // Diminue la durée restante pour afficher le message
            if (bonusMessageDuration <= 0) {
                activeBonusMessage = ""; // Efface le message une fois expiré
            }
        }
    }

    private void activateBonus(Bonus bonus) {
        switch (bonus.getType()) {
            case 0 -> {
                // Agrandit la raquette
                racket.setWidth(racket.getWidth() + 20);
                scheduleBonusReset(bonus.getDuration(), () -> racket.setWidth(racket.getWidth() - 20));
                setBonusMessage("Raquette agrandie 8sec !");
            }
            case 1 -> {
                // Ralentit la balle
                ball.setSpeed(ball.getYSpeed() * 0.8, ball.getXSpeed() * 0.8);
                scheduleBonusReset(bonus.getDuration(), () -> ball.setSpeed(ball.getYSpeed() / 0.8, ball.getXSpeed() / 0.8));
                setBonusMessage("Balle ralentie 5sec !");
            }
            case 2 -> {
                // Augmente temporairement le score
                if (brickManager.checkBrickCollision(ball) == 0) {
                    brickManager.setTemporaryScoreBonus(brickManager.getTemporaryScoreBonus() + 40);
                }
                scheduleBonusReset(bonus.getDuration(), () -> score += brickManager.getTemporaryScoreBonus());
                scheduleBonusReset(bonus.getDuration(), () -> brickManager.setTemporaryScoreBonus(0));
                setBonusMessage("Score x5 10sec !");
            }
            default -> throw new IllegalStateException("Type de bonus inconnu : " + bonus.getType());
        }
    }

    private void scheduleBonusReset(double duration, Runnable resetAction) {
        new Thread(() -> {
            try {
                Thread.sleep((long) (duration * 1000)); // Convertit les secondes en millisecondes
                resetAction.run(); // Exécute l'action de réinitialisation
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    // Méthode pour ajuster la position de la balle après une collision avec un coin
    private void adjustBallPositionAfterCornerCollision(Ball ball, Brick brick) {
        double ballX = ball.getXPos();
        double ballY = ball.getYPos();
        double radius = ball.getRadius();

        double brickX = brick.getX();
        double brickY = brick.getY();
        double brickWidth = brick.getWidth();
        double brickHeight = brick.getHeight();

        // Vérifier quel coin a été touché
        if (CollisionUtils.isCollidingCorner(ballX, ballY, radius, brickX, brickY)) {
            ball.setXPos(brickX - 2 * radius); // Coin supérieur gauche
            ball.setYPos(brickY - 2 * radius);
        } else if (CollisionUtils.isCollidingCorner(ballX, ballY, radius, brickX + brickWidth, brickY)) {
            ball.setXPos(brickX + brickWidth + 2 * radius); // Coin supérieur droit
            ball.setYPos(brickY - 2 * radius);
        } else if (CollisionUtils.isCollidingCorner(ballX, ballY, radius, brickX, brickY + brickHeight)) {
            ball.setXPos(brickX - 2 * radius); // Coin inférieur gauche
            ball.setYPos(brickY + brickHeight + 2 * radius);
        } else if (CollisionUtils.isCollidingCorner(ballX, ballY, radius, brickX + brickWidth, brickY + brickHeight)) {
            ball.setXPos(brickX + brickWidth + 2 * radius); // Coin inférieur droit
            ball.setYPos(brickY + brickHeight + 2 * radius);
        }
    }

    // Méthodes de rendu
    private void renderScene() {
        toggleThemeButton.setVisible(false);
        Color backgroundColor = isDarkMode ? Color.BLACK : Color.WHITE; // Ajustement en fonction du mode
        Color textColor = isDarkMode ? Color.WHITE : Color.BLACK;       // Ajustement en fonction du mode

        // Effacer l'écran
        gc.setFill(backgroundColor);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);

        // Dessiner les éléments du jeu
        racket.draw(gc, isDarkMode);
        ball.draw(gc, isDarkMode);
        brickManager.drawBricks(gc, isDarkMode);

        // Afficher les informations du jeu
        gc.setFill(textColor);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.LEFT);
        gc.fillText("Score: " + score, 20, 30);
        gc.fillText("Niveau: " + currentLevel, GameSettings.WIDTH - 150, 30);
        gc.fillText("Temps: " + displayedTime + "s", 20, 60);
        gc.fillText("Record: " + (bestTime == Long.MAX_VALUE ? "N/A" : bestTime + "s"), 20, 90);

        // Dessiner les bonus actifs
        for (Bonus bonus : activeBonuses) {
            bonus.draw(gc);
        }

        // Afficher le message du bonus actif
        if (!activeBonusMessage.isEmpty()) {
            gc.setFill(textColor);
            gc.setFont(Font.font(30)); // Taille de la police
            gc.setTextAlign(TextAlignment.CENTER);
            gc.fillText(activeBonusMessage, GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
        }
    }

    private void renderStartScreen() {
        Color backgroundColor = isDarkMode ? Color.BLACK : Color.WHITE; // Ajustement en fonction du mode
        Color textColor = isDarkMode ? Color.WHITE : Color.BLACK;       // Ajustement en fonction du mode

        gc.setFill(backgroundColor);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);
        gc.setFill(textColor);
        gc.setFont(Font.font(25));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("Cliquez pour démarrer", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
    }

    private void renderPauseScreen() {
        Color backgroundColor = isDarkMode ? Color.BLACK : Color.WHITE; // Ajustement en fonction du mode
        Color textColor = isDarkMode ? Color.WHITE : Color.BLACK;       // Ajustement en fonction du mode

        gc.setFill(backgroundColor);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);

        gc.setFill(textColor);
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
        gc.fillText("Appuyez sur [P] pour reprendre", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2 + 40);
    }

    // Méthodes d'accès aux attributs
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

    public void setBonusMessage(String message) {
        activeBonusMessage = message; // Définit le message
        bonusMessageDuration = 1.5;
    }
}