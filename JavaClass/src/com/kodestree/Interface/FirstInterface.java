package com.kodestree.Interface;

public interface FirstInterface
{
    int num = 25;

    void method();

    static void methodStatic()
    {

    }

    default void defaultMethod()
    {
        System.out.println("default method interface ");
    }
}
