package com.java.in.code_practice.rotate_array;

import java.util.Arrays;

public class leftRotateArrayByOne{

    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        //rotate array to left by 1 positions so ans will be -> [2,3,4,5,1]
        System.out.println("Array rotated to left -> ");
        rotateArrayByOneToLeft(arr);
        for (int i=0; i< arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }

    public static void rotateArrayByOneToLeft(int[] arr)
    {
        int temp = arr[0];
        for(int i=1; i< arr.length; i++)
        {
            arr[i-1]=arr[i];
        }
         arr[arr.length-1]=temp;

    }
}
