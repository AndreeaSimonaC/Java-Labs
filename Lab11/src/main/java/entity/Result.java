package entity;
import jakarta.persistence.*;

//marcheaza clasa ca entitate JPA
@Entity
//numele tabelului din baza de date cu fields: id, player, game, score, totalResponseTime si winner
@Table(name = "results")
public class Result {
    //cheie primara
    @Id
    //id generat automat
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //relatie many-to-one cu Player
    @ManyToOne
    //coloana pentru player_id
    @JoinColumn(name = "player_id")
    private Player player;
    //relatie many-to-one cu Game
    @ManyToOne
    //coloana pentru game_id
    @JoinColumn(name = "game_id")
    private Game game;
    //scorul obtinut
    private int score;
    //timpul total de raspuns
    private long totalResponseTime;
    //indica daca jucatorul a castigat
    private boolean winner;
    //constructor gol pentru JPA
    public Result() {}

    //constructor cu parametri
    public Result(Player player, Game game, int score, long totalResponseTime, boolean winner) {
        this.player = player;
        this.game = game;
        this.score = score;
        this.totalResponseTime = totalResponseTime;
        this.winner = winner;
    }

    //getteri si setteri
    public Long getId() {
        return id;
    }
    public Player getPlayer() {
        return player;
    }
    public void setPlayer(Player player) {
        this.player = player;
    }
    public Game getGame() {
        return game;
    }
    public void setGame(Game game) {
        this.game = game;
    }
    public int getScore() {
        return score;
    }
    public void setScore(int score) {
        this.score = score;
    }
    public long getTotalResponseTime() {
        return totalResponseTime;
    }
    public void setTotalResponseTime(long totalResponseTime) {
        this.totalResponseTime = totalResponseTime;
    }
    public boolean isWinner() {
        return winner;
    }
    public void setWinner(boolean winner) {
        this.winner = winner;
    }

    @Override
    public String toString() { return "Result{" + "id=" + id +  ", player=" + player.getName() +  ", score=" + score + ", totalResponseTime=" + totalResponseTime + ", winner=" + winner + '}'; }
}