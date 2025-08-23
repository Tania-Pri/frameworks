package org.example;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.setName("Tania");
        s1.setAge(26);
        s1.setRoll_no(45);
        s1.setName("Anwesha");
        s1.setAge(26);
        s1.setRoll_no(46);
        System.out.println(s1);
       /* Configuration cfg = new Configuration();
        cfg.addAnnotatedClass(Student.class);
        cfg.configure();
        SessionFactory sf = cfg.buildSessionFactory();*/
        SessionFactory sf = new Configuration().addAnnotatedClass(Student.class).configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction txn = session.beginTransaction();
        session.persist(s1);
        txn.commit();
        session.close();
        sf.close();




    }
}