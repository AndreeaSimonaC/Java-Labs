package Homework.dao;

import Homework.Database;
import Homework.bases.Movie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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
    public List<Movie> findAll() throws SQLException {
        List<Movie> movies = new ArrayList<>();

        try (Connection con = Database.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM movies")) {

            while (rs.next()) {
                Movie movie = new Movie(
                        rs.getInt("id"),
                        rs.getString("title")
                );
                movie.setDuration(rs.getInt("duration"));
                movie.setScore(rs.getDouble("score"));

                movies.add(movie);
            }
        }
        return movies;
    }

    public void update(int id, String title, int duration, double score, int genreId) throws SQLException {
        try (Connection con = Database.getConnection();
             PreparedStatement stmt = con.prepareStatement(
                     "UPDATE movies SET title=?, duration=?, score=?, genre_id=? WHERE id=?")) {

            stmt.setString(1, title);
            stmt.setInt(2, duration);
            stmt.setDouble(3, score);
            stmt.setInt(4, genreId);
            stmt.setInt(5, id);

            stmt.executeUpdate();
        }
    }
    public void updateScore(int id, double score) throws SQLException {
        try (Connection con = Database.getConnection();
             PreparedStatement stmt = con.prepareStatement(
                     "UPDATE movies SET score=? WHERE id=?")) {

            stmt.setDouble(1, score);
            stmt.setInt(2, id);

            stmt.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection con = Database.getConnection();
             PreparedStatement stmt = con.prepareStatement(
                     "DELETE FROM movies WHERE id=?")) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }



}