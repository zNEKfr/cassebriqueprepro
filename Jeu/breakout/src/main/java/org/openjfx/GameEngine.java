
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

    /*public void setBlasterpositiony(int y ){
        blaster.setPositiony(y);
    }
   

    

    public boolean getblasterbonus(){
        return isBlasterActive;
    }
    public void setblasterbonus(boolean a){
        this.isBlasterActive=a;
    }
    public void activerblaster(){
        this.isBlasterActive=true;
        Timeline blasterTimeline = new Timeline(new KeyFrame(Duration.seconds(blaster.getTemps()), e -> desactiverblaster()));
        blasterTimeline.setCycleCount(1);  // Ne se répète pas
        blasterTimeline.play();
    }
    public void desactiverblaster(){
        this.isBlasterActive=false;
    }*/

    public void startGame() {
        gameStarted = true;
        
    }
    public void run() {

        
        
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, GameSettings.WIDTH, GameSettings.HEIGHT);
        racket.draw(gc);
        brickManager.drawBricks(gc);
        brickManager.moveBonuses();
        
        if (gameStarted) {
           
            gc.setFill(Color.WHITE);
            gc.setFont(Font.font(25));
            gc.fillText("Score: " + score, GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
            if(!blaster.getblasterbonus()){
                ball.move();
                ball.checkWallCollision();
                 // Dessiner les briques et les bonus.
                
                
                

        // Vérifier la collision de la balle avec la raquette.
        if (ball.checkRacketCollision(racket)) {
            
        }

                if (brickManager.checkBrickCollision(ball)) {
                 ball.reverseYSpeed();
                 score += 10;
                }

        // Vérifier les collisions des bonus avec la raquette.
        for (Bonus bonus : brickManager.getBonuses()) {
            if (bonus.checkRacketCollision(racket)) {
                System.out.println("Bonus attrapé !");
                
                brickManager.getBonuses().remove(bonus);
                break;
            }
        }
       
        
        
        else {
            gc.setStroke(Color.YELLOW);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.strokeText("Click to Start", GameSettings.WIDTH / 2, GameSettings.HEIGHT / 2);
            ball.reset();
            blaster.reset(GameSettings.HEIGHT-170);
            blaster.desactiverblaster();
            }
        
    }
}
           

   