package org.openjfx.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class GameClient {
    private static final String SERVER_ADDRESS = "127.0.0.1";
    private static final int PORT = 54321;
    private static PrintWriter out;
    private static BufferedReader in;
    private static Socket socket;

    /**
     * Initialise le client et établit une connexion avec le serveur.
     */
    public static void startClient() {
        try {
            socket = new Socket(SERVER_ADDRESS, PORT);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            System.out.println("Connecté au serveur !");
            // Thread pour écouter les messages du serveur
            new Thread(GameClient::listenToServer, "Thread Serveur").start();
        } catch (IOException e) {
            System.err.println("Erreur lors de la connexion au serveur : " + e.getMessage());
        }
    }

    /**
     * Écoute les messages du serveur.
     */
    private static void listenToServer() {
        try {
            String message;
            while ((message = in.readLine()) != null) {
                System.out.println("Message reçu du serveur : " + message);
                // Traitez les messages ici
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écoute des messages du serveur : " + e.getMessage());
        }
    }

    /**
     * Envoie un message au serveur.
     * 
     * @param message Le message à envoyer.
     */
    public static void sendMessage(String message) {
        if (out != null) {
            out.println(message);
        } else {
            System.err.println("Impossible d'envoyer le message, le client n'est pas connecté.");
        }
    }

    /**
     * Ferme la connexion avec le serveur.
     */
    public static void closeConnection() {
        try {
            if (socket != null) {
                socket.close();
            }
            System.out.println("Connexion fermée.");
        } catch (IOException e) {
            System.err.println("Erreur lors de la fermeture de la connexion : " + e.getMessage());
        }
    }

    /**
     * Point d'entrée pour tester la classe avec Gradle.
     */
    public static void main(String[] args) {
        System.out.println("Lancement du client réseau...");
        startClient();

        // Exemple d'envoi d'un message au serveur
        sendMessage("HELLO_SERVER");
    }
}
