package org.example.Compulsory;
import java.sql.Date;
import java.sql.SQLException;

public class Main {
    public static void main(String args[]) {
        try {
            var genreDao = new GenreDAO();
            genreDao.create("Action");
            int genreId = genreDao.findByName("Action");

            var actorDao = new ActorDAO();
            actorDao.create("Chuck Norris");
            int actorId = actorDao.findByName("Chuck Norris");

            var movieDao = new MovieDAO();
            int movieId = movieDao.create(
                    "Walker, Texas Ranger",
                    Date.valueOf("1993-04-21"),
                    45,
                    7.0,
                    genreId
            );

            movieDao.addActor(movieId, actorId);

            Database.getConnection().commit();
            Database.closeConnection();

        } catch (SQLException e) {
            e.printStackTrace();
            Database.rollback();
        }
    }
}