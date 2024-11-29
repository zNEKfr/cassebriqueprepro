package org.openjfx;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Audio {

    private static final ExecutorService soundExecutor = Executors.newCachedThreadPool();

    public static void playSound(String resourcePath) {
        soundExecutor.submit(() -> {
            try {
                // Charger le fichier audio à partir des ressources
                URL soundURL = Audio.class.getResource(resourcePath);
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundURL);
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);

                // Jouer le son
                clip.start();

                // Fermer le clip automatiquement après la lecture complète
                clip.addLineListener(event -> {
                    if (event.getType() == javax.sound.sampled.LineEvent.Type.STOP) {
                        clip.close();
                    }
                });
            } catch (Exception e) {
                System.err.println("Erreur lors de la lecture du son : " + e.getMessage());
            }
        });
    }
}