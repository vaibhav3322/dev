package com.java.in.code_practice;

public class Palindrome_Number {

    public static void main(String[] args) {

        int num=131;
        int result=0;

        while(num>0){
            result = result * 10 + (num % 10);
            num=num/10;
        }
        System.out.println("palindrome of number +" +"131"+ " is -> "+result);
    }
}
