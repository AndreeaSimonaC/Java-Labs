package util;

import entity.Game;
import entity.Player;
import entity.Question;
import entity.Result;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

//clasa utilitara pentru configurarea Hibernate
public class HibernateUtil {
    //session factory singleton
    private static SessionFactory sessionFactory;
    //metoda care returneaza session factory
    public static SessionFactory getSessionFactory() {
        //creeaza session factory daca nu exista
        if (sessionFactory == null) {
            try {
                //configurare hibernate
                Configuration configuration = new Configuration();

                //incarca fisierul hibernate.cfg.xml
                configuration.configure();

                //adauga entitatile
                configuration.addAnnotatedClass(Player.class);
                configuration.addAnnotatedClass(Question.class);
                configuration.addAnnotatedClass(Game.class);
                configuration.addAnnotatedClass(Result.class);

                //construieste session factory
                sessionFactory = configuration.buildSessionFactory();
            } catch (Exception e) {
                //afiseaza eroarea
                System.out.println("Error creating SessionFactory.");
                e.printStackTrace();
            }
        }
        //returneaza session factory
        return sessionFactory;
    }
    //inchide session factory
    public static void shutdown() {
        //verifica daca exista
        if (sessionFactory != null) {
            //inchide conexiunile
            sessionFactory.close();
        }
    }
}