package com.java.in.capgmini;

public class MainTest1 {

    public static void main(String[] args) {

        String str = "abcd";

        String rev ="";

        for (int i=0; i<= str.length()-1; i++)
        {
            rev = str.charAt(i) + rev;
        }

        System.out.println("Reverse of the String "+str+ " is -> " +rev);
    }
}
