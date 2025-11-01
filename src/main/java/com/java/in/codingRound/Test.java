package com.java.in.codingRound;

import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {

    public static void main(String[] args) {

        String firstName = null;
        String lastName = "";
        String middle = "Kumar";

        // full name
        String fullName = Stream.of(firstName,middle,lastName)
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.joining(" "));
        System.out.println("Full name of the candidate -> " +fullName);
    }

   // public List<Employee> findByOrganization(String organization);

}
