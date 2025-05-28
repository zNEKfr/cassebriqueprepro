package org.openjfx;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Controller.BrickManager;
import org.openjfx.Model.Blaster;
import org.openjfx.Model.Racket;
import org.openjfx.Model.Brick.Brick;
import org.openjfx.Model.Brick.StandardBrick;

import static org.junit.jupiter.api.Assertions.*;

class BlasterTest {
    private Blaster blaster;
    private Racket racket;
    private BrickManager brickManager;
    private GraphicsContext gc;

    @BeforeEach
    void setUp() {
        // Initialisation des objets nécessaires
        blaster = new Blaster("/Images/BlasterAnimation/"); // Chemin fictif pour les tests
        racket = new Racket();
        brickManager = new BrickManager();
        gc = new Canvas(800, 600).getGraphicsContext2D();

        // Configuration de la raquette
        racket.setXPos(400);
        
        racket.setWidth(100);
        racket.setHeight(20);
    }

    @Test
    void testBlasterInitialState() {
        assertFalse(blaster.getblasterbonus(), "Le blaster devrait être inactif au départ.");
    }

    @Test
    void testActivateBlaster() {
        blaster.resetToRacketPosition(racket);
        blaster.activerblaster();

        assertTrue(blaster.getblasterbonus(), "Le blaster devrait être actif après activation.");
        assertEquals(400 - 20 / 2, blaster.getPositionx(), 0.1, "Le blaster devrait être centré sur la raquette.");
        assertEquals(GameSettings.HEIGHT - racket.getHeight() - 50, blaster.getPositiony(), 0.1, "Le blaster devrait être juste au-dessus de la raquette.");
    }

    @Test
    void testDeactivateBlaster() {
        blaster.activerblaster();
        blaster.desactiverblaster();

        assertFalse(blaster.getblasterbonus(), "Le blaster devrait être inactif après désactivation.");
    }

    @Test
    void testMoveBlaster() {
        blaster.setPositionx(400.0);
        blaster.setPositiony(300.0);
        blaster.move();

        assertEquals(400.0, blaster.getPositionx(), 0.1, "Le blaster ne devrait pas bouger horizontalement.");
        assertEquals(293.0, blaster.getPositiony(), 0.1, "Le blaster devrait monter de 7 pixels.");
    }

    @Test
    void testBlasterOutOfBound() {
        blaster.setPositiony(-60.0);
        assertTrue(blaster.isOutOfBound(), "Le blaster devrait être considéré hors des limites.");
    }

    @Test
    void testBlasterCollisionWithBrick() {
        // Ajouter une brique directement dans le BrickManager
        Brick brick = new StandardBrick(400, 200, 50, 20, 1);
        brickManager.resetBricks(1); // Supposons que cette méthode ajoute les briques au BrickManager
        brickManager.bricks.add(brick);

        blaster.setPositionx(400);
        blaster.setPositiony(200);
        blaster.activerblaster();
        blaster.update(brickManager, racket);

        assertTrue(brick.isDestroyed(), "La brique devrait être détruite après la collision avec le blaster.");
        assertFalse(blaster.getblasterbonus(), "Le blaster devrait être désactivé après une collision.");
    }

    @Test
    void testBlasterResetAfterCollision() {
        blaster.resetToRacketPosition(racket);
        blaster.setPositiony(-60.0);
        blaster.update(brickManager, racket);

        assertEquals(400 - 20 / 2, blaster.getPositionx(), 0.1, "Le blaster devrait revenir au centre de la raquette.");
        assertEquals(GameSettings.HEIGHT - racket.getHeight() - 50, blaster.getPositiony(), 0.1, "Le blaster devrait revenir au-dessus de la raquette.");
        assertFalse(blaster.getblasterbonus(), "Le blaster devrait être désactivé après réinitialisation.");
    }

    @Test
    void testDrawBlaster() {
        blaster.setPositionx(100.0);
        blaster.setPositiony(200.0);

        assertDoesNotThrow(() -> blaster.draw(gc), "Le dessin du blaster ne devrait pas lever d'exception.");
    }
}
