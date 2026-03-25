package com.kodestree.AbstractDemo.AbstractDemo;

public class Addition extends Calculator
{
    public Addition()
    {
        super(10,20);
    }

    public void sum() {
        System.out.println("Sum is: " + (a + b));
    }
}
