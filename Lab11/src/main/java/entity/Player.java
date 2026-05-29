package entity;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

//marcheaza clasa ca entitate JPA
@Entity
//numele tabelului din baza de date cu fields id, name, score
@Table(name = "players")

public class Player {
    //cheie primara
    @Id
    //id generat automat
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //coloana pentru nume
    @Column(nullable = false, unique = true)
    private String name;

    //scorul jucatorului
    private int score;

    //relatie many-to-many cu Game
    @ManyToMany(mappedBy = "players")
    private Set<Game> games = new HashSet<>();

    //constructor gol pentru JPA
    public Player() {}

    //constructor cu parametri
    public Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    //getteri si setteri
    public Long getId() {return id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public int getScore() {return score;}
    public void setScore(int score) {this.score = score;}
    public Set<Game> getGames() {return games;}
    public void setGames(Set<Game> games) {this.games = games;}

    @Override
    public String toString() {return "Player{" + "id=" + id + ", name='" + name + '\'' + ", score=" + score + '}';}
}