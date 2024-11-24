package org.openjfx;

public class CollisionUtils {
    
    // Vérifie si deux rectangles (objets) se chevauchent
    public static boolean isColliding(double x1, double y1, double width1, double height1, 
                                      double x2, double y2, double width2, double height2) {
        return (x1 < x2 + width2 && x1 + width1 > x2 &&
        y1 < y2 + height2 && y1 + height1 > y2);
    }

    public static boolean isCollidingFlanc(double x1, double y1, double width1, double height1, 
                                           double x2, double y2, double width2, double height2){
        return(x1 + width1 - 1 > x2 && x1 < x2 + width2 && y1 > y2 && y1 < y2 + height2)||(x1 - width1 - 1 < x2 + width2 && x1 > x2 && y1 > y2 && y1 < y2 + height2);
    }
}
