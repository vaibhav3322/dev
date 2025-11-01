package com.java.in.code_practice.rotate_array;

import java.util.Arrays;

public class RightRotateByKtimes_Optimized {

    public static void main(String[] args) {
        int[] arr = {21,31,41,51,61};
        rightRotateKTimes(arr,-1);
        System.out.println("Array rotate by right k times -> "+ Arrays.toString(arr));
    }

    public static void rightRotateKTimes(int[] arr, int k)
    {
        k = k % arr.length;
        if(k < 0)
        {
            k = k + arr.length-1;
        }
        reverse(arr,0,arr.length-1);
        reverse(arr,0,k-1);
        reverse(arr,k,arr.length-1);

    }

    public static void reverse(int[] arr, int start, int end)
    {
        while(start<end)
        {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

    }
}
