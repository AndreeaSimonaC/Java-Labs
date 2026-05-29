package repository;
import entity.Game;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;
import java.util.List;

//repository pentru operatii pe Game
public class GameRepository {
    //salveaza un joc
    public void save(Game game) {
        //deschide sesiunea
        Session session = HibernateUtil.getSessionFactory().openSession();
        //incepe tranzactia
        Transaction transaction = session.beginTransaction();
        try {
            //salveaza jocul
            session.persist(game);
            //confirma tranzactia
            transaction.commit();
            System.out.println("Game saved.");
        } catch (Exception e) {
            //anuleaza tranzactia
            transaction.rollback();
            System.out.println("Error saving game.");
            e.printStackTrace();
        } finally {
            //inchide sesiunea
            session.close();
        }
    }

    //returneaza toate jocurile
    public List<Game> findAll() {
        //deschide sesiunea
        Session session =HibernateUtil.getSessionFactory().openSession();
        //query JPQL
        List<Game> games = session.createQuery("FROM Game", Game.class).list();
        //inchide sesiunea
        session.close();

        return games;
    }
}