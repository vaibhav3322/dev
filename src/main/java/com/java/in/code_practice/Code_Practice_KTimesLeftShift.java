package com.java.in.code_practice;

import java.util.Arrays;

public class Code_Practice_KTimesLeftShift {
    public static void main(String[] args) {
        int[] arr={11,22,33,44,55,66,77,88};
        System.out.println("Original Arrays -> "+Arrays.toString(arr));

        System.out.println("_______________________");
        System.out.println("Array after Rotation... -> ");
        KTimesRotateByLeft(arr,4);
        System.out.println(Arrays.toString(arr));
    }
    public static void KTimesRotateByLeft(int[] arr, int k)
    {
        k = k% arr.length;
        if (k<0)
        {
            k=k+ arr.length-1;
        }
        reverse(arr,0,k-1);
        reverse(arr,k, arr.length-1);
        reverse(arr,0, arr.length-1);
    }

    public static void reverse(int[] arr,int start, int end)
    {
        while(start<end)
        {


        int temp = arr[start];
        arr[start] = arr[end];
        arr[end]=temp;
        start++;
        end--;
        }
    }
}
