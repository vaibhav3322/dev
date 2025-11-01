package com.java.in.rsystems;

import ch.qos.logback.core.net.SyslogOutputStream;

//binary search program
public class Test {

    public static void main(String[] args) {

        int[] arr = {10,20,30,40,50,60};
        int target = 60;

        int result = findElement(arr, target);

        System.out.println("target element -> " + result);

    }

    public static int findElement(int[] arr,int target)
    {
        int left =0;
        int right=arr.length-1;

        while(left <= right)
        {
            int midPoint = (left + right)  / 2;
            if(arr[midPoint] == target)
            {
                return midPoint;
            }
            else if (arr[midPoint] < target)
            {
                left = midPoint + 1;
            }
            else
            {
                right = midPoint -1;
            }
        }
        return -1;
    }
}
