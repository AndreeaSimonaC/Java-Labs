package Homework;
import Homework.dao.ActorDAO;
import Homework.dao.GenreDAO;
import Homework.dao.MovieDAO;

/**
 * Entry point of the application.
 *
 * This class demonstrates the usage of DAO classes to:
 * <ul>
 *     <li>Create a genre</li>
 *     <li>Create an actor</li>
 *     <li>Create a movie</li>
 *     <li>Associate the actor with the movie</li>
 *     <li>Generate an HTML report based on database data</li>
 * </ul>
 */
public class Main {

    /**
     * Main method that runs the application workflow.
     *
     * @param args command-line arguments (not used)
     * @throws Exception if any database or IO error occurs
     */
    public static void main(String[] args) throws Exception {

        // Initialize DAO objects
        GenreDAO genreDAO = new GenreDAO();
        ActorDAO actorDAO = new ActorDAO();
        MovieDAO movieDAO = new MovieDAO();

        // Create sample data
        int genreId = genreDAO.create("Action");
        int actorId = actorDAO.create("Keanu Reeves");

        int movieId = movieDAO.create("John Wick", 101, 8.2, genreId);

        // Link actor to movie
        movieDAO.addActor(movieId, actorId);

        // Generate HTML report
        new ReportGen().generate();

        System.out.println("DONE");
    }
}