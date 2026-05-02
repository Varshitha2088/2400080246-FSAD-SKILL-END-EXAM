package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Payment.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Payment p = new Payment("Tejaswi", 5000, new Date(), "SUCCESS");
        session.save(p);

        tx.commit();

        // DELETE using HQL
        session = factory.openSession();
        tx = session.beginTransaction();

        String hql = "delete from Payment where id = :pid";
        Query q = session.createQuery(hql);
        q.setParameter("pid", 1);
        q.executeUpdate();

        tx.commit();

        session.close();
        factory.close();
    }
}
