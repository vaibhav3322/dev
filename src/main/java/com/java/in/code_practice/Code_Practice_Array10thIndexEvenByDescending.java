package com.java.in.code_practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Code_Practice_Array10thIndexEvenByDescending {

    public static void main(String[] args) {

        int[] arr={10,20,30,40,50,60,70,80,90,100};
//        descendingOrder(arr);
        System.out.println(descendingOrder(arr));
        // output -> elements 10th place should be even and sort array in desc.

        //Using Java 8
        List<Integer> list1= Arrays.asList(10,20,30,40,50,60,70,80,90,100);
        System.out.println("Descending Order of even num");
        list1.stream()
                 .filter(e -> (e/10)%2 ==0).sorted(Collections.reverseOrder()).forEach(System.out::println);
    }
    public static List<Integer> descendingOrder(int[] arr)
    {
        List<Integer> list= new ArrayList<>();
        for(int i= arr.length-1; i>=0; i--)
        {
            if((arr[i]/10)%2 ==0)
            {
                list.add(arr[i]);
            }
        }
        return list;
    }
}
