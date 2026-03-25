package com.kodestree.multithreading;

public class MyThread2 implements Runnable
{
    Table t;
    public  MyThread2(Table t) {
        this.t = t;
    }
    @Override
    public void run()
    {
        t.printTable(5);
    }
}
