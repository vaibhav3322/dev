package com.java.in.programming;

import ch.qos.logback.core.net.SyslogOutputStream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class String_Scenarios {

    public static void main(String[] args) {

        String str = "Java is a programming language, and Java is also platform-independent because Java runs on any operating system with the JVM";


        // 1.  count the number of times "Java" appears in the string?

        long count = Arrays.stream(str.split(" "))
                .filter(word -> word.equals("Java"))
                .count();
        System.out.println("Java count -> "+count);

        System.out.println("============================================================");
        // 2.How to replace all instances of "Java" with "Python"

        String replaceWithPython = str.replaceAll("Java","Python");
        System.out.println("Final String with Python -> "+replaceWithPython);
        System.out.println("============================================================");

        // 3. How to split the string into words and print each word separately?

        String[] separateWord = str.split(" ");
        Arrays.stream(separateWord).forEach(System.out::println);
        System.out.println("============================================================");

        // 4.How to find the frequency of each word or character?
        Map<String, Long> wordFrequency = Arrays.stream(str.split(""))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println("Words Frequency -> " +wordFrequency);
        System.out.println("============================================================");


        // 6.How to reverse each word individually?

        String reverse = Arrays.stream(str.split(" "))
                .map(word -> new StringBuilder(word).reverse().toString())
                .collect(Collectors.joining(" "));

        System.out.println("Reverse each word individually -> " +reverse);
        System.out.println("============================================================");

        // 7.How to check if the string contains the word “JVM”?

        Boolean containsElement = str.contains("JVM");

        System.out.println("String contains JVM -> " +containsElement);
        System.out.println("============================================================");
        // 8.How to find the longest word in the string?

        String longestWord = Arrays.stream(str.split(" "))
                .max(Comparator.comparingLong(String::length)).orElse("");

        System.out.println("Longest word in String is -> "+longestWord);
        System.out.println("============================================================");
        // 9.How to check if the string starts with “Java” and ends with “JVM”?
        Boolean starting = str.startsWith("Java");

        System.out.println("String Starts with -> "+starting);

        Boolean ending = str.endsWith("JVM");
        System.out.println("String Starts with -> "+ending);
        // 10.
    }
}
