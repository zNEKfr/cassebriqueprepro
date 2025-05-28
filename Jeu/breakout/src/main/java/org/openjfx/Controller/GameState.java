package org.openjfx.Controller;

import java.util.ArrayList;
import java.util.List;

import org.openjfx.GameSettings;
import org.openjfx.Model.Ball;
import org.openjfx.Model.Blaster;
import org.openjfx.Model.Bonus;
import org.openjfx.Model.Racket;

public class GameState {
    // a part 
    private GameEngine gameEngine;





    // Objets du jeu
    private Ball ball;
    private Racket racket;
    private BrickManager brickManager;
    private List<Bonus> activeBonuses;
    private final Blaster blaster = new Blaster("/Images/Blasterimage2/");
    private Racket racketPlayer2;



    // Variables d'état
    private boolean gameStarted;
    private boolean gamePaused; // Pause spécifique pour niveaux terminés
    private boolean paused;     // Pause générale

    // Variables de score et de niveau
    private int score;
    private int currentLevel;
    private final int maxLevels = 10;

    // Variables de temps
    private long levelStartTime;
    private long elapsedTime;
    private long displayedTime;
    private long bestTime;

    // Messages et durée des bonus
    private String activeBonusMessage;
    private String TimeBonusMessage;
    private double bonusMessageDuration;
    

    public GameState() {
        // Initialisation des objets du jeu
        this.ball = new Ball();
        this.racket = new Racket();
        this.brickManager = new BrickManager();
        this.activeBonuses = new ArrayList<>();

        // Initialisation des variables d'état
        this.gameStarted = false;
        this.gamePaused = false;
        this.paused = false;

        // Initialisation des scores et du temps
        this.score = 0;
        this.currentLevel = 1;
        this.bestTime = Long.MAX_VALUE;

        // Initialisation des messages
        this.activeBonusMessage = "";
        this.bonusMessageDuration = 0;
    }

    // Getters et setters pour chaque variable

    // Objets du jeu
    public Ball getBall() {
        return ball;
    }

    public void initializeMultiplayer() {
    if (isMultiplayer) {
        this.racketPlayer2 = new Racket();
        this.racketPlayer2.setXPos(GameSettings.WIDTH / 2 + 100);
    }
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

    public BrickManager getBrickManager() {
        return brickManager;
    }

    public void setBrickManager(BrickManager brickManager) {
        this.brickManager = brickManager;
    }

    public List<Bonus> getActiveBonuses() {
        return activeBonuses;
    }

    public void setActiveBonuses(List<Bonus> activeBonuses) {
        this.activeBonuses = activeBonuses;
    }

    // Variables d'état
    public boolean isGameStarted() {
        return gameStarted;
    }

    public void setGameStarted(boolean gameStarted) {
        this.gameStarted = gameStarted;
    }

    public boolean isGamePaused() {
        return gamePaused;
    }

    public void setGamePaused(boolean gamePaused) {
        this.gamePaused = gamePaused;
        System.out.println("État de pause manuelle mis à jour : " + gamePaused);
    }

    public boolean isPaused() {
        return paused;
    }

    public void setPaused(boolean paused) {
        this.paused = paused;
        System.out.println("État de pause générale mis à jour : " + paused);
    }
    public void togglePause() {
        paused = !paused;
    }
    

    public void activateBlaster() {
        if (!blaster.getblasterbonus()) { // N'active que si le blaster est inactif
            blaster.resetToRacketPosition(racket); // Réinitialise à la position de la raquette
            blaster.activerblaster(); // Active le blaster
        }
    }
    public void updateBlaster() {
        if (blaster.getblasterbonus()) { // Vérifie si le blaster est actif
            blaster.update(brickManager, racket); // Passe également la raquette pour le recentrage
        }
    }

    public Racket getRacketPlayer2() {
        return racketPlayer2;
    }


    private boolean isMultiplayer = false;

    public boolean isMultiplayer() {
        return isMultiplayer;
    }
    
    public void setMultiplayer(boolean isMultiplayer) {
        this.isMultiplayer = isMultiplayer;
    }

    
    
    

    public Blaster getBlaster() {
        return blaster;
    }

    // Variables de score et de niveau
    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(int currentLevel) {
        this.currentLevel = currentLevel;
    }

    public int getMaxLevels() {
        return maxLevels;
    }

    public void resetState() {
        gameStarted = false;
        paused = false;
        gamePaused = false;
        currentLevel = 1;
        score = 0;
        activeBonuses.clear();
    }

    public void setGameEngine(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }
    

    // Variables de temps
    public long getLevelStartTime() {
        return levelStartTime;
    }

    public void setLevelStartTime(long levelStartTime) {
        this.levelStartTime = levelStartTime;
    }

    public void SetTimeBonusMessage(String TimeBonusMessage){
        this.TimeBonusMessage=TimeBonusMessage;
    }
    public String GetTimeBonusMessage(){
        return this.TimeBonusMessage;
    }

    public long getElapsedTime() {
        return elapsedTime;
    }

    public void setElapsedTime(long elapsedTime) {
        this.elapsedTime = elapsedTime;
    }

    public long getDisplayedTime() {
        return displayedTime;
    }

    public void setDisplayedTime(long displayedTime) {
        this.displayedTime = displayedTime;
    }

    public long getBestTime() {
        return bestTime;
    }

    public void setBestTime(long bestTime) {
        this.bestTime = bestTime;
    }

    // Messages et durée des bonus
    public String getActiveBonusMessage() {
        return activeBonusMessage;
    }

    public void setActiveBonusMessage(String activeBonusMessage) {
        this.activeBonusMessage = activeBonusMessage;
    }

    public double getBonusMessageDuration() {
        return bonusMessageDuration;
    }

    public void setBonusMessageDuration(double bonusMessageDuration) {
        this.bonusMessageDuration = bonusMessageDuration;
    }
}