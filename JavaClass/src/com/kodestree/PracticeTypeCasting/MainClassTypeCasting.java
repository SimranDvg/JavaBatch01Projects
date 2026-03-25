package com.kodestree.PracticeTypeCasting;

public class MainClassTypeCasting
{
    public static void main(String[] args)
    {
        B b = new B();
        b.print();
        b.display();

        A a = new A();
        a.print();
        System.out.println("Upcasting");
        A a1 = new B(); // upcasting

        if(a1 instanceof B) {
            a1.print();
        }
       //a1.display(); // when ever you use parent class reference then can only access superclass properties and subclass properties will be hidden

        System.out.println("Downcasting");
        B b1 = (B)a1;
        b1.display();
        b1.print();

//        A a = new A();
//        B b = new B();
//        Object obj = new Object();
//        C c = new C();
//        System.out.println(a instanceof B); // false
//        System.out.println(a instanceof A); // true
//
//        System.out.println(a instanceof Object); //true
//        System.out.println(b instanceof A); // true
//
//        System.out.println(b instanceof A);// true
//        System.out.println(c instanceof Object); // true

        C a2 = (C)new C();

        A a3 = new B();
        B a4 = (B) new A();
        a4.display();
    }
}
