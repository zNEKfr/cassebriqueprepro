package org.openjfx;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BonusManager {
    private final List<Bonus> activeBonuses = new ArrayList<>();

    public void updateBonuses(Racket racket, Ball ball, double deltaTime, GameState gameState) {
        for (Iterator<Bonus> iterator = activeBonuses.iterator(); iterator.hasNext();) {
            Bonus bonus = iterator.next();
            bonus.update();

            if (bonus.checkCollision(racket)) {
                applyBonus(bonus, gameState, racket, ball);
                iterator.remove();
                continue;
            }

            bonus.reduceDuration(deltaTime);

            if (bonus.isExpired() || bonus.isOutOfScreen(GameSettings.HEIGHT)) {
                iterator.remove();
            }
        }
    }

    public void addBonus(Bonus bonus) {
        activeBonuses.add(bonus);
    }

    private void applyBonus(Bonus bonus, GameState gameState, Racket racket, Ball ball) {
        switch (bonus.getType()) {
            case 0 -> {
                racket.setWidth(racket.getWidth() + 20);
                scheduleReset(() -> racket.setWidth(racket.getWidth() - 20), bonus.getDuration());
            }
            case 1 -> {
                ball.setSpeed(ball.getYSpeed() * 0.8, ball.getXSpeed() * 0.8);
                scheduleReset(() -> ball.setSpeed(ball.getYSpeed() / 0.8, ball.getXSpeed() / 0.8), bonus.getDuration());
            }
            case 2 -> {
                gameState.setScore(gameState.getScore() + 50);
            }
        }
    }

    private void scheduleReset(Runnable resetAction, double duration) {
        new Thread(() -> {
            try {
                Thread.sleep((long) (duration * 1000));
                resetAction.run();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    public List<Bonus> getActiveBonuses() {
        return activeBonuses;
    }
}