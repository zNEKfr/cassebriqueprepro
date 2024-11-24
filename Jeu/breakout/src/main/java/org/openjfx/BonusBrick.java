package org.openjfx;
import javafx.scene.paint.Color;
public class BonusBrick extends Brick {
    public BonusBrick(double x, double y, int width, int height) {
        super(x, y, width, height, 1);
    }

    @Override
    protected void updateColor() {
        colordark = Color.GREEN; // Couleur pour indiquer un bonus
        colornodark = Color.GREEN;
    }

    @Override
    public void onHit() {
        health = 0;
        generateBonus();
    }
    
    private void generateBonus() {
        BrickManager brickManager = BrickManager.getInstance(); // Singleton ou autre méthode d'accès
        double bonusX = getX() + getWidth() / 2;
        double bonusY = getY();
        Bonus bonus = getRandomBonus(bonusX, bonusY);
        brickManager.addBonus(bonus);
            }
            
            private int getWidth() {
                return this.width;
            }
        
            private Bonus getRandomBonus(double x, double y) {
        int rand = (int) (Math.random() * 2);
        return switch (rand) {
            case 0 -> new BonusGrowRacket(x, y);
            case 1 -> new BonusSlowDown(x, y);
            default -> throw new IllegalArgumentException("Type de bonus inconnu");
        };
    }
    
}