package server;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

//clasa care gestioneaza logica jocului
public class QuizGame {
    //map cu toti jucatorii conectati
    private Map<String, Player> players;
    //manager pentru citirea intrebarilor
    private QuestionManager questionManager;
    //lista cu toate intrebarile jocului
    private List<Question> questions;
    //indexul intrebarii curente
    private int currentQuestionIndex;
    //intrebarea curenta
    private Question currentQuestion;
    //momentul inceperii intrebarii
    private long questionStartTime;
    //limita de timp pentru raspuns
    private static final int TIME_LIMIT_SECONDS = 10;
    //multime cu jucatorii care au raspuns deja
    private Set<String> answeredPlayers;

    //constructor
    public QuizGame() {
        //initializarea colectiei de jucatori
        players = new ConcurrentHashMap<>();
        //initializarea managerului de intrebari
        questionManager = new QuestionManager("questions.txt");
        //incarcarea tuturor intrebarilor
        questions = questionManager.getQuestions();
        //initializarea indexului
        currentQuestionIndex = 0;
        //initializarea multimii de raspunsuri
        answeredPlayers = new HashSet<>();
    }
    //adauga un jucator nou
    public synchronized void addPlayer(String name) {
        //verifica daca jucatorul exista deja
        if (!players.containsKey(name)) {
            //adauga jucatorul in map
            players.put(name, new Player(name));
            //afiseaza mesaj in consola serverului
            System.out.println(name + " joined the game.");
        }
    }
    //returneaza urmatoarea intrebare
    public synchronized String getNextQuestion() {
        //verifica daca nu mai exista intrebari
        if (currentQuestionIndex >= questions.size()) {
            //returneaza rezultatele finale
            return getFinalResults();
        }
        //obtine intrebarea curenta
        currentQuestion = questions.get(currentQuestionIndex);
        //trece la urmatorul index
        currentQuestionIndex++;
        //reseteaza lista jucatorilor care au raspuns
        answeredPlayers.clear();
        //salveaza timpul inceperii intrebarii
        questionStartTime = System.currentTimeMillis();
        //string builder pentru construirea mesajului
        StringBuilder sb = new StringBuilder();

        //afiseaza numarul intrebarii
        sb.append("\nQUESTION ").append(currentQuestionIndex).append(" :\n");
        //afiseaza textul intrebarii
        sb.append(currentQuestion.getText()).append("\n");

        //parcurge toate variantele de raspuns
        for (Map.Entry<String, String> entry : currentQuestion.getOptions().entrySet()) {
            //adauga fiecare varianta
            sb.append(entry.getKey()).append(") ").append(entry.getValue()).append("\n");
        }
        //afiseaza timpul disponibil
        sb.append("You have ").append(TIME_LIMIT_SECONDS).append(" seconds.\n");
        //returneaza mesajul complet
        return sb.toString();
    }
    //verifica raspunsul unui jucator
    public synchronized String submitAnswer( String playerName, String answer) {
        //obtine jucatorul
        Player player = players.get(playerName);
        //verifica daca jucatorul exista
        if (player == null) { return "Player not found."; }
        //verifica daca jucatorul a raspuns deja
        if (answeredPlayers.contains(playerName)) { return "You already answered."; }
        //calculeaza timpul de raspuns
        long responseTime =System.currentTimeMillis() - questionStartTime;
        //verifica daca timpul a expirat
        if (responseTime > TIME_LIMIT_SECONDS * 1000L) {  return "Too late! Time expired."; }
        //adauga jucatorul in lista celor care au raspuns
        answeredPlayers.add(playerName);
        //adauga timpul de raspuns
        player.addResponseTime(responseTime);
        //verifica daca raspunsul este corect
        if (answer.equalsIgnoreCase(currentQuestion.getCorrectAnswer())) {
            //adauga punct
            player.addPoint();
            return "Correct answer!";
        }
        //mesaj pentru raspuns gresit
        return "Wrong answer!";
    }
    //verifica daca mai exista intrebari
    public synchronized boolean hasMoreQuestions() { return currentQuestionIndex < questions.size(); }
    //genereaza clasamentul curent
    public synchronized String getScoreboard() {
        //creeaza lista pentru clasament
        List<Player> ranking = new ArrayList<>(players.values());
        //sorteaza dupa scor si timp
        ranking.sort(Comparator.comparingInt(Player::getScore).reversed().thenComparingLong(Player::getTotalResponseTime));
        //string builder pentru afisare
        StringBuilder sb = new StringBuilder();
        //titlul clasamentului
        sb.append("\n SCOREBOARD \n");
        //adauga fiecare jucator in clasament
        for (Player player : ranking) { sb.append(player).append("\n"); }
        //returneaza clasamentul
        return sb.toString();
    }
    //determina castigatorul
    public synchronized String getWinner() {
        //creeaza lista pentru clasament
        List<Player> ranking = new ArrayList<>(players.values());
        //sorteaza dupa scor si timp
        ranking.sort(Comparator.comparingInt(Player::getScore).reversed().thenComparingLong(Player::getTotalResponseTime));
        //verifica daca exista jucatori
        if (ranking.isEmpty()) {  return "No players.";}
        //obtine primul jucator din clasament
        Player winner = ranking.get(0);
        //returneaza castigatorul
        return "Winner: " + winner.getName() + " with score "  + winner.getScore();
    }

    //returneaza rezultatele finale
    public synchronized String getFinalResults() { return "\n GAME OVER \n" + getScoreboard() + "\n" + getWinner();  }
}