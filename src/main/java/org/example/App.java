package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class App {
    public static void main(String[] args) {

        System.out.println("Project started..");

        // Create Configuration object
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        // Create SessionFactory
        SessionFactory factory = cfg.buildSessionFactory();

        // Create Student Object
        Student st = new Student();
        st.setId(102);
        st.setName("Gaurav");
        st.setCity("Pune");
        System.out.println(st);

        Session session = factory.openSession();

        Transaction tx = session.beginTransaction();
        session.save(st);
        tx.commit();
        session.close();
    }
}


