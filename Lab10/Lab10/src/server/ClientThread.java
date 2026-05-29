package server;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

//clasa care gestioneaza comunicarea cu un client
public class ClientThread implements Runnable {
    //socketul asociat clientului
    private Socket socket;
    //referinta catre server
    private GameServer server;
    //flux pentru citirea mesajelor de la client
    private BufferedReader in;
    //flux pentru trimiterea mesajelor catre client
    private PrintWriter out;
    //numele jucatorului
    private String playerName;
    //constructor
    public ClientThread(Socket socket, GameServer server) {
        //initializarea socketului
        this.socket = socket;
        //initializarea serverului
        this.server = server;
        try {
            //initializarea fluxului de intrare
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            //initializarea fluxului de iesire
            out = new PrintWriter(socket.getOutputStream(), true
            );
        } catch (IOException e) {
            //mesaj afisat daca apar probleme la fluxuri
            System.out.println("Error creating client streams.");
        }
    }
    //@Override indica suprascrierea metodei run
    @Override
    public void run() {
        try {
            //mesaj trimis clientului la conectare
            out.println("Connected to quiz server.");
            //variabila pentru cererile primite
            String request;
            //citirea continua a comenzilor primite
            while ((request = in.readLine()) != null) {
                //afisarea comenzii in consola serverului
                System.out.println("Received: " + request);
                //verificare pentru oprirea serverului
                if (request.equalsIgnoreCase("stop")) {
                    //mesaj trimis clientului
                    out.println("Server stopped");
                    //oprirea serverului
                    server.stop();
                    //iesire din bucla
                    break;
                }
                //apelarea metodei care interpreteaza comenzile
                handleCommand(request);
            }

        } catch (IOException e) {
            //mesaj afisat daca clientul se deconecteaza
            System.out.println("Client disconnected.");

        } finally {
            //eliminarea clientului din lista serverului
            server.removeClient(this);

            try {
                //inchiderea conexiunii
                socket.close();
            } catch (IOException e) { e.printStackTrace(); }
        }
    }
    //metoda care interpreteaza comenzile clientului
    private void handleCommand(String request) {
        //imparte comanda in doua parti
        String[] parts = request.split(" ", 2);
        //prima parte reprezinta comanda
        String command = parts[0];

        //selectarea comenzii
        switch (command.toUpperCase()) {
            //comanda pentru conectarea unui jucator
            case "JOIN":
                //verificare daca exista nume
                if (parts.length < 2) { out.println("Usage: JOIN <name>"); return; }
                //salvarea numelui jucatorului
                playerName = parts[1];
                //adaugarea jucatorului in joc
                server.getGame().addPlayer(playerName);
                //trimiterea mesajului catre toti clientii
                server.broadcast(playerName + " joined the game.");
                break;
            //comanda pentru pornirea jocului
            case "START":
                //thread separat pentru rularea jocului
                new Thread(() -> {
                    //cat timp mai exista intrebari
                    while (server.getGame().hasMoreQuestions()) {
                        //obtine urmatoarea intrebare
                        String question = server.getGame().getNextQuestion();
                        //trimite intrebarea tuturor clientilor
                        server.broadcast(question);
                        try {
                            //asteapta 5 secunde
                            Thread.sleep(5000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        //trimite clasamentul curent
                        server.broadcast(server.getGame().getScoreboard()
                        );
                    }
                    //trimite rezultatele finale
                    server.broadcast(server.getGame().getFinalResults());
                }).start();
                break;
            //comanda pentru trimiterea unui raspuns
            case "ANSWER":
                //verifica daca jucatorul s-a conectat
                if (playerName == null) { out.println("You must JOIN first."); return; }
                //verifica daca exista raspuns
                if (parts.length < 2) { out.println("Usage: ANSWER <option>"); return; }
                //salvarea raspunsului
                String answer = parts[1];
                //verificarea raspunsului
                String result = server.getGame().submitAnswer(playerName, answer);
                //trimiterea rezultatului catre client
                out.println(result);
                break;
            //comanda pentru afisarea scorurilor
            case "SCORES": out.println(server.getGame().getScoreboard()); break;
            //comanda pentru afisarea castigatorului
            case "WINNER": out.println(server.getGame().getWinner()); break;
            //caz implicit pentru comenzi necunoscute
            default: out.println("Server received the request: " + request);
        }
    }
    //metoda pentru trimiterea mesajelor catre client
    public void sendMessage(String message) {
        out.println(message);
    }
}