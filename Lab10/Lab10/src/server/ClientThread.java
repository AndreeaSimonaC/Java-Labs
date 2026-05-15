package server;

import java.io.*;
import java.net.*;
import java.util.List;

public class ClientThread implements Runnable {

    // socketul clientului conectat
    private Socket socket;

    // referinta catre server
    private GameServer server;

    // jocul quiz
    private QuizGame quizGame;

    // stream pentru citirea mesajelor
    private BufferedReader in;

    // stream pentru trimiterea mesajelor
    private PrintWriter out;

    // obiectul playerului curent
    private Player player;

    // constructor
    public ClientThread(Socket socket,
                        GameServer server,
                        QuizGame quizGame) {

        this.socket = socket;
        this.server = server;
        this.quizGame = quizGame;

        try {

            // initializare input/output
            in = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            out = new PrintWriter(
                    socket.getOutputStream(), true);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // trimite mesaj clientului
    public void sendMessage(String msg) {
        out.println(msg);
    }

    @Override
    public void run() {

        try {

            // cere numele jucatorului
            out.println("Enter your name:");

            String playerName = in.readLine();

            // creeaza playerul
            player = new Player(playerName);

            out.println("Welcome " + playerName);

            // lista intrebarilor
            List<Question> questions =
                    quizGame.getQuestions();

            // parcurge toate intrebarile
            for (Question q : questions) {

                // trimite intrebarea
                out.println("QUESTION:" +
                        q.getQuestionText());

                // incepe cronometrarea
                long startTime =
                        System.currentTimeMillis();

                // timp limita 10 secunde
                socket.setSoTimeout(10000);

                String answer;

                try {

                    // citeste raspunsul
                    answer = in.readLine();

                } catch (SocketTimeoutException e) {

                    // mesaj daca timpul expira
                    out.println("Time expired!");

                    continue;
                }

                // opreste cronometrarea
                long endTime =
                        System.currentTimeMillis();

                // calculeaza timpul raspunsului
                long responseTime =
                        endTime - startTime;

                // salveaza timpul total
                player.addResponseTime(responseTime);

                // verifica raspunsul
                if (q.isCorrect(answer)) {

                    player.addPoint();

                    out.println("Correct!");

                } else {

                    out.println("Wrong!");
                }

                // afiseaza scorul curent
                out.println("Current score: "
                        + player.getScore());
            }

            // finalul jocului
            out.println("GAME OVER");

            out.println("Final score: "
                    + player.getScore());

            out.println("Total response time: "
                    + player.getTotalResponseTime());

            // opreste serverul daca numele este stop
            if ("stop".equalsIgnoreCase(
                    player.getName())) {

                server.stop();
            }

            // inchide conexiunea
            socket.close();

            // elimina clientul din lista
            GameServer.removeClient(this);

        } catch (IOException e) {

            // mesaj daca clientul se deconecteaza
            System.out.println("Client disconnected.");
        }
    }
}