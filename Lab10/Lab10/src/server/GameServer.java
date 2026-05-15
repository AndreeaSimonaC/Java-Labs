package server;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class GameServer {

    // portul serverului
    private static final int PORT = 1234;

    // socketul principal al serverului
    private ServerSocket serverSocket;

    // thread pool pentru gestionarea clientilor
    private ExecutorService threadPool;

    // lista tuturor clientilor conectati
    private static List<ClientThread> clients =
            Collections.synchronizedList(
                    new ArrayList<>());

    // obiectul jocului quiz
    private QuizGame quizGame;

    // constructor
    public GameServer() {

        // incarca intrebarile din fisier
        quizGame = new QuizGame("questions.txt");
    }

    // porneste serverul
    public void start() {

        try {

            // creeaza server socket
            serverSocket = new ServerSocket(PORT);

            // creeaza thread pool cu maxim 20 threaduri
            threadPool =
                    Executors.newFixedThreadPool(20);

            System.out.println(
                    "Server started on port " + PORT);

            // serverul asculta permanent conexiuni
            while (true) {

                // accepta client nou
                Socket socket =
                        serverSocket.accept();

                // creeaza thread pentru client
                ClientThread client =
                        new ClientThread(
                                socket,
                                this,
                                quizGame);

                // adauga clientul in lista
                clients.add(client);

                // executa threadul in pool
                threadPool.execute(client);
            }

        } catch (IOException e) {

            // mesaj la oprirea serverului
            System.out.println("Server stopped.");
        }
    }

    // opreste serverul
    public void stop() {

        try {

            // trimite mesaj tuturor clientilor
            for (ClientThread c : clients) {

                c.sendMessage("Server stopped");
            }

            // inchide thread poolul
            threadPool.shutdown();

            // inchide server socketul
            serverSocket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // trimite mesaj tuturor clientilor
    public void broadcast(String message) {

        synchronized (clients) {

            for (ClientThread client : clients) {

                client.sendMessage(message);
            }
        }
    }

    // elimina un client din lista
    public static void removeClient(
            ClientThread client) {

        clients.remove(client);
    }

    // metoda principala
    public static void main(String[] args) {

        GameServer server = new GameServer();

        server.start();
    }
}