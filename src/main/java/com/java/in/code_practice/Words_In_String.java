package com.java.in.code_practice;

public class Words_In_String {

    public static void main(String[] args) {

        String words = "Java is beautiful language why";
        int count =1;

        for(int i=0; i<=words.length()-1; i++)
        {
            if(words.charAt(i) == ' ' && words.charAt(i+1)!= ' ')
            {
               count++;
            }
        }
        if(count>1)
        {
            System.out.println("Number of words in string is -> " +count);
        }
    }
}
