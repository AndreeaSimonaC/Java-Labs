package Homework;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class responsible for providing database connections.
 * Uses JDBC DriverManager to create a new connection for each request.
 */
public class Database {

    /**
     * Database connection URL.
     */
    private static final String URL = "jdbc:postgresql://localhost:5432/cities";

    /**
     * Database username.
     */
    private static final String USER = "postgres";

    /**
     * Database password.
     */
    private static final String PASSWORD = "hello";

    /**
     * Creates and returns a new database connection.
     *
     * @return a new Connection object
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}