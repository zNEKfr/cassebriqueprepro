package org.openjfx.Model.Brick;

import javafx.scene.paint.Color;

/**
 * Classe représentant une brique standard dans le jeu de casse-brique.
 * Cette brique a plusieurs niveaux de santé, et sa couleur change en fonction de son état.
 */
public class StandardBrick extends Brick {

    /**
     * Constructeur de la classe StandardBrick.
     *
     * @param x      Position X de la brique.
     * @param y      Position Y de la brique.
     * @param width  Largeur de la brique.
     * @param height Hauteur de la brique.
     * @param health Points de vie initiaux de la brique.
     */
    public StandardBrick(double x, double y, int width, int height, int health) {
        super(x, y, width, height, health);
    }

    /**
     * Met à jour les couleurs de la brique en fonction de son état de santé.
     * Les couleurs diffèrent entre les modes sombre et clair.
     */
    @Override
    protected void updateColor() {
        colordark = switch (health) {
            case 3 -> Color.RED;       // Santé maximale
            case 2 -> Color.ORANGE;    // Santé moyenne
            case 1 -> Color.YELLOW;    // Santé minimale
            default -> Color.TRANSPARENT; // Détruite
        };
        colornodark = switch (health) {
            case 3 -> Color.BLACK;     // Santé maximale (mode clair)
            case 2 -> Color.PURPLE;    // Santé moyenne (mode clair)
            case 1 -> Color.DARKBLUE;  // Santé minimale (mode clair)
            default -> Color.TRANSPARENT; // Détruite
        };
    }

    /**
     * Méthode appelée lorsqu'une brique est touchée par une balle.
     * Réduit la santé de la brique d'une unité si elle n'est pas déjà détruite
     * et met à jour sa couleur.
     */
    @Override
    public void onHit() {
        if (health > 0) {
            health--;
            updateColor();
        }
    }
}