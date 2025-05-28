package org.openjfx.Controller;

import org.openjfx.Model.Level;

public class LevelManager {
    private final GameState gameState;

    public LevelManager(GameState gameState) {
        this.gameState = gameState;
    }

    public void loadLevel() {

        gameState.getBrickManager().resetBricks(gameState.getCurrentLevel());
        int currentLevel= gameState.getCurrentLevel();
        int [][] levelData=Level.getLevel(currentLevel);
        gameState.setScore(0);
        gameState.getBall().reset();
        gameState.getActiveBonuses().clear();
        gameState.setLevelStartTime(System.currentTimeMillis());
        gameState.setElapsedTime(0);
    }

    public void resetGame() {
        gameState.setScore(0);
        loadLevel();
        gameState.getBall().reset();
    }

    public void handleLevelProgression() {
        if (gameState.getBrickManager().areAllBricksDestroyed()) {
            gameState.setPaused(true);
            gameState.getActiveBonuses().clear();
            if (gameState.getElapsedTime() < gameState.getBestTime()) {
                gameState.setBestTime(gameState.getElapsedTime());
                System.out.println("Nouveau record ! Temps : " + gameState.getBestTime() + " secondes");
            }
        }
    }
}