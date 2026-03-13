package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT OPERATION
        Inventory inv = new Inventory();
        inv.setName("Laptop");
        inv.setDescription("Dell Laptop");
        inv.setStatus("Available");
        inv.setDate(new Date());

        session.save(inv);

        System.out.println("Record Inserted Successfully");

        tx.commit();

        // DELETE OPERATION

        Transaction tx2 = session.beginTransaction();

        int deleteId = 1;

        Inventory obj = session.get(Inventory.class, deleteId);

        if(obj != null)
        {
            session.delete(obj);
            System.out.println("Record Deleted Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }

        tx2.commit();

        session.close();
        sf.close();
    }
}