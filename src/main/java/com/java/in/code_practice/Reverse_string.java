package com.java.in.code_practice;

public class Reverse_string {

    public static void main(String[] args) {

//        String str = "Hello World";
//        String reversed = reverseString(str);
//        System.out.println("Original String: " + str);
//        System.out.println("Reversed String: " + reversed);

        String str= "Java";
        String rev = "";

        for(int i=0; i<=str.length()-1; i++)
        {
            rev = str.charAt(i) + rev;
        }
        System.out.println("Reverse of the string "+str+" "+rev);

    }
}
