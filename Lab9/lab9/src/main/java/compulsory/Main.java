package compulsory;


public class Main {

    public static void main(String[] args) {

GameController game =
        new GameController(
                5,
                5,
                5
        );

        game.startGame();
    }
}