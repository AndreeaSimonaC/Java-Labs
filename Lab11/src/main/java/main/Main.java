package main;

import entity.Game;
import entity.Player;
import entity.Question;
import entity.Result;

import repository.GameRepository;
import repository.PlayerRepository;
import repository.QuestionRepository;
import repository.ResultRepository;

import util.AuditLogger;
import util.HibernateUtil;
import util.QueryLogger;

import java.util.List;

//clasa principala pentru testarea aplicatiei
public class Main {

    public static void main(String[] args) {

        //repository pentru playeri
        PlayerRepository playerRepository =
                new PlayerRepository();

        //repository pentru intrebari
        QuestionRepository questionRepository =
                new QuestionRepository();

        //repository pentru jocuri
        GameRepository gameRepository =
                new GameRepository();

        //repository pentru rezultate
        ResultRepository resultRepository =
                new ResultRepository();

        //creare playeri
        Player player1 =
                new Player("Andreea", 10);

        Player player2 =
                new Player("Maria", 8);

        //salvare playeri
        playerRepository.save(player1);
        playerRepository.save(player2);

        //audit insert
        AuditLogger.log("INSERT", "Player");

        //creare intrebare
        Question question =
                new Question(
                        "Capital of France?",
                        "Paris",
                        "London",
                        "Berlin",
                        "Madrid",
                        "Paris"
                );

        //salvare intrebare
        questionRepository.save(question);

        //audit insert
        AuditLogger.log("INSERT", "Question");

        //creare joc
        Game game = new Game();

        //adaugare playeri in joc
        game.getPlayers().add(player1);
        game.getPlayers().add(player2);

        //salvare joc
        gameRepository.save(game);

        //audit insert
        AuditLogger.log("INSERT", "Game");

        //creare rezultate
        Result result1 =
                new Result(
                        player1,
                        game,
                        10,
                        5000,
                        true
                );

        Result result2 =
                new Result(
                        player2,
                        game,
                        8,
                        7000,
                        false
                );

        //salvare rezultate
        resultRepository.save(result1);
        resultRepository.save(result2);

        //audit insert
        AuditLogger.log("INSERT", "Result");

        //masurare timp query
        long start =
                System.currentTimeMillis();

        //query JPQL
        List<Player> players =
                playerRepository
                        .findPlayersWithScoreGreaterThan(5);

        long end =
                System.currentTimeMillis();

        //log query
        QueryLogger.log(
                "SELECT p FROM Player p WHERE p.score > 5",
                end - start
        );

        //afisare rezultate query
        System.out.println("\nPlayers with score > 5:");

        for (Player player : players) {

            System.out.println(player);
        }

        //update transactional
        playerRepository.increaseScore(player1.getId());

        //audit update
        AuditLogger.log("UPDATE", "Player");

        //inchidere hibernate
        HibernateUtil.shutdown();
    }
}