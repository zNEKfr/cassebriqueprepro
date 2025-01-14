package org.openjfx.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class GameClient {
    private final String serverAddress = "127.0.0.1"; // Adresse IP du serveur
    private final int port = 12345;
    private PrintWriter out;

    public void startClient() {
        try (Socket socket = new Socket(serverAddress, port);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            out = new PrintWriter(socket.getOutputStream(), true);

            // Thread pour écouter les messages du serveur
            new Thread(() -> listenForMessages(in)).start();

            // Thread pour envoyer les actions du joueur à 30 Hz
            new Thread(() -> {
                try {
                    while (true) {
                        // Simuler une action (exemple : envoyer la position de la raquette)
                        sendMessage("PLAYER_STATE " + getPlayerState());
                        Thread.sleep(33); // 30 envois par seconde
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
                System.out.println("Message reçu du serveur : " + message);
                // Appliquer les mises à jour du jeu
                updateGameFromServer(message);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void updateGameFromServer(String message) {
        // Exemple : Mettre à jour l'état local du jeu en fonction des messages
        if (message.startsWith("GAME_STATE")) {
            String gameState = message.substring("GAME_STATE ".length());
            System.out.println("Mise à jour de l'état du jeu : " + gameState);
        }
    }

    public void sendMessage(String message) {
        if (out != null) {
            out.println(message);
        }
    }

    private String getPlayerState() {
        // Exemple : Retourne la position actuelle de la raquette
        return "RACKET_X 150";
    }

    public static void main(String[] args) {
        new GameClient().startClient();
    }
}
