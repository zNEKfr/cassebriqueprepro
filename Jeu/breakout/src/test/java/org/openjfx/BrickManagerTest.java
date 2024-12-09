package org.openjfx;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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
        brickManager.bricks.forEach(brick -> brick.setDestroyed(true));

        assertTrue(brickManager.areAllBricksDestroyed());
    }

    @Test
    void testTemporaryScoreBonus() {
        brickManager.setTemporaryScoreBonus(50);
        assertEquals(50, brickManager.getTemporaryScoreBonus());
    }
}
