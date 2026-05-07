package Homework.dao;
import Homework.Database;
import java.sql.*;

/**
 * Data Access Object (DAO) for managing Movie entities.
 * Provides methods to insert movies and associate actors with movies.
 */
public class MovieDAO {

    /**
     * Inserts a new movie into the database.
     *
     * @param title    the title of the movie
     * @param duration the duration of the movie (in minutes)
     * @param score    the rating score of the movie
     * @param genreId  the ID of the genre associated with the movie
     * @return the generated ID of the inserted movie
     * @throws SQLException if a database access error occurs
     */
    public int create(String title, int duration, double score, int genreId) throws SQLException {
        try (Connection con = Database.getConnection();
             PreparedStatement stmt = con.prepareStatement(
                     "INSERT INTO movies (title, duration, score, genre_id) VALUES (?, ?, ?, ?) RETURNING id")) {

            stmt.setString(1, title);
            stmt.setInt(2, duration);
            stmt.setDouble(3, score);
            stmt.setInt(4, genreId);

            ResultSet rs = stmt.executeQuery();
            rs.next();
            return rs.getInt(1);
        }
    }

    /**
     * Creates a relationship between a movie and an actor
     * by inserting a record into the movie_actors junction table.
     *
     * @param movieId the ID of the movie
     * @param actorId the ID of the actor
     * @throws SQLException if a database access error occurs
     */
    public void addActor(int movieId, int actorId) throws SQLException {
        try (Connection con = Database.getConnection();
             PreparedStatement stmt = con.prepareStatement(
                     "INSERT INTO movie_actors (movie_id, actor_id) VALUES (?, ?)")) {

            stmt.setInt(1, movieId);
            stmt.setInt(2, actorId);
            stmt.executeUpdate();
        }
    }
}