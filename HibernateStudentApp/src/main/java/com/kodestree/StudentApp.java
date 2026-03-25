package com.kodestree;

import com.kodestree.dao.StudentDAO;
import com.kodestree.dto.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class StudentApp {
    public static void main(String[] args) {

        StudentDAO studentDAO = new StudentDAO();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your choice");

        System.out.println("1.Add Student");
        System.out.println("2.Update Student");
        System.out.println("3.Delete Student");
        System.out.println("4.Get All Students");
        int choice = sc.nextInt();

        //case 5 : search by Id
        // you have write HQL query with where id =id passed by the user
        switch (choice) {
            case 1: System.out.println("Enter student name");
                    String name = sc.next();
                    System.out.println("Enter student dept");
                    String dept = sc.next();
                    System.out.println("Enter student marks");
                    double marks = sc.nextDouble();
                    System.out.println("Enter student email");
                    String email = sc.next();
                    System.out.println("Adding student");
                    Student student = new Student(name,dept,marks,email);
                    studentDAO.insert(student);
                    break;
            case 2 : System.out.println("Updating student");
            // same as insert but you have called session.update()
            break;
            case 3 : System.out.println("Deleting student");
            //get student by id and pass same student object to delete
            //same as insert you have call session.delete()
            break;
            case 4 : System.out.println("Get all students");
                List<Student> ls= studentDAO.getAllStudents();
                System.out.println(ls);
            break;
            default: System.out.println("Invalid choice");
        }

//        try
//        {
//            SessionFactory sessionFactory = HiberanateUtil.getSessionFactory();
//            System.out.println("Connected to the Database.");
//        }
//        catch(Exception e)
//        {
//            System.err.println("failed to connect");
//        }
    }
}