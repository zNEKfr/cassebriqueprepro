package org.openjfx.View;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ImageViewBlaster extends ImageView {
    private Image[] frames = new Image[24];
    private int currentFrame = 0;

    public ImageViewBlaster(String basePath) {
        for (int i = 0; i < frames.length; i++) {
            if(i<9){
                frames[i] = new Image(getClass().getResource(basePath+"frame_00"+(i+1)+".png").toExternalForm(),200,200,true,true); 
                
            }
            if(i<100&&i>9){
                frames[i] = new Image(getClass().getResource(basePath+"frame_0"+(i+1)+".png").toExternalForm(),200,200,true,true);   
            }   
        }
        setImage(frames[currentFrame]);

       
    }


    public void update() {
        currentFrame = (currentFrame + 1) % frames.length; // Cycle à travers les frames
        setImage(frames[currentFrame]);
    }

    public void resetAnimation() {
        currentFrame = 0; // Réinitialise l'animation à la première frame
        setImage(frames[currentFrame]);
    }

    public void setPositionx(double x) {
        setX(x);
    }

    public void setPositiony(double y) {
        setY(y);
    }
}
