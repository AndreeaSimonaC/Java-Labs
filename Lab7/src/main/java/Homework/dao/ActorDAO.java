package Homework.dao;

import Homework.Database;
import Homework.bases.Actor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for managing Actor entities in the database.
 * Provides methods to create and retrieve actors.
 */
public class ActorDAO {

    /**
     * Inserts a new actor into the database.
     *
     * @param name the name of the actor
     * @return the generated ID of the inserted actor
     * @throws SQLException if a database access error occurs
     */
    public int create(String name) throws SQLException {
        try (Connection con = Database.getConnection();
             PreparedStatement stmt = con.prepareStatement(
                     "INSERT INTO actors (name) VALUES (?) RETURNING id")) {

            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            rs.next();
            return rs.getInt(1);
        }
    }

    /**
     * Retrieves an actor by its ID.
     *
     * @param id the ID of the actor
     * @return the Actor object if found, or null otherwise
     * @throws SQLException if a database access error occurs
     */
    public Actor findById(int id) throws SQLException {
        try (Connection con = Database.getConnection();
             PreparedStatement stmt = con.prepareStatement(
                     "SELECT * FROM actors WHERE id = ?")) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Actor(rs.getInt("id"), rs.getString("name"));
            }
        }
        return null;
    }

    public List<Actor> findAll() throws SQLException {
        List<Actor> actors = new ArrayList<>();

        try (Connection con = Database.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM actors")) {

            while (rs.next()) {
                actors.add(new Actor(rs.getInt("id"), rs.getString("name")));
            }
        }
        return actors;
    }
}