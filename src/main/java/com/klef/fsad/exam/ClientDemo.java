package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("Hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT
        Product p = new Product();
        p.setName("Mobile");
        p.setDescription("Xiaomi Phone");
        p.setDate("12-03-2012");
        p.setStatus("Not Available");

        session.save(p);

        System.out.println("Product Inserted");

        // UPDATE
        Product p1 = session.get(Product.class, 1);

        if(p1 != null)
        {
            p1.setName("Updated Mobile");
            p1.setStatus("Sold");

            session.update(p1);

            System.out.println("Product Updated");
        }

        tx.commit();

        session.close();
        sf.close();
    }
}