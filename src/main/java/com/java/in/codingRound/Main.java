package com.java.in.codingRound;

/* Save this in a file called Main.java to compile and test it */

/* Do not add a package declaration */
import java.util.*;
import java.io.*;

/* DO NOT CHANGE ANYTHING ABOVE THIS LINE */
/* You may add any imports here, if you wish, but only from the
   standard library */

/* Do not add a namespace declaration */

public class Main {
    public static List<String> processData(ArrayList<String> lines) {
        List<String> retVal = new ArrayList<String>();

        Map<String, List<Integer>> roomTypesToPrices = new HashMap<>();

        Map<String, Map<Integer, List<String>>> roomTypeToPriceToCustomers = new HashMap<>();

        for (String line : lines)
        {
            String[] parts = line.split(",\\s*");
            if (parts.length != 6)
            {
                continue;
            }
            String customer = parts[0];
            String roomType = parts[3];
            String priceStr = parts[4].replaceAll("[^0-9]","");
            int price = Integer.parseInt(priceStr);

            roomTypesToPrices.computeIfAbsent(roomType, k-> new ArrayList<>()).add(price);

            roomTypeToPriceToCustomers.computeIfAbsent(roomType, k-> new HashMap<>())
                    .computeIfAbsent(price, k-> new ArrayList<>()).add(customer);


        }

        for(String roomType : roomTypesToPrices.keySet())
        {
            List<Integer> prices = roomTypesToPrices.get(roomType);
            if(prices == null || prices.isEmpty())
            {
                continue;
            }
            int maxPrice = Collections.max(prices);
            int minPrice = Collections.min(prices);

            if (minPrice < maxPrice)
            {
                Map<Integer, List<String>> priceToCustomers = roomTypeToPriceToCustomers.get(roomType);
                List<String> customersAtMinPrice = priceToCustomers.get(minPrice);
                if(customersAtMinPrice != null)
                {
                    for (String cust : customersAtMinPrice)
                    {
                        if (!retVal.contains(cust))
                        {
                            retVal.add(cust);
                        }
                    }
                }
            }
        }
        return retVal;
    }

    public static void main (String[] args) {
        ArrayList<String> inputData = new ArrayList<String>();
        String line;
        Scanner in = new Scanner(System.in);
        while(in.hasNextLine())
            inputData.add(in.nextLine());
        List<String> retVal = processData(inputData);
        PrintWriter output = new PrintWriter(System.out);
        for(String str: retVal)
            output.println(str);
        output.close();
    }
}