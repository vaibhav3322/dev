package com.java.in.interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class OccourancesInString {

    public static void main(String[] args) {

        String str = "Java is a programming language, and Java is also platform-independent because Java runs on any operating system with the JVM";


        TreeMap<String, Long> list = Arrays.stream(str.split(""))
                .collect(Collectors.groupingBy( s -> s, TreeMap::new, Collectors.counting()));

        System.out.println(list);

        // How to find the longest word in the string?

        String longest =Arrays.stream(str.split(" "))
                .max(Comparator.comparingInt(String::length))
                .orElse("");
        System.out.println("Longest word in string -> "+longest);

        //Reverse each word of the string individually.
        String reverseWordsIndividually = Arrays.stream(str.split(" "))
                .map(words -> new StringBuilder(words).reverse().toString())
                .collect(Collectors.joining(" "));
        System.out.println("reverse of words individually -> " +reverseWordsIndividually);

    }
}
