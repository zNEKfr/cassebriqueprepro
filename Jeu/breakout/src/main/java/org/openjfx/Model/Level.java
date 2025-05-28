package org.openjfx.Model;
public class Level {
    // Matrices représentant les niveaux
    private static final int[][] LEVEL_1 = {
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {3, 2, 2, 2, 2, 2, 2, 3, 2, 2, 0, 1},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
    };

    private static final int[][] LEVEL_2 = {
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {3, 3, 0, 0, 3, 3, 3, 0, 0, 3, 3, 0},
        {3, 3, 0, 0, 3, 3, 3, 0, 0, 3, 3, 0},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}
    };

    private static final int[][] LEVEL_3 = {
        {0, 0, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0},
        {0, 0, 3, 3, 3, 3, 3, 3, 0, 0, 0, 0},
        {0, 0, 3, 3, 3, 3, 3, 3, 0, 0, 0, 0},
        {0, 0, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0}
    };

    private static final int[][] LEVEL_4 = {
        {2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3},
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
    };

    private static final int[][] LEVEL_5 = {
        {2, 0, 2, 0, 2, 0, 2, 0, 2, 0, 2, 0},
        {1, 3, 1, 3, 1, 3, 1, 3, 1, 3, 1, 3},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}
    };

    private static final int[][] LEVEL_6 = {
        {2, 0, 1, 0, 2, 0, 1, 0, 2, 0, 1, 0},
        {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3},
        {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
        {2, 2, 2, 0, 0, 0, 0, 0, 0, 2, 2, 2}
    };

    private static final int[][] LEVEL_7 = {
        {0, 2, 0, 1, 0, 3, 0, 3, 0, 1, 0, 2},
        {3, 0, 3, 0, 1, 0, 2, 0, 1, 0, 3, 0},
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
        {2, 0, 0, 2, 2, 2, 2, 0, 0, 2, 0, 0}
    };

    private static final int[][] LEVEL_8 = {
        {3, 3, 3, 2, 0, 0, 2, 3, 3, 3, 3, 3},
        {3, 3, 3, 3, 0, 0, 3, 3, 3, 3, 3, 3},
        {3, 3, 3, 2, 0, 0, 2, 3, 3, 3, 3, 3},
        {2, 2, 2, 2, 0, 0, 2, 2, 2, 2, 2, 2}
    };

    private static final int[][] LEVEL_9 = {
        {2, 2, 2, 0, 2, 2, 2, 0, 2, 2, 2, 0},
        {1, 1, 1, 3, 1, 1, 1, 3, 1, 1, 1, 3},
        {3, 3, 3, 1, 3, 3, 3, 1, 3, 3, 3, 1},
        {0, 0, 0, 2, 0, 0, 0, 2, 0, 0, 0, 2}
    };

    private static final int[][] LEVEL_10 = {
        {2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2},
        {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
        {3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3},
        {2, 1, 3, 2, 1, 3, 2, 1, 3, 2, 1, 3}
    };

    public static int[][] getLevel(int levelNumber) {
        switch (levelNumber) {
            case 1 -> {
                return LEVEL_1;
            }
            case 2 -> {
                return LEVEL_2;
            }
            case 3 -> {
                return LEVEL_3;
            }
            case 4 -> {
                return LEVEL_4;
            }
            case 5 -> {
                return LEVEL_5;
            }
            case 6 -> {
                return LEVEL_6;
            }
            case 7 -> {
                return LEVEL_7;
            }
            case 8 -> {
                return LEVEL_8;
            }
            case 9 -> {
                return LEVEL_9;
            }
            case 10 -> {
                return LEVEL_10;
            }
            default -> throw new IllegalArgumentException("Niveau non défini : " + levelNumber);
        }
    }
}

