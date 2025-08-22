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
        System.out.println(s1);
        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(org.example.Student.class);
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction txn = session.beginTransaction();
        txn.commit();


    }
}