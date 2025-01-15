package org.openjfx.network;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * Classe utilitaire pour gérer la communication avec le serveur.
 */
public class NetworkManager {
    private static PrintWriter serverOut; // Flux de sortie pour envoyer des messages
    private static Socket serverSocket; // Socket pour la connexion au serveur

    /**
     * Configure le flux de sortie pour le serveur.
     * Utilisé lorsqu'un flux est déjà établi (ex. dans GameClient).
     *
     * @param out Le flux de sortie vers le serveur.
     */
    public static void setServerOut(PrintWriter out) {
        serverOut = out;
        System.out.println("Flux de sortie configuré pour le serveur.");
    }

    /**
     * Établit une connexion complète avec le serveur.
     * Alternative à setServerOut si le socket doit aussi être configuré.
     *
     * @param host L'adresse IP ou le nom de domaine du serveur.
     * @param port Le port du serveur.
     * @throws IOException En cas d'échec de connexion.
     */
    public static void connectToServer(String host, int port) throws IOException {
        try {
            serverSocket = new Socket(host, port);
            serverOut = new PrintWriter(serverSocket.getOutputStream(), true);
            System.out.println("Connecté au serveur : " + host + ":" + port);
        } catch (IOException e) {
            System.err.println("Erreur lors de la connexion au serveur : " + e.getMessage());
            throw e;
        }
    }

    /**
     * Envoie un message au serveur via le flux de sortie.
     *
     * @param message Le message à envoyer.
     */
    public static void sendMessageToServer(String message) {
        System.out.println("koko");
        System.out.println(serverOut==null);
        if (serverOut != null) {
            try {
                System.out.println("Envoi du message au serveur : " + message);
                serverOut.println(message);
                serverOut.flush();
            } catch (Exception e) {
                System.err.println("Erreur lors de l'envoi du message : " + e.getMessage());
            }
        } else {
            System.err.println("Erreur : Le flux de sortie vers le serveur n'est pas configuré !");
        }
    }

    /**
     * Ferme la connexion avec le serveur.
     */
    public static void closeConnection() {
        try {
            if (serverOut != null) {
                serverOut.close();
            }
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
            System.out.println("Connexion fermée avec le serveur.");
        } catch (IOException e) {
            System.err.println("Erreur lors de la fermeture de la connexion : " + e.getMessage());
        }
    }

    /**
     * Vérifie si la connexion au serveur est active.
     *
     * @return true si connecté, false sinon.
     */
    public static boolean isConnected() {
        return serverSocket != null && serverSocket.isConnected() && !serverSocket.isClosed();
    }
}
