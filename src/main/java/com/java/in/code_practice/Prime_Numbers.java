package com.java.in.code_practice;

public class Prime_Numbers {
    public static void main(String[] args) {

        int num =15;
        int count =0;
        for(int i=1; i<=num; i++)
        {
            if(num % i == 0)
            {
                count++;
            }
        }
        if(count==2)
        {
            System.out.println("given Number is prime.");
        }
        else
        {
            System.out.println("given Number is not prime.");
        }
    }
}
