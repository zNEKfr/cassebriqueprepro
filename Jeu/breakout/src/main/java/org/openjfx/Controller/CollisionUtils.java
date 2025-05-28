package org.openjfx.Controller;

import org.openjfx.Model.Ball;
import org.openjfx.Model.Blaster;
import org.openjfx.Model.Bonus;
import org.openjfx.Model.Brick.BonusBrick;
import org.openjfx.Model.Brick.Brick;
import org.openjfx.Model.Racket;

public class CollisionUtils {
    private final GameState gameState;
    private final BonusManager bonusManager;

    public CollisionUtils(GameState gameState, BonusManager bonusManager) {
        this.gameState = gameState;
        this.bonusManager = bonusManager;
    }

    /**
     * Gère toutes les collisions dans le jeu.
     */
    public void handleCollisions() {
        handleBallCollisions();
        handleBrickCollisions();
    }

    /**
     * Gère les collisions entre la balle et la raquette.
     */
    private void handleBallCollisions() {
        Ball ball = gameState.getBall();
        Racket racket = gameState.getRacket();
        

        if (ball.checkRacketCollision(racket)) {
            gameState.setScore(gameState.getScore() + 5);
        }
        if(gameState.isMultiplayer()){
            Racket racket2=gameState.getRacketPlayer2(); 
            if (ball.checkRacketCollision(racket2)) {
                gameState.setScore(gameState.getScore() + 5);
            }
        }
        

        if (ball.isOutOfBound()) {
            gameState.setGameStarted(false);
        }
    }

    /**
     * Gère les collisions entre la balle et les briques.
     */
    private void handleBrickCollisions() {
        Ball ball = gameState.getBall();
        BrickManager brickManager = gameState.getBrickManager();
        int collisionType = brickManager.checkBrickCollision(ball);
        Brick collidedBrick = brickManager.getLastCollidedBrick();

        switch (collisionType) {
            case 0: // Collision verticale, brique détruite
            Audio.playSound("/org/openjfx/audio/casse.wav");
                System.out.println("Collision verticale, brique détruite (0)");
                handleBonus(collidedBrick);
                ball.reverseYSpeed();
                break;
    
            case 1: // Collision verticale, brique non détruite
                ball.reverseYSpeed();
                System.out.println("Collision verticale, brique non détruite (1)");
                break;
    
            case 2: // Collision horizontale, brique détruite
                Audio.playSound("/org/openjfx/audio/casse.wav");
                System.out.println("2Collision horizontale, brique détruite (2)");
                handleBonus(collidedBrick);
                //ball.reverseYSpeed();
                break;
    
            case 3: // Collision horizontale, brique non détruite
                //ball.reverseYSpeed();
                //System.out.println("bCollision horizontale, brique non détruite (3)");
                break;
    
            case 5:
            Audio.playSound("/org/openjfx/audio/casse.wav"); 
            ball.reverseXSpeed();
            ball.reverseYSpeed();// Collision avec un coin, brique détruite
            case 6: // Collision avec un coin, brique non détruite
               
                ball.reverseYSpeed();
                adjustBallPositionAfterCornerCollision(ball, collidedBrick);
                System.out.println("Collision avec un coin (" + collisionType + ")");
                if (collisionType == 5) handleBonus(collidedBrick);
                break;
    
            case 4: // Pas de collision
            default:
                //System.out.println("Aucune collision détectée (4)");
                break;
        }
    }


    /**
     * Gère l'effet d'un bonus lorsque la balle entre en collision avec une brique.
     *
     * @param collidedBrick La brique avec laquelle la balle est entrée en collision.
     */
    private void handleBonus(Brick collidedBrick) {
        if (collidedBrick instanceof BonusBrick bonusBrick) {
            gameState.setScore(gameState.getScore() + 10); // Ajoute un score pour les briques bonus
            Bonus bonus = (Bonus) bonusBrick.generateBonus();
            if (bonus != null) {
                gameState.getActiveBonuses().add(bonus); // Ajoute le bonus généré à la liste des bonus actifs
            }
        } else {
            gameState.setScore(gameState.getScore() + 10); // Ajoute un score pour les autres types de briques
        }
    }

    /**
     * Ajuste la position de la balle après une collision avec un coin.
     */
    private void adjustBallPositionAfterCornerCollision(Ball ball, Brick brick) {
        double ballX = ball.getXPos();
        double ballY = ball.getYPos();
        double radius = ball.getRadius();

        double brickX = brick.getX();
        double brickY = brick.getY();
        double brickWidth = brick.getWidth();
        double brickHeight = brick.getHeight();

        // Vérifier quel coin a été touché
        if (isCollidingCorner(ballX, ballY, radius, brickX, brickY)) {
            ball.setXPos(brickX - 2 * radius); // Coin supérieur gauche
            ball.setYPos(brickY - 2 * radius);
        } else if (isCollidingCorner(ballX, ballY, radius, brickX + brickWidth, brickY)) {
            ball.setXPos(brickX + brickWidth + 2 * radius); // Coin supérieur droit
            ball.setYPos(brickY - 2 * radius);
        } else if (isCollidingCorner(ballX, ballY, radius, brickX, brickY + brickHeight)) {
            ball.setXPos(brickX - 2 * radius); // Coin inférieur gauche
            ball.setYPos(brickY + brickHeight + 2 * radius);
        } else if (isCollidingCorner(ballX, ballY, radius, brickX + brickWidth, brickY + brickHeight)) {
            ball.setXPos(brickX + brickWidth + 2 * radius); // Coin inférieur droit
            ball.setYPos(brickY + brickHeight + 2 * radius);
        }
    }

    // Méthodes utilitaires pour la détection des collisions

    /**
     * Vérifie si un cercle (balle) est en collision avec un rectangle (brique ou raquette).
     */
    public static boolean isCircleCollidingWithRectangle(double circleX, double circleY, double radius,
                                                         double rectX, double rectY, double rectWidth, double rectHeight) {
        // Trouver le point le plus proche du centre du cercle dans le rectangle
        double closestX = Math.max(rectX, Math.min(circleX, rectX + rectWidth));
        double closestY = Math.max(rectY, Math.min(circleY, rectY + rectHeight));

        // Calculer la distance entre le centre du cercle et ce point
        double distanceX = circleX - closestX;
        double distanceY = circleY - closestY;

        // Vérifier si la distance est inférieure ou égale au rayon
        return (distanceX * distanceX + distanceY * distanceY) <= (radius * radius);
    }

    

    /**
     * Vérifie si un cercle est en collision avec les flancs gauche ou droit d'un rectangle.
     */
    public static boolean isCircleCollidingWithFlanc(double circleX, double circleY, double radius,
                                                     double rectX, double rectY, double rectWidth, double rectHeight) {
        boolean collidesWithLeft = Math.abs(circleX - rectX) <= radius
                && circleY >= rectY && circleY <= rectY + rectHeight;
        boolean collidesWithRight = Math.abs(circleX - (rectX + rectWidth)) <= radius
                && circleY >= rectY && circleY <= rectY + rectHeight;

        

        return collidesWithLeft || collidesWithRight;
    }

    /**
     * Vérifie si un cercle est en collision avec un coin d'un rectangle.
     */
    public static boolean isCollidingCorner(double cx, double cy, double radius,
                                            double cornerX, double cornerY) {
        // Calculer la distance entre le centre du cercle et le coin
        double distance = Math.sqrt(Math.pow(cx - cornerX, 2) + Math.pow(cy - cornerY, 2));

        // Collision si la distance est inférieure ou égale au rayon
        return distance <= radius;
    }



    /**
 * Vérifie si le blaster entre en collision avec une brique.
 *
 * @param blaster Le blaster dont la collision doit être vérifiée.
 * @param brick   La brique avec laquelle vérifier la collision.
 * @return true si le blaster est en collision avec la brique, sinon false.
 */
public static boolean isBlasterCollidingWithBrick(Blaster blaster, Brick brick) {
    double blasterX = blaster.getPositionx();
    double blasterY = blaster.getPositiony();
    double blasterWidth = 100;  // Ajoutez une méthode pour obtenir la largeur
    double blasterHeight = 30; // Ajoutez une méthode pour obtenir la hauteur

    double brickX = brick.getX();
    double brickY = brick.getY();
    double brickWidth = brick.getWidth();
    double brickHeight = brick.getHeight();

    // Vérification de l'intersection entre les deux rectangles
    return blasterX < brickX + brickWidth-40 &&
           blasterX + blasterWidth-40 > brickX &&
           blasterY < brickY + brickHeight-60 &&
           blasterY + blasterHeight > brickY;
}


}