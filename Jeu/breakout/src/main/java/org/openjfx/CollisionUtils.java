package org.openjfx;

public class CollisionUtils {
    
    // Vérifie si deux rectangles (objets) se chevauchent
    public static boolean isCircleCollidingWithRectangle(double circleX, double circleY, double radius,
                                                     double rectX, double rectY, double rectWidth, double rectHeight) {
    // Trouver le point le plus proche du centre du cercle dans le rectangle
    double closestX = Math.max(rectX, Math.min(circleX, rectX + rectWidth));
    double closestY = Math.max(rectY, Math.min(circleY, rectY + rectHeight));

    // Calculer la distance entre le centre du cercle et ce point
    double distanceX = circleX - closestX;
    double distanceY = circleY - closestY;

    // Vérifier si la distance est inférieure ou égale au rayon
    return (distanceX * distanceX + distanceY * distanceY) <= (radius * radius);
}





public static boolean isCircleCollidingWithFlanc(double circleX, double circleY, double radius,
                                                 double rectX, double rectY, double rectWidth, double rectHeight) {
    // Vérifier les conditions pour les flancs gauche et droit uniquement
    boolean collidesWithLeft = Math.abs(circleX - rectX) <= radius
            && circleY >= rectY && circleY <= rectY + rectHeight;
    boolean collidesWithRight = Math.abs(circleX - (rectX + rectWidth)) <= radius
            && circleY >= rectY && circleY <= rectY + rectHeight;
if(collidesWithRight)System.out.println("droite");
if(collidesWithLeft)System.out.println("gauche");
    return collidesWithLeft || collidesWithRight;
}







public static boolean isCollidingCorner(double cx, double cy, double radius,
                                        double cornerX, double cornerY) {
    // Calculer la distance entre le centre de la balle et le coin
    double distance = Math.sqrt(Math.pow(cx - cornerX, 2) + Math.pow(cy - cornerY, 2));

    // Collision si la distance est inférieure ou égale au rayon
    return distance <= radius;
}
}
