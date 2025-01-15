package org.openjfx.network;

import java.io.PrintWriter;

/**
 * Classe utilitaire pour gérer la communication avec le serveur.
 */
public class NetworkManager {
    private static PrintWriter serverOut; // Flux de sortie vers le serveur

    /**
     * Configure le flux de sortie vers le serveur.
     *
     * @param out Le flux de sortie vers le serveur.
     */
    public static void setServerOut(PrintWriter out) {
        serverOut = out;
    }

    /**
     * Envoie un message au serveur.
     *
     * @param message Le message à envoyer.
     */
    public static void sendMessageToServer(String message) {
        if (serverOut != null) {
            System.out.println(message);
            serverOut.println(message);
            serverOut.flush();
        } else {
            System.err.println("Erreur : Flux de sortie vers le serveur non configuré !");
        }
    }
}
