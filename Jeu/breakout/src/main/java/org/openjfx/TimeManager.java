package org.openjfx;

public class TimeManager {
    private final GameState gameState;

    public TimeManager(GameState gameState) {
        this.gameState = gameState;
    }

    public void updateTime() {
        long currentTime = System.currentTimeMillis();
        gameState.setElapsedTime((currentTime - gameState.getLevelStartTime()) / 1000);

        if (gameState.getElapsedTime() != gameState.getDisplayedTime()) {
            gameState.setDisplayedTime(gameState.getElapsedTime());
            System.out.println("Temps écoulé : " + gameState.getDisplayedTime() + " secondes");
        }
    }
}