package org.openjfx.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class GameClient {
    private final String serverAddress = "127.0.0.1"; // Adresse du serveur
    private final int port = 12345;
    private PrintWriter out;
    private volatile double racketPosition = 0; // Position locale de la raquette

    public void startClient() {
        try (Socket socket = new Socket(serverAddress, port);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            out = new PrintWriter(socket.getOutputStream(), true);

            // Thread pour écouter les messages du serveur
            new Thread(() -> listenForMessages(in)).start();

            // Thread pour envoyer la position de la raquette à 30 FPS
            new Thread(() -> {
                try {
                    while (true) {
                        sendMessage("MOVE_RACKET " + racketPosition);
                        Thread.sleep(33); // 30 FPS
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void listenForMessages(BufferedReader in) {
        try {
            String message;
            while ((message = in.readLine()) != null) {
                if (message.startsWith("MOVE_RACKET")) {
                    double newPosition = Double.parseDouble(message.split(" ")[1]);
                    updateRacketPosition(newPosition); // Met à jour la raquette localement
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setRacketPosition(double x) {
        racketPosition = x; // Mise à jour locale
    }

    private void updateRacketPosition(double x) {
        System.out.println("Position de la raquette mise à jour : " + x);
        // Exemple : Mettre à jour l'état de jeu local
        // gameState.getRacket().setXPos(x);
    }

    public void sendMessage(String message) {
        if (out != null) {
            out.println(message);
        }
    }

    public static void main(String[] args) {
        new GameClient().startClient();
    }
}
