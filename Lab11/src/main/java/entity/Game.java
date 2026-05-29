package entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

//marcheaza clasa ca entitate JPA
@Entity
//numele tabelului din baza de date
@Table(name = "games")

public class Game {
    //cheie primara
    @Id
    //id generat automat
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //data si ora jocului
    private LocalDateTime createdAt;
    //relatie many-to-many cu Player
    @ManyToMany
    //tabela intermediara
    @JoinTable(name = "game_players", joinColumns = @JoinColumn(name = "game_id"), inverseJoinColumns = @JoinColumn(name = "player_id"))
    private Set<Player> players = new HashSet<>();

    //relatie one-to-many cu Result
    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL)
    private Set<Result> results = new HashSet<>();
    //constructor gol obligatoriu pentru JPA
    public Game() {
        //seteaza automat data jocului
        createdAt = LocalDateTime.now();
    }

    //getteri si setteri
    public Long getId() {return id;}
    public LocalDateTime getCreatedAt() {return createdAt;}
    public Set<Player> getPlayers() {return players;}
    public void setPlayers(Set<Player> players) {this.players = players;}
    public Set<Result> getResults() {return results;}
    public void setResults(Set<Result> results) {this.results = results;}

    @Override
    public String toString() {return "Game{" + "id=" + id + ", createdAt=" + createdAt + '}';}
}