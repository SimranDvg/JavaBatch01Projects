package com.kodestree.AbstractDemo.AbstractDemo;

abstract public class Calculator {

    public int a ;
    public int b ;
    public Calculator(int a, int b)
    {
        this.a = a;
        this.b = b;
    }

    public abstract void sum();

    public void print()
    {
        System.out.println(a+b);
    }
}

