package com.kodestree.Typecasting;

public class Test extends Demo
{
    public Demo testMethod1()
    {
        System.out.println("testMethod1");
        return new Demo(); //returning non primitive data type
    }
}
