package com.java.in.programming.multiThreading;

class MyThread extends Thread
{
   public void run()
   {
       System.out.println("thread 1 is running..");
   }
}
public class Basic_Multithreading01 {

    public static void main(String[] args) {

        MyThread thread = new MyThread();
        thread.start();

        Thread obj2= new Thread(() ->
        {
            System.out.println("Thread 2 is running...");
        });
        obj2.start();

        Runnable object3 = new Runnable() {
            @Override
            public void run() {
                System.out.println("Runnable Thread 3...");
            }
        };
        object3.run();


    }
}
