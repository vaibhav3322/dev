package com.java.in.code_practice.rotate_array;

import java.util.Arrays;

public class KTimesLeftRotatesUsingReverse_MostOptimize {
    public static void main(String[] args) {
        int[] arr ={10,20,30,40,50};
//        reverse(arr,2,4);
//        System.out.println("Reverse of array -> "+ Arrays.toString(arr));

        rotate(arr,-1);
        System.out.println("Array rotated -> "+Arrays.toString(arr));
    }
    public static void rotate(int[] arr, int k)
    {
        k = k% arr.length;
        if(k < 0)
        {
           k = k+ arr.length-1;
        }
        reverse(arr,0, k-1);
        reverse(arr,k, arr.length-1);
        reverse(arr,0, arr.length-1);

    }

    public static void reverse(int[] arr, int start, int end)
    {
        while(start<end)
        {
          int temp=arr[start];
          arr[start] = arr[end];
          arr[end] = temp;
          start++;
          end--;
        }
    }
}
