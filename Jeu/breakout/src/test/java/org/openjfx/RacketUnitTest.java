package org.openjfx;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openjfx.Model.Racket;

import static org.junit.jupiter.api.Assertions.*;

class RacketUnitTest {

    private Racket racket;

    @BeforeEach
    void setUp() {
        racket = new Racket();
    }

    @Test
    void testSetXPosWithinBounds() {
        racket.setXPos(50);
        assertEquals(50, racket.getXPos());
    }

    @Test
    void testSetXPosExceedingBounds() {
        racket.setXPos(-10);
        assertEquals(racket.getWidth() / 2, racket.getXPos());

        racket.setXPos(GameSettings.WIDTH + 10);
        assertEquals(GameSettings.WIDTH - racket.getWidth() / 2, racket.getXPos());
    }

    @Test
    void testReset() {
        racket.reset();
        assertEquals(GameSettings.WIDTH / 2, racket.getXPos());
        assertEquals(80, racket.getWidth());
        assertEquals(10, racket.getHeight());
    }

    @Test
    void testSetWidthAndHeight() {
        racket.setWidth(100);
        racket.setHeight(20);
        assertEquals(100, racket.getWidth());
        assertEquals(20, racket.getHeight());
    }
}

