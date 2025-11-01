package com.java.in.code_practice.rotate_array;

import java.util.Arrays;

public class RotateArrayToRightByOnePosition {

    public static void main(String[] args) {
        int[] arr = {11,22,33,44,55};
        rightRotateByOne(arr);
        System.out.println("Array rotate by one -> "+ Arrays.toString(arr));
    }

    public static void rightRotateByOne(int[] arr)
    {
        int temp=arr[arr.length-1];
        for(int i=arr.length-1; i>0; i--)
        {
             arr[i] = arr[i-1];
        }
        arr[0]=temp;
    }


}
