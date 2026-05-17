package ObjectStates;

import org.example.Certificate;
import org.example.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class StateDemo {
    public static void main(String[] args) {
        //Practical of Hibernate Object States
        //Transient
        //Persistent
        //Detached
        //Removed

        System.out.println("Example: ");

        SessionFactory f = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

        //Creating student object:
        Student student = new Student();
        student.setName("peter");
        student.setCity("ABC");
        student.setCerti(new Certificate("Java Hibernate Course " ," 2 month"));

        //student : Transient

        Session s = f.openSession();
        Transaction tx = s.beginTransaction();
        s.save(student);
        //studnet: Persistent - session,database
        tx.commit();


        //student : Persistent





        f.close();
    }
}
