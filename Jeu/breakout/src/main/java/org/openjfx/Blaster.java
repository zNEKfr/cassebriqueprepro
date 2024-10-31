package org.openjfx;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.GraphicsContext;
import javafx.util.Duration;


public class Blaster {
    private ImageViewBlaster imageViewBlaster;
    private double ySpeed;
    private double xPos = GameSettings.WIDTH / 2;
    private int temps=10;
    private boolean isBlasterActive=true;
    Timeline blasterTimeline = new Timeline(new KeyFrame(Duration.seconds(this.getTemps()), e -> desactiverblaster()));

    public boolean getblasterbonus(){
        return isBlasterActive;
    }
    public void onblasterbonus(){
        this.isBlasterActive=true;
    }
    public void offblasterbonus(){
        this.isBlasterActive=false;
    }
    
    public void activerblaster(){
        onblasterbonus();
        blasterTimeline.setCycleCount(1);  // Ne se répète pas
        blasterTimeline.play();
    }
    public void desactiverblaster(){
        this.isBlasterActive=false;
        blasterTimeline.pause();
        
    }

    public Blaster(String SourcePaths) {
        imageViewBlaster = new ImageViewBlaster(SourcePaths);
        this.ySpeed = 7; // vitesse du laser
    }

    public void move() {
        imageViewBlaster.setY(imageViewBlaster.getY() - ySpeed); // déplacement du blaster vers le haut
        imageViewBlaster.update(); // mise à jour de l'image
    }

    public void draw(GraphicsContext gc) {
        gc.drawImage(imageViewBlaster.getImage(), imageViewBlaster.getX(), imageViewBlaster.getY());
    }

    public void reset(int y) {
        imageViewBlaster.setY(y); // Réinitialiser la position si nécessaire
    }

    public boolean isOutOfBound() {
        return imageViewBlaster.getY()<-400; // Vérifier si le blaster est hors des limites de l'écran
    }

    public void setPositiony(double y) {
        imageViewBlaster.setPositiony(y); // Positionner le blaster
    }
    public void setPositionx(double x) {
        imageViewBlaster.setPositionx(x); // Positionner le blaster
    }
    public double getPositionx(){
        return imageViewBlaster.getX();
    }
    public double getPositiony(){
        return imageViewBlaster.getY();
    }

    public int getTemps(){
        return this.temps;
    } 

    

   

   
}