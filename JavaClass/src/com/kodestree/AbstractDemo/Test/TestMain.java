package com.kodestree.AbstractDemo.Test;

public class TestMain
{
    public static void main(String[] args)
    {
        Test t = new Test(10,20);
        System.out.println("x = "+t.getX());
        System.out.println("y = "+t.getY());

        t.setX(100);
        t.setY(100.0);

        System.out.println("x = "+t.getX());
        System.out.println("y = "+t.getY());
    }
}
