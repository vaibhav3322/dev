package com.java.in.code_practice;


import java.util.Arrays;

// train arrival & departure & find min num of platforms will be occupied
public class Code_Practice_1 {

    public static void main(String[] args) {

        int[] arrival = {900,940,950,1100,1500,1800};
        int[] departure = {910,1200,1120,1130,1900,2000};

        System.out.println(+platformsUsed(arrival,departure));



    }

    public static int platformsUsed(int[] arrival, int[] departure)
    {
        Arrays.sort(arrival);
        Arrays.sort(departure);

        int i=0;
        int j=0;
        int count=0;
        int maxPlatforms=0;
        int n= arrival.length;

        while(i<n)
        {
            if(arrival[i] < departure[j])
            {
                count++;
                maxPlatforms= Math.max(maxPlatforms,count);
                i++;
            } else if (arrival[i] > departure[j])
            {
                count--;
                j++;
            }

        }
        return maxPlatforms;
    }
}
