package com.kodestree.multithreading;

public class SingletonDemo
{
    private static SingletonDemo instance = null;
    private SingletonDemo(){

    }

    public static SingletonDemo getInstance()
    {
        if(instance == null)
        {
            System.out.println("First instance of SingletonDemo");
            instance = new SingletonDemo();
        }
        System.out.println("Second time same instance will be given ");
        return instance;
    }

    public static void main(String[] args) {
        SingletonDemo.getInstance();
        SingletonDemo.getInstance();
    }
}
