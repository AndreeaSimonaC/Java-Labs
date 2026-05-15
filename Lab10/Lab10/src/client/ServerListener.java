package client;

import java.io.BufferedReader;

public class ServerListener extends Thread {

    // stream pentru citirea mesajelor de la server
    private BufferedReader in;

    // constructor
    public ServerListener(BufferedReader in) {
        this.in = in;
    }

    @Override
    public void run() {
        try {

            String response;
            // asculta permanent mesajele de la server
            while ((response = in.readLine()) != null) {
                // afiseaza mesajul primit
                System.out.println(response);
            }
        } catch (Exception e) {
            // mesaj daca serverul se inchide
            System.out.println("Disconnected from server.");
        }
    }
}