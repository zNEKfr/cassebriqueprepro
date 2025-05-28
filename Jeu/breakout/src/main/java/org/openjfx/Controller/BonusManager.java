package org.openjfx.Controller;

import java.util.Iterator;

import org.openjfx.GameSettings;
import org.openjfx.Model.Bonus;


public class BonusManager {
    private final GameState gameState;

    public BonusManager(GameState gameState) {
        this.gameState = gameState;
    }

    public void updateBonuses() {
        Iterator<Bonus> iterator = gameState.getActiveBonuses().iterator();
        while (iterator.hasNext()) {
            Bonus bonus = iterator.next();
            bonus.update();

            if (bonus.checkCollision(gameState.getRacket())) {
                activateBonus(bonus);
                iterator.remove();
                continue;
            }
            if(gameState.isMultiplayer()){
                if (bonus.checkCollision(gameState.getRacketPlayer2())) {
                    activateBonus2(bonus);
                    iterator.remove();
                    continue;
                }
            }
            

            bonus.reduceDuration(0.016);

            if (bonus.isExpired() || bonus.isOutOfScreen(GameSettings.HEIGHT)) {
                iterator.remove();
            }
        }

        if (gameState.getBonusMessageDuration() > 0) {
            gameState.setBonusMessageDuration(gameState.getBonusMessageDuration() - 0.016);
            if (gameState.getBonusMessageDuration() <= 0) {
                gameState.setActiveBonusMessage("");
            }
        }
    }
    /**
     * @return Actionne les effets du bonus.
     */
    
    public void activateBonus(Bonus bonus) {
        switch (bonus.getType()) {
            case 0 -> {
                // Agrandit la raquette
                gameState.getRacket().setWidth(gameState.getRacket().getWidth() + 20);
                scheduleBonusReset(bonus.getDuration(), () -> gameState.getRacket().setWidth(gameState.getRacket().getWidth() - 20));
                setBonusMessage("Raquette agrandie 8sec !");
            }
            case 1 -> {
                // Ralentit la balle
                gameState.getBall().setSpeed(gameState.getBall().getYSpeed() * 0.8, gameState.getBall().getXSpeed() * 0.8);
                scheduleBonusReset(bonus.getDuration (), () -> gameState.getBall().setSpeed(gameState.getBall().getYSpeed() / 0.8, gameState.getBall().getXSpeed() / 0.8));
                setBonusMessage("Balle ralentie 5sec !");
            }
            case 2 -> {
                // Augmente temporairement le score
                if (gameState.getBrickManager().checkBrickCollision(gameState.getBall()) == 0) {
                    gameState.getBrickManager().setTemporaryScoreBonus(gameState.getBrickManager().getTemporaryScoreBonus() + 40);
                }
                scheduleBonusReset(bonus.getDuration(), () -> gameState.setScore(gameState.getScore() + gameState.getBrickManager().getTemporaryScoreBonus()));
                scheduleBonusReset(bonus.getDuration(), () -> gameState.getBrickManager().setTemporaryScoreBonus(0));
                setBonusMessage("Score x5 10sec !");
            }
            case 3->{
                gameState.getBall().setSize(gameState.getBall().getSize()+13);
                scheduleBonusReset(bonus.getDuration(),() -> gameState.getBall().setSize((gameState.getBall().getSize()-13)));
                setBonusMessage("Balle agrandie 5sec !");
            }
            case 4 -> {
                gameState.getBlaster().activerblaster(); // Active le blaster
                setBonusMessage("Blaster activé pendant 5 secondes!");
            }
            
            default -> throw new IllegalStateException("Type de bonus inconnu : " + bonus.getType());
        }
    }

    public void activateBonus2(Bonus bonus) {
        switch (bonus.getType()) {
            case 0 -> {
                // Agrandit la raquette
                gameState.getRacketPlayer2().setWidth(gameState.getRacket().getWidth() + 20);
                scheduleBonusReset(bonus.getDuration(), () -> gameState.getRacketPlayer2().setWidth(gameState.getRacketPlayer2().getWidth() - 20));
                setBonusMessage("Raquette agrandie 8sec !");
            }
            case 1 -> {
                // Ralentit la balle
                gameState.getBall().setSpeed(gameState.getBall().getYSpeed() * 0.8, gameState.getBall().getXSpeed() * 0.8);
                scheduleBonusReset(bonus.getDuration (), () -> gameState.getBall().setSpeed(gameState.getBall().getYSpeed() / 0.8, gameState.getBall().getXSpeed() / 0.8));
                setBonusMessage("Balle ralentie 5sec !");
            }
            case 2 -> {
                // Augmente temporairement le score
                if (gameState.getBrickManager().checkBrickCollision(gameState.getBall()) == 0) {
                    gameState.getBrickManager().setTemporaryScoreBonus(gameState.getBrickManager().getTemporaryScoreBonus() + 40);
                }
                scheduleBonusReset(bonus.getDuration(), () -> gameState.setScore(gameState.getScore() + gameState.getBrickManager().getTemporaryScoreBonus()));
                scheduleBonusReset(bonus.getDuration(), () -> gameState.getBrickManager().setTemporaryScoreBonus(0));
                setBonusMessage("Score x5 10sec !");
            }
            case 3->{
                gameState.getBall().setSize(gameState.getBall().getSize()+13);
                scheduleBonusReset(bonus.getDuration(),() -> gameState.getBall().setSize((gameState.getBall().getSize()-13)));
                setBonusMessage("Balle agrandie 5sec !");
            }
            case 4 -> {
                gameState.getBlaster().activerblaster(); // Active le blaster
                setBonusMessage("Blaster activé pendant 5 secondes!");
            }
            
            default -> throw new IllegalStateException("Type de bonus inconnu : " + bonus.getType());
        }
    }

    private void scheduleBonusReset(double duration, Runnable resetAction) {
        new Thread(() -> {
            try {
                Thread.sleep((long) (duration * 1000));
                resetAction.run();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    public void setBonusMessage(String message) {
        gameState.setActiveBonusMessage(message);
        gameState.setBonusMessageDuration(1.5);
    }
}