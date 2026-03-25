package com.kodestree.multithreading;

public class SynchronizationDemo
{
    public static void main(String[] args) {
        Table obj = new Table();
        MyThread1 t1 = new MyThread1(obj);
        t1.start();
        Runnable r1 = new MyThread2(obj);
        Thread t2 = new Thread(r1);
        t2.start();
    }
}
