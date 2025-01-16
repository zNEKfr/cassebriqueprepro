package org.openjfx.Controller;

import java.io.IOException;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Audio {

    // Un pool de threads pour exécuter les sons en arrière-plan
    private static final ExecutorService soundExecutor = Executors.newCachedThreadPool();

    // méthode pour jouer un son à partir d'un chemin spécifié dans les ressources.
    public static void playSound(String resourcePath) {
        // Soumettre une tâche au pool de threads pour éviter de bloquer le thread principal(main)
        soundExecutor.submit(() -> {
            try {
                // Charger le fichier audio à partir des ressources
                URL soundURL = Audio.class.getResource(resourcePath);
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundURL);
                // Initialiser un clip audio
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream); // Ouvrir le flux audio dans le clip

                // Jouer le son
                clip.start();

                // Fermer le clip automatiquement après la lecture complète
                clip.addLineListener(event -> {
                    if (event.getType() == javax.sound.sampled.LineEvent.Type.STOP) {
                        clip.close();
                    }
                });
            // Gérer les exceptions en cas d'erreur lors de la lecture du son
            } catch (IOException | LineUnavailableException | UnsupportedAudioFileException e) {
                System.err.println("Erreur lors de la lecture du son : " + e.getMessage());
            }
        });
    }
}