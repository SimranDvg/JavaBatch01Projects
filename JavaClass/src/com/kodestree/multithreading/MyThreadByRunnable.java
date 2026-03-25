package com.kodestree.multithreading;

public class MyThreadByRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("MyThreadByRunnable  "+Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        System.out.println("Main Start "+Thread.currentThread().getName());
        MyThreadByRunnable myThreadByRunnable = new MyThreadByRunnable();
        Thread thread1 = new Thread(myThreadByRunnable, "Worker-1");
        Thread thread2 = new Thread(myThreadByRunnable, "Worker-2");
        Thread thread3 = new Thread(myThreadByRunnable, "Worker-3");
        thread1.start();
        try {
            thread1.sleep(2000);
        }
        catch (InterruptedException e) {
            System.out.println("Thread was Interrupted");
        }
        thread2.start();
        thread3.start();
        System.out.println("Main End "+Thread.currentThread().getName());
    }
}