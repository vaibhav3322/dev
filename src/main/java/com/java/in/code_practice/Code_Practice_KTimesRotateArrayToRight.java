package com.java.in.code_practice;

import java.util.Arrays;

public class Code_Practice_KTimesRotateArrayToRight {

    public static void main(String[] args) {
        int[] arr={100,200,300,400,500,600,700};
        System.out.println("Original Array -> "+ Arrays.toString(arr));
        // rotate by 2 to right -> [600,700,100,200,300,400,500]
        System.out.println("  ");
        System.out.println("Array After Rotation -> ");
        rotateRightByKTimes(arr,2);
        //output -> [500,600,700,100,200,300,400]
        System.out.println(Arrays.toString(arr));
    }

    public static void rotateRightByKTimes(int[] arr, int k)
    {
        k=k%arr.length;
        if(k<0)
        {
          k=k+ arr.length-1;
        }
        reverse(arr,0, arr.length-1);
        reverse(arr,0,k-1);
        reverse(arr,k, arr.length-1);

    }

    public static void reverse(int[] arr, int start, int end)
    {
        while(start<end)
        {
            int temp = arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;

        }

    }
}
