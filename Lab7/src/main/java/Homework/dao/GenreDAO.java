package Homework.dao;

import Homework.Database;
import Homework.bases.Genre;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for managing Genre entities.
 * Provides methods to create and retrieve genres from the database.
 */
public class GenreDAO {

    /**
     * Inserts a new genre into the database.
     * If the genre already exists (based on unique name),
     * it returns the existing genre's ID instead of failing.
     *
     * @param name the name of the genre
     * @return the ID of the inserted or existing genre
     * @throws SQLException if a database access error occurs
     */
    public int create(String name) throws SQLException {
        try (Connection con = Database.getConnection();
             PreparedStatement stmt = con.prepareStatement(
                     "INSERT INTO genres (name) VALUES (?) " +
                             "ON CONFLICT (name) DO NOTHING RETURNING id")) {

            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1); // inserted
            } else {
                // already exists → fetch id
                return findByName(name);
            }
        }
    }

    /**
     * Finds a genre ID by its name.
     *
     * @param name the name of the genre
     * @return the ID of the genre
     * @throws SQLException if the genre is not found or a database error occurs
     */
    public int findByName(String name) throws SQLException {
        try (Connection con = Database.getConnection();
             PreparedStatement stmt = con.prepareStatement(
                     "SELECT id FROM genres WHERE name = ?")) {

            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        throw new SQLException("Genre not found");
    }

    /**
     * Retrieves a Genre object by its ID.
     *
     * @param id the ID of the genre
     * @return the Genre object if found, or null otherwise
     * @throws SQLException if a database access error occurs
     */
    public Genre findById(int id) throws SQLException {
        try (Connection con = Database.getConnection();
             PreparedStatement stmt = con.prepareStatement(
                     "SELECT * FROM genres WHERE id = ?")) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Genre(rs.getInt("id"), rs.getString("name"));
            }
        }
        return null;
    }
    public List<Genre> findAll() throws SQLException {
        List<Genre> genres = new ArrayList<>();

        try (Connection con = Database.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM genres")) {

            while (rs.next()) {
                genres.add(new Genre(rs.getInt("id"), rs.getString("name")));
            }
        }
        return genres;
    }
}