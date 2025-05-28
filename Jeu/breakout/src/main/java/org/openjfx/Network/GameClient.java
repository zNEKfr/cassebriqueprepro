package org.openjfx.Network;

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
    private static String clientId;


    /**
     * Initialise le client et établit une connexion avec le serveur.
     */
    public static void startClient() {
        try {
            // Établir une connexion avec le serveur
            socket = new Socket(SERVER_ADDRESS, PORT);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            System.out.println("Connecté au serveur : " + SERVER_ADDRESS + ":" + PORT);

            // Thread pour écouter les messages du serveur
            new Thread(GameClient::listenToServer, "Thread Serveur").start();
        } catch (IOException e) {
            System.err.println("Erreur lors de la connexion au serveur : " + e.getMessage());
        }
    }

    /**
     * Écoute les messages envoyés par le serveur.
     */
    private static void listenToServer() {
        try {
            String message;
            while ((message = in.readLine()) != null) {
                if (message.startsWith("SET_ID")) {
                    clientId = message.split(" ")[1]; // Récupérer l'ID attribué par le serveur
                    System.out.println("ID du client attribué : " + clientId);
                } else {
                    System.out.println("Message reçu : " + message);
                    // Traitez les autres messages ici
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écoute des messages du serveur : " + e.getMessage());
        }
    }
    
    public static String getClientId() {
        return clientId;
    }
    

    /**
     * Envoie un message au serveur.
     *
     * @param message Le message à envoyer.
     */
    public static void sendMessage(String message) {
        if (out != null) {
            String prefixedMessage = clientId + " " + message;
            out.println(prefixedMessage);
            out.flush();
        } else {
            System.err.println("Erreur : Le client n'est pas connecté.");
        }
    }
    

    public static void sendBallPosition(double x, double y) {
        
        String message = "BALL_POSITION " + x + " " + y;
        System.out.println(message);
        sendMessage(message);
    }
    public static void sendRacketPosition(double x, double y) {
        
        String message = "RACKET_POSITION " + x + " " + y;
        System.out.println(message);
        sendMessage(message);
    }

    /**
     * Ferme la connexion avec le serveur.
     */
    public static void closeConnection() {
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
            System.out.println("Connexion fermée.");
        } catch (IOException e) {
            System.err.println("Erreur lors de la fermeture de la connexion : " + e.getMessage());
        }
    }

    /**
     * Vérifie si le client est connecté au serveur.
     *
     * @return true si connecté, sinon false.
     */
    public static boolean isConnected() {
        return socket != null && socket.isConnected() && !socket.isClosed();
    }

    /**
     * Point d'entrée pour tester la classe avec Gradle.
     */
}
