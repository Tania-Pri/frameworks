package org.hibernate_onetomanymapping;
import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Arrays;

public class Main {

    public static void main (String args[]){
        Laptop laptop1 = new Laptop();
        laptop1.setLid(123);
        laptop1.setRam(3);
        laptop1.setProcessor("AMD Ryzen 7");


        Laptop laptop2 = new Laptop();
        laptop2.setLid(1276);
        laptop2.setRam(2);
        laptop2.setProcessor("AMD Ryzen 5");

        Student student1 = new Student();
        student1.setName("Bella");
        student1.setRoll_no(1);
        student1.setStd(8);
        student1.setLaptops(Arrays.asList(laptop1, laptop2));

        Student student2 = new Student();
        student2.setName("Edward");
        student2.setRoll_no(2);
        student2.setStd(7);
       // student2.setLaptops(Arrays.asList(laptop1));
        laptop1.setStudent(student1);
        laptop2.setStudent(student1);

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(Student.class)
                .addAnnotatedClass(Laptop.class)
                .configure()
                .buildSessionFactory();
        Session session = sf.openSession();
        Transaction txn = session.beginTransaction();
        session.persist(student1);
        session.persist(student2);
        session.persist(laptop1);
        session.persist(laptop2);
        txn.commit();
        session.close();
        sf.close();
    }
}
