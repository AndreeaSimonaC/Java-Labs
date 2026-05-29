package repository;
import entity.Result;

import org.hibernate.Session;
import org.hibernate.Transaction;

import util.HibernateUtil;

import java.util.List;
//repository pentru operatii pe Result
public class ResultRepository {
    //salveaza un rezultat
    public void save(Result result) {
        //deschide sesiunea
        Session session = HibernateUtil.getSessionFactory().openSession();
        //incepe tranzactia
        Transaction transaction = session.beginTransaction();
        try {
            //salveaza rezultatul
            session.persist(result);
            //confirma tranzactia
            transaction.commit();
            System.out.println("Result saved.");
        } catch (Exception e) {
            //anuleaza tranzactia
            transaction.rollback();
            System.out.println("Error saving result.");
            e.printStackTrace();
        } finally {
            //inchide sesiunea
            session.close();
        }
    }

    //returneaza toate rezultatele
    public List<Result> findAll() {
        //deschide sesiunea
        Session session = HibernateUtil.getSessionFactory().openSession();
        //query JPQL
        List<Result> results = session.createQuery( "FROM Result",Result.class).list();
        //inchide sesiunea
        session.close();

        return results;
    }
}