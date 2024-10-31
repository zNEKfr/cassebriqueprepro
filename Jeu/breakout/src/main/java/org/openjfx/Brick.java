package org.openjfx;

public class Brick {
    private int hitsRemaining = 3; // Chaque brique nécessite 3 coups pour être détruite
    private boolean destroyed = false;

    // Constructeur
    public Brick() {
        this.hitsRemaining = 3;  // Initialise chaque brique avec 3 coups nécessaires pour être détruite
    }

    // Méthode pour vérifier si la brique est détruite
    public boolean isDestroyed() {
        return destroyed;
    }

    // Méthode appelée lors d'une collision avec la balle
    public void hit() {
        if (hitsRemaining > 0) {
            hitsRemaining--;  // Diminue le nombre de coups restants
            if (hitsRemaining == 0) {
                destroyed = true;  // Marque la brique comme détruite après 3 coups
            }
        }
    }
}
