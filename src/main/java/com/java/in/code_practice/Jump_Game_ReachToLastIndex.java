package com.java.in.code_practice;

public class Jump_Game_ReachToLastIndex {

    public static void main(String[] args) {
        int[] arr={2,3,1,1,4};
       // canJump(arr);

        System.out.println("Can we reach last index -> "+canJump(arr));
    }
    // If we reach last index return -> true otherwise -> false

    public static boolean canJump(int[] arr)
    {
        int reach=0;
        for(int i=0; i< arr.length; i++)
        {
            if(reach<i)
            {
                return false;
            }
            reach=Math.max(reach, arr[i]+i);
        }
        return true;
    }
}
