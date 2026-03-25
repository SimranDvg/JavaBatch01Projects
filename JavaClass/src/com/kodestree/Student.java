package com.kodestree;

import java.util.Scanner;

public class Student
{
    private String name;
    private String rollNo;

    public Student(String name , String rollNo)
    {
        this.name = name;
        this.rollNo = rollNo;
    }

    public String  getRollNo()
    {
        return rollNo;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", rollNo='" + rollNo + '\'' +
                '}';
    }

    public static void main(String[] args) {
//        Student s1 = new Student("Jack","123");
//        System.out.println(s1.toString());
//        Student s2 = new Student("Naveen","124");
//        Student s3 = s2;
//        System.out.println(s2.hashCode());
//        System.out.println(s1.hashCode());
//        System.out.println(s3.hashCode());
//        System.out.println(s1.equals(s2)); // false
//        System.out.println(s2.equals(s3)); // true
//        String a = "naveen";
//        String b = "Naveen";
//        System.out.println(a.equals(b)); // false
//        System.out.println(s1.getClass());
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter Roll No:" + Math.sqrt(7));

        String s1 = "Naveen";
        String s2 = "Naveen Shinde";
        String s3 = "Naveen";
        System.out.println(s1 == s3);
        String news1 = new String("Naveen");
        String news2 = new String("Naveen");
        System.out.println(news1==news2); //
        System.out.println();
    }
}
