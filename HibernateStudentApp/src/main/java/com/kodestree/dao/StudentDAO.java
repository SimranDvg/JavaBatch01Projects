package com.kodestree.dao;

import com.kodestree.HiberanateUtil;
import com.kodestree.dto.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;


public class StudentDAO
{
    //create
    public void insert(Student student)
    {
        Session session = HiberanateUtil.getSessionFactory().openSession();
        Transaction transaction = session.beginTransaction();
        session.save(student);
        transaction.commit(); // mandatory1
    }

    public List<Student> getAllStudents()
    {
        Session session = HiberanateUtil.getSessionFactory().openSession();
        List<Student> ls = session.createQuery("from Student").list();
        return ls;
    }
}
