package com.java.in.code_practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

// Problem Statement
// We have array arr={10,20,30,40,50,60,70,80,90,100} Print the array is Descending order
// in such a way that element's 10th position is even
public class Array_Sort_1 {

    public static void main(String[] args) {

        int[] arr = {10,20,30,40,50,60,70,80,90,100};
        System.out.println(descendingOrder(arr));

        System.out.println();

        List<Integer> result = Arrays.asList(10,20,30,40,50,60,70,80,90,100);

        System.out.println("--------------------------------------------------");

        // Approach 1:- Using Stream API
        List<Integer> descendingOrderByPlace = result.stream()
                .filter(i -> (i/10)%2 ==0 ).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println("Descending order with even index at 10th element"+descendingOrderByPlace);

    }
// Approach 2:- Using static method using List
    public static List<Integer> descendingOrder(int[] arr)
    {
        List<Integer> result = new ArrayList<>();
        for(int i=arr.length-1; i>= 0; i--)
        {
             if( (arr[i]/10)%2 == 0)
             {
                 result.add(arr[i]);
             }
        }
        return result;
    }



}
