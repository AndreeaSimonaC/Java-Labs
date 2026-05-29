package repository;
import entity.Question;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;
import java.util.List;

//repository pentru operatii pe Question
public class QuestionRepository {
    //salveaza o intrebare
    public void save(Question question) {
        //deschide sesiunea
        Session session = HibernateUtil.getSessionFactory().openSession();
        //incepe tranzactia
        Transaction transaction = session.beginTransaction();
        try {
            //salveaza intrebarea
            session.persist(question);
            //confirma tranzactia
            transaction.commit();
            System.out.println("Question saved.");

        } catch (Exception e) {
            //anuleaza tranzactia
            transaction.rollback();

            System.out.println("Error saving question.");
            e.printStackTrace();
        } finally {
            //inchide sesiunea
            session.close();
        }
    }

    //returneaza toate intrebarile
    public List<Question> findAll() {
        //deschide sesiunea
        Session session = HibernateUtil.getSessionFactory().openSession();
        //query JPQL
        List<Question> questions = session.createQuery("FROM Question", Question.class).list();
        //inchide sesiunea
        session.close();
        return questions;
    }

    //cauta intrebarile dupa raspunsul corect
    public List<Question> findByCorrectAnswer(String answer ) {
        //deschide sesiunea
        Session session = HibernateUtil.getSessionFactory().openSession();

        //query JPQL
        List<Question> questions = session.createQuery("SELECT q FROM Question q " +"WHERE q.correctAnswer = :answer", Question.class).setParameter("answer", answer).list();

        //inchide sesiunea
        session.close();

        return questions;
    }
}