package CollectionFramwork;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo
{
    public static void main(String[] args)
    {
        List al = new ArrayList();
        al.add(1);
        al.add("simran");
        al.add(13.8);
        al.add("simran");
        al.add(null);
        System.out.println("before removal"+al);
        System.out.println(al.get(1));
        al.remove("simran");
        System.out.println("after removal"+al);
        System.out.println(al.size());

        // using for loop iterate a arraylist

        for(int i=0;i<al.size();i++)
        {
            System.out.println(al.get(i));
        }

        // add 10 element to arrayList and print the element which are in even position

        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101,"John","Bangalore"));
        students.add(new Student(102,"Jane","Bangalore"));
        students.add(new Student(103,"Jane","Bangalore"));
        students.add(new Student(104,"Jane","Bangalore"));

        for(Student s :  students)
        {
            System.out.println(s.toString());
        }
    }
}
