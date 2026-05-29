package repository;
import entity.Player;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;
import java.util.List;
//repository pentru operatii pe Player
public class PlayerRepository {
    //salveaza un player in baza de date
    public void save(Player player) {
        //deschide sesiunea
        Session session = HibernateUtil.getSessionFactory().openSession();
        //incepe tranzactia
        Transaction transaction =  session.beginTransaction();

        try {
            //salveaza playerul
            session.persist(player);
            //confirma tranzactia
            transaction.commit();
            System.out.println("Player saved.");
        } catch (Exception e) {
            //anuleaza tranzactia daca apare eroare
            transaction.rollback();
            System.out.println("Error saving player.");
            e.printStackTrace();
        } finally {
            //inchide sesiunea
            session.close();
        }
    }

    //returneaza toti playerii
    public List<Player> findAll() {
        //deschide sesiunea
        Session session =  HibernateUtil.getSessionFactory().openSession();
        //query JPQL
        List<Player> players = session.createQuery("FROM Player",Player.class ).list();
        //inchide sesiunea
        session.close();
        return players;
    }
    //query JPQL pentru scor minim
    public List<Player> findPlayersWithScoreGreaterThan(int score) {
        //deschide sesiunea
        Session session =HibernateUtil.getSessionFactory().openSession();

        //query JPQL
        List<Player> players = session.createQuery("SELECT p FROM Player p " + "WHERE p.score > :score",Player.class).setParameter("score", score).list();

        //inchide sesiunea
        session.close();
        return players;
    }

    //query transactional pentru update
    public void increaseScore(Long playerId) {
        //deschide sesiunea
        Session session = HibernateUtil.getSessionFactory().openSession();
        //incepe tranzactia
        Transaction transaction = session.beginTransaction();

        try {
            //query de update
            int updatedRows = session.createMutationQuery("UPDATE Player p " + "SET p.score = p.score + 1 " + "WHERE p.id = :id").setParameter("id", playerId).executeUpdate();

            //confirma tranzactia
            transaction.commit();
            System.out.println("Updated rows: " + updatedRows);
        } catch (Exception e) {
            //anuleaza tranzactia
            transaction.rollback();
            System.out.println("Error updating score.");
            e.printStackTrace();
        } finally {
            //inchide sesiunea
            session.close();
        }
    }
}