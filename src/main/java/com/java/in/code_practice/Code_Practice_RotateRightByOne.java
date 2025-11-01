package com.java.in.code_practice;

import java.util.Arrays;

public class Code_Practice_RotateRightByOne {
    public static void main(String[] args) {
        int[] arr={20,30,40,50,60,70};
        System.out.println("Original array -> "+ Arrays.toString(arr));

        System.out.println("    ");
        System.out.println("Rotate array by right 1 position");
        rotateRightByOnePosition(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void rotateRightByOnePosition(int[] arr)
    {
          int temp=arr[arr.length-1];
          for (int i= arr.length-1; i>0; i--)
          {
              arr[i]=arr[i-1];
          }
          arr[0]=temp;
    }

}
