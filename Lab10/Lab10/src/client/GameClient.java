package client;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

//clasa principala a clientului
public class GameClient {

    //adresa serverului
    private static final String SERVER_ADDRESS = "127.0.0.1";
    //portul pe care ruleaza serverul
    private static final int PORT = 8100;
    //metoda principala
    public static void main(String[] args) {
        //try-with-resources pentru inchiderea automata a resurselor
        try (
                //crearea conexiunii cu serverul
                Socket socket = new Socket(SERVER_ADDRESS, PORT);
                //citirea comenzilor de la tastatura
                BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));
                //flux pentru trimiterea mesajelor catre server
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {
            //mesaj afisat dupa conectare
            System.out.println("Connected to server.");
            //crearea threadului care asculta mesajele de la server
            ReadThread readThread = new ReadThread(socket);
            //pornirea threadului
            readThread.start();
            //variabila pentru comenzile introduse
            String command;
            //bucla infinita pentru citirea comenzilor
            while (true) {
                //citirea unei comenzi de la tastatura
                command = keyboard.readLine();
                //verificare daca utilizatorul vrea sa inchida clientul
                if (command.equalsIgnoreCase("exit")) {
                    //mesaj de deconectare
                    System.out.println("Disconnected.");
                    //iesire din bucla
                    break;
                }
                //trimiterea comenzii catre server
                out.println(command);
            }
        } catch (IOException e) {
            //mesaj afisat daca serverul nu poate fi accesat
            System.out.println("Cannot connect to server.");
            //afisarea erorii
            e.printStackTrace();
        }
    }
}