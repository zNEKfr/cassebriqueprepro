package org.openjfx.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.CopyOnWriteArrayList;

public class GameServer {
    private final int port = 12345;
    private final CopyOnWriteArrayList<ClientHandler> clients = new CopyOnWriteArrayList<>();
    private volatile double racketPosition = 0; // Position partagée de la raquette

    public void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur lancé sur le port " + port);

            // Thread pour accepter les connexions clients
            new Thread(() -> {
                while (true) {
                    try {
                        Socket clientSocket = serverSocket.accept();
                        System.out.println("Nouveau client connecté : " + clientSocket.getInetAddress());
                        ClientHandler handler = new ClientHandler(clientSocket, this);
                        clients.add(handler);
                        new Thread(handler).start();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }).start();

            // Thread pour diffuser les messages à 30 FPS
            new Thread(() -> {
                try {
                    while (true) {
                        broadcast("MOVE_RACKET " + racketPosition);
                        Thread.sleep(33); // 30 FPS (33 ms par cycle)
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void broadcast(String message) {
        for (ClientHandler client : clients) {
            client.sendMessage(message);
        }
    }

    public void updateRacketPosition(double newPosition) {
        racketPosition = newPosition; // Met à jour la position globale de la raquette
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
                    if (message.startsWith("MOVE_RACKET")) {
                        double newPosition = Double.parseDouble(message.split(" ")[1]);
                        server.updateRacketPosition(newPosition); // Met à jour la position
                    }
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
    }

    public static void main(String[] args) {
        new GameServer().startServer();
    }
}
