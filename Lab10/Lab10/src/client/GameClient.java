package client;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class GameClient {

        // adresa serverului
        private static final String SERVER_ADDRESS = "127.0.0.1";

        // portul folosit pentru conexiune
        private static final int PORT = 1234;

        public static void main(String[] args) {

                try (

                                // conectare la server
                                Socket socket = new Socket(SERVER_ADDRESS, PORT);

                                // citire mesaje de la server
                                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                                // trimitere mesaje catre server
                                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                                // citire input de la tastatura
                                Scanner scanner = new Scanner(System.in)
                ) {
                        // thread separat pentru ascultarea serverului
                        ServerListener listener = new ServerListener(in);
                        listener.start();
                        // bucla principala a clientului
                        while (true) {
                                // citeste comanda de la utilizator
                                String command = scanner.nextLine();
                                // trimite comanda la server
                                out.println(command);
                                // inchide clientul daca utilizatorul scrie exit
                                if (command.equalsIgnoreCase("exit")) {
                                        break;
                                }
                        }
                } catch (IOException e) {

                        // afiseaza eroarea de conexiune
                        e.printStackTrace();
                }
        }
}