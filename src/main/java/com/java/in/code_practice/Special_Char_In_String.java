package com.java.in.code_practice;

public class Special_Char_In_String {
    public static void main(String[] args) {

        String str ="V@aibha$v&*(";
        int count=0;
        String withNoSpecialCharacter="";
        int str_length = str.length()-1;

        System.out.println("String has special characters such as -> ");
        for(int i=0;i<=str_length; i++)
        {
            if(!Character.isLetter(str.charAt(i)) && !Character.isDigit(str.charAt(i)) &&
                    !Character.isWhitespace(str.charAt(i)))
            {
                System.out.println(str.charAt(i)+ " ");
                count++;
            }
            else
            {
                withNoSpecialCharacter = withNoSpecialCharacter + str.charAt(i);
            }
        }
        System.out.println();
        System.out.println("String with no special character -> " + withNoSpecialCharacter);
        if (count>0)
        {
            System.out.println("String has special characters count -> "+count);
        }



    }
}
