package com.kodestree;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.sql.Connection;

public class HiberanateUtil
{
    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory()
    {
        //reads hibernate.cfg.xml config
        try {
            sessionFactory = new Configuration().configure().buildSessionFactory();
        }
        catch(Exception e)
        {
            System.err.println(e.getMessage());
        }
        return sessionFactory;
    }
}
