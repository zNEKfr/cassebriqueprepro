package org.openjfx.Model.Brick;

import javafx.scene.paint.Color;

/**
 * Classe représentant une brique indestructible dans le jeu de casse-brique.
 * Cette brique ne peut pas être détruite et conserve une couleur fixe.
 */
public class UnbreakableBrick extends Brick {

    /**
     * Constructeur de la classe UnbreakableBrick.
     *
     * @param x      Position X de la brique.
     * @param y      Position Y de la brique.
     * @param width  Largeur de la brique.
     * @param height Hauteur de la brique.
     */
    public UnbreakableBrick(double x, double y, int width, int height) {
        super(x, y, width, height, Integer.MAX_VALUE);
    }

    /**
     * Met à jour les couleurs de la brique indestructible.
     * Les couleurs sont fixes et ne changent pas.
     */
    @Override
    protected void updateColor() {
        colordark = Color.GRAY; // Couleur en mode sombre
        colornodark = Color.DARKGRAY; // Couleur en mode clair
    }

    /**
     * Méthode appelée lorsqu'une brique est touchée par une balle.
     * Cette méthode n'a aucun effet sur une brique indestructible.
     */
    @Override
    public void onHit() {
        // Aucun effet, la brique reste intacte.
    }
}