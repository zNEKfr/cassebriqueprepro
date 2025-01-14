package org.openjfx.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GameServer {
    private final int port = 12345; // Port d'écoute
    private final ExecutorService pool = Executors.newFixedThreadPool(10);
    private final CopyOnWriteArrayList<ClientHandler> clients = new CopyOnWriteArrayList<>();
    private volatile String gameState = ""; // État global du jeu

    public void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur lancé sur le port " + port);

            // Thread pour gérer les connexions des clients
            new Thread(() -> {
                while (true) {
                    try {
                        Socket clientSocket = serverSocket.accept();
                        System.out.println("Nouveau client connecté : " + clientSocket.getInetAddress());
                        ClientHandler handler = new ClientHandler(clientSocket, this);
                        clients.add(handler);
                        pool.execute(handler);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }).start();

            // Thread pour diffuser l'état du jeu à 30 Hz
            new Thread(() -> {
                try {
                    while (true) {
                        broadcast("GAME_STATE " + gameState);
                        Thread.sleep(33); // 30 mises à jour par seconde
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void updateGameState(String newState) {
        gameState = newState;
    }

    public void broadcast(String message) {
        for (ClientHandler client : clients) {
            client.sendMessage(message);
        }
    }

    static class ClientHandler implements Runnable {
        private final Socket socket;
        private final GameServer server;
        private PrintWriter out;

        public ClientHandler(Socket socket, GameServer server) {
            this.socket = socket;
            this.server = server;
        }

        @Override
        public void run() {
            try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                out = new PrintWriter(socket.getOutputStream(), true);
                String message;
                while ((message = in.readLine()) != null) {
                    System.out.println("Message reçu : " + message);

                    // Mettre à jour l'état global du jeu en fonction des actions des clients
                    server.updateGameState(message);
                }
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        public void sendMessage(String message) {
            if (out != null) {
                out.println(message);
            }
        }
    }

    public static void main(String[] args) {
        new GameServer().startServer();
    }
}
