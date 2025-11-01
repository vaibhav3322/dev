package com.java.in.programming.multiThreading;

// If we don't want our main thread to wait for its execution then we use daemon thread.
public class Main_Thread_Daemon_Thread {

    public static void main(String[] args) {

        System.out.println("main thread started..");

        Thread thread = new Thread(() ->
        {
            System.out.println("Thread 1 is running ..");
        });
        thread.start();

        Runnable runnable = (() ->
        {
            System.out.println("Thread 2 Started ...");
            System.out.println(Thread.currentThread().getName());
            System.out.println(Thread.currentThread().getState());

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread 2 Completed ...");
        });
        Thread thread2 = new Thread(runnable,"Runnable thread");
        thread2.setDaemon(true);
        thread2.start();

        System.out.println("Main Thread Completed..");
    }
}
