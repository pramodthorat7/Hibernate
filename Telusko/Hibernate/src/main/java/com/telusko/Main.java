package com.telusko;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Student s1 = new Student();
//        s1.setsName("Samadhan");
//        s1.setRollNo(103);
//        s1.setsAge(26);

        Laptop l1 = new Laptop();
        l1.setBrand("Asus");
        l1.setModel("ROG");
        l1.setRam(16);

        Alien a1 = new Alien();
        a1.setAid(101);
        a1.setAname("Navin");
        a1.setAtech("Java");
        a1.setLaptop(l1);


//        Configuration cfg = new Configuration();
//        cfg.addAnnotatedClasses(com.telusko.Student.class);
//        cfg.configure();
        // Can be written in one line statement.


//        SessionFactory sf = cfg.buildSessionFactory();
        SessionFactory sf = new Configuration()
//                .addAnnotatedClasses(com.telusko.Student.class)
                .addAnnotatedClasses(com.telusko.Alien.class)
                .configure().buildSessionFactory();


        Session session = sf.openSession();


        //--> Transaction is used only when there is need to alter or update data in database.
        Transaction transaction = session.beginTransaction();

        session.persist(a1); // This is used to add the data in database;
//        session.merge(s1); // This is used to update the data present in database
//        session.remove(a1); // It is used to delete the data

        transaction.commit();

        session.close();

        IO.println(a1);
    }
}