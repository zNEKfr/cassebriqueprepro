package org.openjfx;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Controller.BrickManager;
import org.openjfx.Model.Ball;
import org.openjfx.Model.Brick.Brick;

class BrickManagerUtilTest {

    private BrickManager brickManager;

    @BeforeEach
    void setUp() {
        brickManager = BrickManager.getInstance();
    }

    @Test
    void testResetBricks() {
        brickManager.resetBricks(1);
        List<Brick> bricks = brickManager.getInstance().bricks;
        assertNotNull(bricks);
        assertFalse(bricks.isEmpty());
    }

    @Test
    void testCheckBrickCollision() {
        Ball ball = new Ball();
        ball.setXPos(50);
        ball.setYPos(50);

        brickManager.resetBricks(1);
        int collisionCode = brickManager.checkBrickCollision(ball);

        assertTrue(collisionCode >= 0 && collisionCode <= 6);
    }

    @Test
    void testAreAllBricksDestroyed() {
        brickManager.resetBricks(1);
        brickManager.bricks.forEach(brick -> brick.setHealth(0));

        assertTrue(brickManager.areAllBricksDestroyed());
    }

    @Test
    void testTemporaryScoreBonus() {
        brickManager.setTemporaryScoreBonus(50);
        assertEquals(50, brickManager.getTemporaryScoreBonus());
    }
}
