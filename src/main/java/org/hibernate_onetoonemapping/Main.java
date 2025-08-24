package org.hibernate_onetoonemapping;
import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class Main {

    public static void main (String args[]) {

        Laptop laptop = new Laptop();
        laptop.setLaptop_id(7800);
        laptop.setGeneration(13);
        laptop.setRam("16GB");
        laptop.setProcessor(2);

        Alien alien = new Alien();
        alien.setName("Anastesia");
        alien.setRoll_no(9);
        alien.setAddress("barrackpore");
        alien.setLap(laptop);

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(Alien.class)
                .addAnnotatedClass(Laptop.class)
                .configure()
                .buildSessionFactory();
        Session session = sf.openSession();
        Transaction txn = session.beginTransaction();
        session.persist(alien);
        session.persist(laptop);
        txn.commit();
        session.close();
        sf.close();

    }
}
