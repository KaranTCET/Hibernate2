
package com.demo.hibernate1;
import com.demo.hibernate1.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {

        // Build SessionFactory
        SessionFactory factory = new Configuration().configure().buildSessionFactory();

        // Open session
        Session session = factory.openSession();

        Transaction tx = null;
        try {
            tx = session.beginTransaction();

            Student s1 = new Student("Rahul", "A+", 92.5);
            Student s2 = new Student("Anita", "B", 78.0);

            session.persist(s1);
            session.persist(s2);

            tx.commit();

            System.out.println("Students inserted:");
            System.out.println(s1);
            System.out.println(s2);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
            factory.close();
        }
    }
}
