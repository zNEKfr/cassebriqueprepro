package org.openjfx;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.util.Duration;


public class GameEngine {
    private final GraphicsContext gc;
    private final Ball ball;
    private final Racket racket;
    private Blaster blaster;
    private final BrickManager brickManager;
    private boolean gameStarted = false;
    private int score = 0;
    private boolean isBlasterActive = true;
    Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5), e -> deactivateBlasterBonus()));

    public GameEngine(Canvas canvas) {
        this.gc = canvas.getGraphicsContext2D();
        this.ball = new Ball();
        this.racket = new Racket();
        this.brickManager = new BrickManager();
        String basePath = "/Images/Blasterimage2/";
        blaster=new Blaster(basePath);
        
        
        
    }
    
        
    public void setRacketPosition(double x) {
        racket.setXPos(x);
        blaster.setPositionx(x);
    }

    public void setBlasterpositiony(int y ){
        blaster.setPositiony(y);
    }
   

    public void startGame() {
        gameStarted = true;
    }
    public void deactivateBlasterBonus() {
        this.isBlasterActive = false;
        ball.reset();
        
    }
   

    public void run() {
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);
        racket.draw(gc);
        brickManager.drawBricks(gc);
        if (gameStarted) {
            
            
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(25));
            gc.fillText("Score: " + score, GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
            if(!isBlasterActive){
                ball.move();
                ball.checkWallCollision();
                

                if (ball.checkRacketCollision(racket)) {
                    ball.reverseYSpeed();
                }

                if (brickManager.checkBrickCollision(ball)) {
                 ball.reverseYSpeed();
                 score += 10;
                }

                ball.draw(gc);
            
                if (ball.isOutOfBound()) {
                    gameStarted = false;
                    brickManager.resetBricks();
                    score = 0;
                }
            }
            if(isBlasterActive){
                if(brickManager.checkBrickCollisionblaster(blaster)){
                    score+=10;
                    blaster.reset(GameSettings.HEIGHT-170);
                }


                blaster.move(); // Déplacez simplement le blaster vers le haut
                if (blaster.isOutOfBound()) {
                    blaster.reset(GameSettings.HEIGHT-170); // Réinitialiser le blaster si hors des limites
                }
                blaster.draw(gc);
                this.timeline.setCycleCount(1);
                this.timeline.play();
            }
        } 
        else {
            gc.setStroke(Color.YELLOW);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.strokeText("Click to Restart", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
            ball.reset();
        }
    }
}
