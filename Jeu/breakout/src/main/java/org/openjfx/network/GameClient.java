package org.openjfx.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class GameClient {
    private final String serverAddress = "127.0.0.1"; // Adresse IP du serveur (localhost pour tests)
    private final int port = 12345; // Port du serveur
    private PrintWriter out;

    public void startClient() {
        try (Socket socket = new Socket(serverAddress, port);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            out = new PrintWriter(socket.getOutputStream(), true);

            // Thread pour écouter les messages du serveur
            new Thread(() -> listenForMessages(in)).start();

            // Simuler des messages (peut être remplacé par les interactions de jeu)
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
            String input;
            while ((input = userInput.readLine()) != null) {
                sendMessage(input);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void listenForMessages(BufferedReader in) {
        try {
            String message;
            while ((message = in.readLine()) != null) {
                System.out.println("Message du serveur : " + message);
                // Traiter les messages pour mettre à jour l'état du jeu
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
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
