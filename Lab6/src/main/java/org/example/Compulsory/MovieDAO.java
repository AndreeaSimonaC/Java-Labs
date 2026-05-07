package org.example.Compulsory;

import java.sql.*;

public class MovieDAO {

    public int create(String title, Date releaseDate, int duration, double score, int genreId) throws SQLException {
        Connection con = Database.getConnection();
        try (PreparedStatement stmt = con.prepareStatement(
                "INSERT INTO movies (title, release_date, duration, score, genre_id) VALUES (?, ?, ?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, title);
            stmt.setDate(2, releaseDate);
            stmt.setInt(3, duration);
            stmt.setDouble(4, score);
            stmt.setInt(5, genreId);

            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }        }
        return -1;
    }

    public void addActor(int movieId, int actorId) throws SQLException {
        Connection con = Database.getConnection();
        try (PreparedStatement stmt = con.prepareStatement(
                "INSERT INTO movie_actors (movie_id, actor_id) VALUES (?, ?)")) {
            stmt.setInt(1, movieId);
            stmt.setInt(2, actorId);
            stmt.executeUpdate();
        }
    }
}