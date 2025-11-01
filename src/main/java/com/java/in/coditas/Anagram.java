package com.java.in.coditas;

import org.w3c.dom.stylesheets.LinkStyle;

import java.util.*;

public class Anagram {

    //["eat","tea","tan","ate","nat","bat"]
    //[["eat","tea","ate"],["tan","nat"],["bat"]]
    public static void main(String[] args) {
        String[] input = {"eat","tea","tan","ate","nat","bat"};

        List<List<String>> groupList = groupAnagram(input);
        System.out.println("Anagram final output -> " + groupList);
    }

    public static List<List<String>> groupAnagram(String[] str)
    {
        if(str == null || str.length == 0)
        {
            return new ArrayList<>();
        }

        Map<String, List<String>> map =new HashMap<>();
        for (String s : str)
        {
           char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String keys = new String(chars);

            map.computeIfAbsent(keys, k -> new ArrayList<>()).add(s);
        }
        return  new ArrayList<>(map.values());
    }
}
