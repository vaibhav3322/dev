package com.java.in.programming.multiThreading;

public class Thread_Local_Example {

    public static void main(String[] args) {

        ThreadLocal<Long> userIdThreadLocal=  new ThreadLocal<>();

        //Simulate user landing on page
        Long userId1 = 12345L;
        Long userId2 = 123456L;
        Thread requestThread1 = new Thread(() ->
        {
            System.out.println("Started Thread for " +userId1);
            userIdThreadLocal.set(userId1);
            // process logic -> DB call

            System.out.println("Completed logic for "+userId1);

            // good coding practice to remove ThreadLocal object
            userIdThreadLocal.remove();
            System.out.println("Remove thread logic"+userId1);

        });

        Thread requestThread2 = new Thread(() ->
        {
            System.out.println("Start Thread 2.. "+userId2);
            userIdThreadLocal.set(userId2);
            //process logic -> DB call

            System.out.println("Complete the logic "+userId2);
            // good coding practice to remove ThreadLocal object
            userIdThreadLocal.remove();
            System.out.println("removed Thread 2.."+userId2);
        });

        requestThread1.start();
        requestThread2.start();
    }
}
