package Homework.service;
import Homework.bases.Movie;
import Homework.dao.MovieDAO;
import Homework.dao.GenreDAO;
import org.springframework.stereotype.Service;
import java.sql.SQLException;
import java.util.List;

/**
 * Service layer for Movie operations.
 * Handles business logic and delegates database operations to DAO classes.
 * link between controller and dao
 */
@Service
public class MovieService {
    //service uses DAO for accessing database
    private final MovieDAO movieDAO = new MovieDAO();
    private final GenreDAO genreDAO = new GenreDAO();

    /**
     * Retrieves all movies from the database.
     */
    public List<Movie> getAllMovies() throws SQLException {
        return movieDAO.findAll();
    }

    /**
     * Creates a new movie.
     */
    public int createMovie(Movie movie) throws SQLException {
        int genreId = genreDAO.create(movie.getGenre().getName());
        return movieDAO.create(movie.getTitle(), movie.getDuration(), movie.getScore(), genreId);
    }

    /**
     * Updates an entire movie (PUT).
     */
    public void updateMovie(int id, Movie movie) throws SQLException {
        int genreId = genreDAO.create(movie.getGenre().getName());
        movieDAO.update(id, movie.getTitle(), movie.getDuration(), movie.getScore(), genreId);
    }

    /**
     * Updates only the score of a movie (PATCH).
     */
    public void updateScore(int id, double score) throws SQLException {
        movieDAO.updateScore(id, score);
    }

    /**
     * Deletes a movie by ID.
     */
    public void deleteMovie(int id) throws SQLException {
        movieDAO.delete(id);
    }
}