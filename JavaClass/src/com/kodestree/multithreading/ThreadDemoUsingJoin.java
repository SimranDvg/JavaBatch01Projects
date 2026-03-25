package com.kodestree.multithreading;

public class ThreadDemoUsingJoin extends Thread
{
    @Override
    public void run()
    {
        for(int i=1;i<=5;i++)
        {
            System.out.println("Child Thread "+i);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ThreadDemoUsingJoin t1 = new ThreadDemoUsingJoin();
        t1.start();
        t1.join(); // main thread waits until i complete my task

        for(int i=1;i<=5;i++)
        {
            System.out.println("Main Thread "+i);
        }
    }
}
