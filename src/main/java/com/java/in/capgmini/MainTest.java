package com.java.in.capgmini;

import jakarta.validation.constraints.Max;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MainTest {

    public static void main(String[] args) {
        List<Integer> list = List.of(11,22,33,44,55);

        int maxElement = list.get(0);
          for(int a=1; a< list.size(); a++)
          {

               if (list.get(a) > maxElement)
               {
                   maxElement = list.get(a);
               }

          }
        System.out.println("Max Element from the list is -> " +maxElement);

    }
}
