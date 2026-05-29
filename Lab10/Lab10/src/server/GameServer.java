package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

//clasa principala a serverului
public class GameServer {
    //portul pe care ruleaza serverul
    private static final int PORT = 8100;
    //socketul serverului
    private ServerSocket serverSocket;
    //thread pool pentru gestionarea clientilor
    private ExecutorService threadPool;
    //variabila care controleaza rularea serverului
    private boolean running;
    //obiectul care gestioneaza logica jocului
    private QuizGame game;
    //multimea clientilor conectati
    private Set<ClientThread> clients;
    //constructor
    public GameServer() throws IOException {
        //crearea serverului pe portul specificat
        serverSocket = new ServerSocket(PORT);
        //crearea unui thread pool cu maxim 20 threaduri
        threadPool = Executors.newFixedThreadPool(20);
        //serverul porneste in stare activa
        running = true;
        //initializarea jocului
        game = new QuizGame();
        //initializarea colectiei de clienti
        clients = ConcurrentHashMap.newKeySet();
    }
    //metoda principala care porneste serverul
    public void start() {
        //mesaj afisat la pornirea serverului
        System.out.println("Server started on port " + PORT);
        //serverul accepta conexiuni cat timp ruleaza
        while (running) {
            try {
                //asteapta conectarea unui client
                Socket socket = serverSocket.accept();
                //creeaza un thread pentru client
                ClientThread client = new ClientThread(socket, this);
                //adauga clientul in lista
                clients.add(client);
                //executa threadul in thread pool
                threadPool.execute(client);
            } catch (IOException e) {
                //iese din bucla daca serverul este oprit
                if (!running) { break; }
                //mesaj pentru eroare la conectare
                System.out.println("Error accepting client.");
            }
        }
        //inchiderea serverului
        shutdown();
    }
    //trimite un mesaj tuturor clientilor conectati
    public void broadcast(String message) {
        //parcurge toti clientii
        for (ClientThread client : clients) {
            //trimite mesajul fiecarui client
            client.sendMessage(message);
        }
    }
    //elimina un client deconectat
    public void removeClient(ClientThread client) {
        clients.remove(client);
    }
    //returneaza obiectul jocului
    public QuizGame getGame() {
        return game;
    }
    //opreste serverul
    public void stop() {
        //schimba starea serverului
        running = false;
        //trimite mesaj tuturor clientilor
        broadcast("Server stopped.");
        try {
            //inchide server socketul
            serverSocket.close();
        } catch (IOException e) {
            //afiseaza eroarea
            e.printStackTrace();
        }
    }
    //inchide thread pool-ul
    private void shutdown() {
        //opreste acceptarea de taskuri noi
        threadPool.shutdown();
        try {
            //asteapta terminarea threadurilor
            if (!threadPool.awaitTermination( 5, TimeUnit.SECONDS)) {
                //forteaza inchiderea threadurilor
                threadPool.shutdownNow();
            }

        } catch (InterruptedException e) {
            //forteaza inchiderea daca apare eroare
            threadPool.shutdownNow();
        }
        //mesaj afisat la inchiderea serverului
        System.out.println("Server shutdown complete.");
    }
    //metoda principala
    public static void main(String[] args) {
        try {
            //creeaza serverul
            GameServer server = new GameServer();
            //porneste serverul
            server.start();
        } catch (IOException e) {
            //mesaj daca serverul nu poate fi pornit
            System.out.println("Could not start server.");
            //afisarea erorii
            e.printStackTrace();
        }
    }
}