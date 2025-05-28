package org.openjfx.Model;

import org.openjfx.Controller.BrickManager;
import org.openjfx.GameSettings;
import org.openjfx.Model.Brick.Brick;
import org.openjfx.View.ImageViewBlaster;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.canvas.GraphicsContext;
import javafx.util.Duration;

/**
 * La classe Blaster représente un projectile rectangulaire utilisé pour détruire des briques
 * dans un jeu de casse-briques. Le blaster se déplace verticalement, est visible pendant une
 * durée limitée (5 secondes) ou jusqu'à ce qu'il touche une brique ou sorte de l'écran.
 */
public class Blaster {
    private ImageViewBlaster imageViewBlaster;
    private double ySpeed;
    private boolean isBlasterActive = false;
    private Timeline blasterTimeline;

    /**
     * Constructeur de la classe Blaster.
     * Initialise l'animation, la vitesse de déplacement et la durée de vie du blaster.
     *
     * @param sourcePath Chemin vers les images nécessaires pour animer le blaster.
     */
    public Blaster(String sourcePath) {
        imageViewBlaster = new ImageViewBlaster(sourcePath);
        this.ySpeed = 7; // Vitesse verticale du blaster
        blasterTimeline = new Timeline(new KeyFrame(Duration.seconds(5), e -> desactiverblaster()));
        blasterTimeline.setCycleCount(1); // Ne se répète pas
    }

    /**
     * Retourne l'état d'activation du blaster.
     *
     * @return true si le blaster est actif, sinon false.
     */
    public boolean getblasterbonus() {
        return isBlasterActive;
    }

    /**
     * Active le blaster si celui-ci est actuellement inactif.
     * Initialise le Timeline pour désactiver le blaster après 5 secondes.
     */
    public void activerblaster() {
        if (!isBlasterActive) {
            onblasterbonus();
            blasterTimeline.play();
        }
    }

    /**
     * Désactive le blaster.
     * Arrête le Timeline et réinitialise l'état.
     */
    public void desactiverblaster() {
        offblasterbonus();
        blasterTimeline.stop();
    }

    /**
     * Définit le blaster comme actif.
     */
    public void onblasterbonus() {
        this.isBlasterActive = true;
    }

    /**
     * Définit le blaster comme inactif.
     */
    public void offblasterbonus() {
        this.isBlasterActive = false;
    }

    /**
     * Déplace le blaster vers le haut de l'écran.
     * Met à jour son animation pour afficher les frames successives.
     */
    public void move() {
        imageViewBlaster.setY(imageViewBlaster.getY() - ySpeed);
        imageViewBlaster.update();
    }

    /**
     * Dessine le blaster sur le contexte graphique spécifié.
     *
     * @param gc Le contexte graphique sur lequel dessiner le blaster.
     */
    public void draw(GraphicsContext gc) {
        gc.drawImage(imageViewBlaster.getImage(), imageViewBlaster.getX(), imageViewBlaster.getY());
    }

    /**
     * Réinitialise la position du blaster au-dessus de la raquette, centré horizontalement.
     *
     * @param racket La raquette utilisée pour positionner le blaster.
     */
    public void resetToRacketPosition(Racket racket) {
        setPositionx(racket.getXPos() - 30 / 2);
        setPositiony(GameSettings.HEIGHT - racket.getHeight() - 50);
    }

    /**
     * Vérifie si le blaster est sorti des limites de l'écran (par le haut).
     *
     * @return true si le blaster est hors de l'écran, sinon false.
     */
    public boolean isOutOfBound() {
        return imageViewBlaster.getY() < -50;
    }

    /**
     * Définit la position verticale (Y) du blaster.
     *
     * @param y La nouvelle position verticale du blaster.
     */
    public void setPositiony(double y) {
        imageViewBlaster.setPositiony(y);
    }

    /**
     * Définit la position horizontale (X) du blaster.
     *
     * @param x La nouvelle position horizontale du blaster.
     */
    public void setPositionx(double x) {
        imageViewBlaster.setPositionx(x);
    }

    /**
     * Retourne la position horizontale (X) actuelle du blaster.
     *
     * @return La coordonnée X du blaster.
     */
    public double getPositionx() {
        return imageViewBlaster.getX();
    }

    /**
     * Retourne la position verticale (Y) actuelle du blaster.
     *
     * @return La coordonnée Y du blaster.
     */
    public double getPositiony() {
        return imageViewBlaster.getY();
    }

    /**
     * Met à jour l'état du blaster :
     * - Le déplace vers le haut.
     * - Vérifie les collisions avec les briques via BrickManager.
     * - Réinitialise sa position si une collision est détectée ou s'il sort de l'écran.
     *
     * @param brickManager Le gestionnaire des briques pour détecter les collisions.
     * @param racket       La raquette utilisée pour repositionner le blaster.
     */
    public void update(BrickManager brickManager, Racket racket) {
        if (isBlasterActive) {
            move();

            // Vérifier les collisions avec les briques
            Brick collidedBrick = brickManager.checkBlasterCollision(this);
            if (collidedBrick != null) {
                collidedBrick.onHit();
                resetToRacketPosition(racket);
                return;
            }

            // Vérifier si le blaster sort de l'écran
            if (isOutOfBound()) {
                resetToRacketPosition(racket);
            }
        }
    }
}
