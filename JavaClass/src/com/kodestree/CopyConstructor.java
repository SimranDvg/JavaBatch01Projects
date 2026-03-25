package com.kodestree;

public class CopyConstructor
{
    //copy constructor : duplicate copy of the object

    public static void main(String[] args) {
        University u1 = new University("VTU","Belgaum");
        University u2 = u1;
       // u1.setUniversityAddress("Banglore");

        University u3 = new University(u1);
        u1.setUniversityAddress("Banglore");
        System.out.println(u1);
        System.out.println(u2);
        System.out.println(u3);
    }
}
