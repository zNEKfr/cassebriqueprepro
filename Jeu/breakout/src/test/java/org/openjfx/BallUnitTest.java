package org.openjfx;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Model.Ball;

import static org.junit.jupiter.api.Assertions.*;

class BallUnitTest {

    private Ball ball;

    @BeforeEach
    void setUp() {
        ball = new Ball();
    }

    @Test
    void testReset() {
        ball.reset();
        assertEquals(GameSettings.HEIGHT / 2, ball.getXPos());
        assertEquals(GameSettings.HEIGHT / 2, ball.getYPos());
        assertTrue(ball.getXSpeed() == GameSettings.INITIAL_X_SPEED || ball.getXSpeed() == -GameSettings.INITIAL_X_SPEED);
        assertEquals(GameSettings.INITIAL_Y_SPEED, ball.getYSpeed());
    }

    @Test
    void testMove() {
        ball.setXSpeed(5);
        ball.setYSpeed(-3);
        double initialX = ball.getXPos();
        double initialY = ball.getYPos();

        ball.move();

        assertEquals(initialX + 5, ball.getXPos());
        assertEquals(initialY - 3, ball.getYPos());
    }

    @Test
    void testReverseXSpeed() {
        ball.setXSpeed(5);
        ball.reverseXSpeed();
        assertEquals(-5, ball.getXSpeed());
    }

    @Test
    void testReverseYSpeed() {
        ball.setYSpeed(-3);
        ball.reverseYSpeed();
        assertEquals(3, ball.getYSpeed());
    }

    @Test
    void testIsOutOfBound() {
        ball.setYPos(GameSettings.HEIGHT + 1);
        assertTrue(ball.isOutOfBound());

        ball.setYPos(GameSettings.HEIGHT - 1);
        assertFalse(ball.isOutOfBound());
    }
}