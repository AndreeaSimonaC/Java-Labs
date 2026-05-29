package client;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

//thread separat care asculta mesajele venite de la server
public class ReadThread extends Thread {

    //flux pentru citirea mesajelor primite
    private BufferedReader in;
    //constructor care primeste socketul clientului
    public ReadThread(Socket socket) throws IOException {
        //initializarea fluxului de intrare
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    }
    //@Override indica suprascrierea metodei run din Thread
    @Override
    public void run() {
        try {
            //variabila pentru mesajele primite de la server
            String response;
            //citeste continuu mesajele primite
            while ((response = in.readLine()) != null) {
                //afiseaza mesajul primit
                System.out.println(response);
            }
        } catch (IOException e) {
            //mesaj afisat daca serverul se deconecteaza
            System.out.println("Disconnected from server.");
        }
    }
}