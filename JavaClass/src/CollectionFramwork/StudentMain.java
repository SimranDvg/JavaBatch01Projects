package CollectionFramwork;

import java.util.ArrayList;

public class StudentMain
{
    // create a Student list which can hold student object

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<Student>();
        Student student1 = new Student(101,"Naveen","Banglore") ;
        Student student2 = new Student(102,"Manoj","Banglore") ;
        Student student3 = new Student(103,"Chakrish","Banglore") ;
        Student student4 = new Student(104,"Sai","Banglore") ;
        students.add(student1);
        students.add(student2);
        students.add(student3);
        students.add(student4);
        System.out.println(students);

        //sorting
        // your collection should be homogeneous
        // either your collection object should implement comparable interface or comparator interface

    }
}
