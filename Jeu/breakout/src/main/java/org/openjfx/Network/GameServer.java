package org.openjfx.Network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class GameServer {
    private final int port = 54321; // Port d'écoute du serveur
    private final List<ClientHandler> clients = new ArrayList<>(); // Liste des clients connectés

    public void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur lancé sur le port " + port);

            while (true) {
                // Attendre une connexion client
                Socket clientSocket = serverSocket.accept();
                System.out.println("Nouveau client connecté : " + clientSocket.getInetAddress());

                // Gérer la connexion client dans un thread séparé
                ClientHandler handler = new ClientHandler(clientSocket, this);
                clients.add(handler);
                new Thread(handler).start();
            }
        } catch (IOException e) {
            System.err.println("Erreur lors du démarrage du serveur : " + e.getMessage());
        }
    }

    /**
     * Diffuse un message à tous les clients connectés.
     */
    public void broadcast(String message) {
        System.out.println("Diffusion du message : " + message);
        for (ClientHandler client : clients) {
            client.sendMessage(message);
        }
    }

    /**
     * Supprime un client de la liste des clients connectés.
     */
    public void removeClient(ClientHandler client) {
        clients.remove(client);
        System.out.println("Client déconnecté : " + client.getClientAddress());
    }

    /**
     * Gère la communication avec un client.
     */
    static class ClientHandler implements Runnable {
        private final Socket clientSocket;
        private final GameServer server;
        private PrintWriter out;
        private final String clientId;
    
        public ClientHandler(Socket clientSocket, GameServer server) {
            this.clientSocket = clientSocket;
            this.server = server;
            this.clientId = generateClientId();
        }
    
        private String generateClientId() {
            return "CLIENT-" + System.currentTimeMillis(); // Exemple : ID basé sur un timestamp
        }
    
        public String getClientId() {
            return clientId;
        }
    
        @Override
        public void run() {
            try (
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            ) {
                out = new PrintWriter(clientSocket.getOutputStream(), true);
    
                // Envoyer l'identifiant au client
                out.println("SET_ID " + clientId);
                System.out.println("Client connecté avec l'ID : " + clientId);
    
                String message;
                while ((message = in.readLine()) != null) {
                    System.out.println("Message reçu du client " + clientId + " (" + getClientAddress() + ") : " + message);
    
                    if (message.startsWith("BRICK_HIT")) {
                        handleBrickHitMessage(message);
                    } else if (message.startsWith("BALL_POSITION")) {
                        handleBallPositionMessage(message);
                    } else if (message.startsWith("RACKET_POSITION")) {
                        handleRacketPositionMessage(message);
                    }
                }
            } catch (IOException e) {
                System.err.println("Erreur lors de la communication avec le client " + clientId + " : " + e.getMessage());
            } finally {
                try {
                    clientSocket.close();
                    server.removeClient(this); // Supprimer le client de la liste
                } catch (IOException e) {
                    System.err.println("Erreur lors de la fermeture du socket : " + e.getMessage());
                }
            }
        }
    
        /**
         * Gère un message de collision de brique.
         *
         * @param message Le message reçu du client.
         */
        private void handleBrickHitMessage(String message) {
            System.out.println("Diffusion d'un événement de collision de brique : " + message);
            server.broadcast(clientId + " " + message); // Diffuser le message avec l'ID du client
        }
    
        /**
         * Gère un message de position de balle.
         *
         * @param message Le message reçu du client.
         */
        private void handleBallPositionMessage(String message) {
            System.out.println("Diffusion de la position de la balle : " + message);
            server.broadcast(clientId + " " + message); // Diffuser le message avec l'ID du client
        }
    
        /**
         * Gère un message de position de raquette.
         *
         * @param message Le message reçu du client.
         */
        private void handleRacketPositionMessage(String message) {
            System.out.println("Diffusion de la position de la raquette : " + message);
            server.broadcast(clientId + " " + message); // Diffuser le message avec l'ID du client
        }
    
        /**
         * Envoie un message au client.
         */
        public void sendMessage(String message) {
            if (out != null) {
                out.println(message);
            }
        }
    
        /**
         * Retourne l'adresse du client.
         */
        public String getClientAddress() {
            return clientSocket.getInetAddress().toString();
        }
    }
    

    public static void main(String[] args) {
        new GameServer().startServer();
    }
}
