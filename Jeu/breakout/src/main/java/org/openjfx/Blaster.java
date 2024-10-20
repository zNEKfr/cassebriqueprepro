package org.openjfx;
import javafx.scene.canvas.GraphicsContext;


public class Blaster {
    private ImageViewBlaster imageViewBlaster;
    private double ySpeed;
    private double xPos = GameSettings.WIDTH / 2;

    public Blaster(String SourcePaths) {
        imageViewBlaster = new ImageViewBlaster(SourcePaths);
        this.ySpeed = 7; // Définir une vitesse de mouvement vers le haut
    }

    public void move() {
        imageViewBlaster.setY(imageViewBlaster.getY() - ySpeed); // Déplacer le blaster vers le haut
        imageViewBlaster.update(); // Mettre à jour l'image affichée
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
}