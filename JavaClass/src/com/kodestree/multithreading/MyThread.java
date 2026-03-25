package com.kodestree.multithreading;

public class MyThread extends Thread
{
    @Override
    public void run()
    {
        System.out.println("MyThread is running "+Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        System.out.println("Main Start " +Thread.currentThread().getName());
        MyThread myThread = new MyThread();
        myThread.setName("Worker-1");
        myThread.start();
        MyThread myThread2 = new MyThread();
        myThread2.setName("Worker-2");
        myThread2.start();
        MyThread myThread3 = new MyThread();
        myThread3.setName("Worker-3");
        myThread3.start();
        System.out.println("Main End "+Thread.currentThread().getName());
    }
}
