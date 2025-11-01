package com.java.in.code_practice;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Occourances_In_String {
    public static void main(String[] args) {

        String str="AAAaBBBbCCCc";

        Map<String,Long> result = Arrays.stream(str.split(""))
                .collect(Collectors.groupingBy(s->s, TreeMap::new, Collectors.counting()));
        System.out.println(result);
    }
}
