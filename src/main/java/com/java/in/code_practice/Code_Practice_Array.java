package com.java.in.code_practice;

import java.util.Arrays;

public class Code_Practice_Array {

    public static void main(String[] args) {

        int[] arr={1,2,3,4,5};
        System.out.println("Original Arrays -> "+Arrays.toString(arr));
        // output -> [2,3,4,5,1]
        System.out.println("Array shift to left by 1 position");
        leftShift(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void leftShift(int[] arr)
    {
        int temp = arr[0];
        for (int i=1; i< arr.length; i++)
        {
            arr[i-1]=arr[i];
        }
        arr[arr.length-1]=temp;
    }
}
