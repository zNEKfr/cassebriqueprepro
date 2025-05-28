package org.openjfx.Model.Brick;

import org.openjfx.Model.Bonus;

import javafx.scene.paint.Color;

/**
 * Classe représentant une brique de type bonus dans le jeu de casse-brique.
 * Une fois détruite, cette brique génère un bonus.
 */
public class BonusBrick extends Brick {

    /**
     * Constructeur de la classe BonusBrick.
     *
     * @param x      Position X de la brique.
     * @param y      Position Y de la brique.
     * @param width  Largeur de la brique.
     * @param height Hauteur de la brique.
     */
    public BonusBrick(double x, double y, int width, int height) {
        super(x, y, width, height, 1);
    }

    /**
     * Met à jour les couleurs associées à la brique bonus.
     * La couleur est définie sur vert pour indiquer un bonus.
     */
    @Override
    protected void updateColor() {
        colordark = Color.GREEN; // Couleur pour le mode sombre
        colornodark = Color.GREEN; // Couleur pour le mode clair
    }

    /**
     * Méthode appelée lorsqu'une brique est touchée.
     * La santé de la brique passe immédiatement à 0.
     */
    @Override
    public void onHit() {
        health = 0;
    }

    /**
     * Génère un bonus une fois la brique détruite.
     *
     * @return Un objet de type Bonus si la brique est détruite, sinon null.
     */
    public Bonus generateBonus() {
        if (isDestroyed()) {
            return new Bonus(x + width / 2, y + height); // Position centrale de la brique
        }
        return null;
    }
}