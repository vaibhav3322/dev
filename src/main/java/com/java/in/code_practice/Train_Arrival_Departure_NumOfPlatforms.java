package com.java.in.code_practice;

import java.util.Arrays;

// We have arrival arr of timings & departure arr of timings,
// now calculate min no of platforms train can accommodate.
public class Train_Arrival_Departure_NumOfPlatforms {

    public static void main(String[] args) {

//       int[] arrival = {900,940,950,1100,1500,1800};
//        int[] departure = {910,1200,1120,1130,1900,2000};

        int[] arrival= {510,518, 620};
        int[] departure={520, 530, 630};

        System.out.println("Number of platforms required -> "+numOfplatforms(arrival,departure));
    }

    public static int numOfplatforms(int[] arrival, int[] departure)
    {
        Arrays.sort(arrival);
        Arrays.sort(departure);

        int i=0;
        int j=0;
        int count=0;
        int maxPlatforms=0;
        int n = arrival.length;

        while(i < n)
        {
            if (arrival[i] < departure[j])
            {
                count++;
                maxPlatforms=Math.max(maxPlatforms, count);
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
