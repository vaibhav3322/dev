package com.java.in.code_practice.rotate_array;

import java.util.Arrays;

public class LeftRotateArrayByKTimes {

    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        System.out.println("Original Array -> "+ Arrays.toString(arr));

        rotateByKTimes(arr,-1);
        System.out.println("Rotated Arrays -> ");
        for(int i=0; i< arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }

    public static void rotateONE(int[] arr)
    {
        int temp =arr[0];
        for(int i=1; i< arr.length; i++)
        {
              arr[i-1]=arr[i];
        }
        arr[arr.length-1]=temp;

    }
    public static void rotateByKTimes(int[] arr, int k)
    {
        k = k%arr.length;
        if (k < 0) {
            k = k + arr.length;
        }
        for(int i=1; i<=k; i++)
        {
            rotateONE(arr);
        }
    }
}
