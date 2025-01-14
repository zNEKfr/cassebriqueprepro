package org.openjfx.Controller;

public class InputHandler {
    private final GameState gameState;
    private final LevelManager levelManager;

    public InputHandler(GameState gameState, LevelManager levelManager) {
        this.gameState = gameState;
        this.levelManager = levelManager;
    }

    public void handleUserInput(String input) {
        if (gameState.isGamePaused() || gameState.isPaused()) { // Inclure aussi la pause générale
            switch (input) {
                case "next" -> {
                    gameState.setCurrentLevel(gameState.getCurrentLevel() + 1);
                    if (gameState.getCurrentLevel() > gameState.getMaxLevels()) {
                        gameState.setGameStarted(false);
                    } else {
                        levelManager.loadLevel();
                    }
                    gameState.setGamePaused(false);
                }
                case "retry" -> {
                    levelManager.loadLevel();
                    gameState.setGamePaused(false);
                }
                case "quit" -> System.exit(0);
                case "home" -> { // Ajouté
                    gameState.setGameStarted(false);
                    gameState.setPaused(false);
                    gameState.setGamePaused(false);
                    // Autres actions pour réinitialiser si nécessaire
                }
            }
        }
        if ("pause".equals(input)) {
            gameState.setPaused(!gameState.isPaused());
        }
    }
    

    public void setRacketPosition(double x) {
        if (!gameState.isPaused() && !gameState.isGamePaused()) {
            gameState.getRacket().setXPos(x);
        }
    }
}