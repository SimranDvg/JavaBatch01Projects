package com.kodestree.Typecasting;

public class PassingReturningNonPrimitive
{
    public static void main(String[] args)
    {
        method1();
    }

    public static void method1()
    {
        Demo demo = new Demo();
        demo.demoMethod1(new Test());

        Test test = new Test();
        Demo d= test.testMethod1();
        System.out.println("testMethod1 "+d);
    }
}
