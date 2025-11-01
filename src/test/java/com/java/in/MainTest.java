//package com.java.in;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//
//import static org.hibernate.validator.internal.util.Contracts.assertTrue;
//
//import com.java.in.codingRound.Main;
//import com.java.in.codingRound.Test;
//import org.junit.Assert.asertEquals;
//
//public class MainTest {
//
//    @Test
//    public void testSampleInput()
//    {
//        ArrayList<String> input = new ArrayList<>(Arrays.asList(
//                "Arjun Sharma, MakeMyTrip, 1, Deluxe Room, Rs 8500, Cash",
//                "Priya Nair, Booking.com, 1, Executive Suite, Rs 15000, Credit Card",
//                "Arjun Sharma, Agoda, 3, Standard Room, Rs 7500, Cash",
//                "Kavya Reddy, Expedia, 4, Superior Room, Rs 6000, Credit Card",
//                "Rajesh Kumar, MakeMyTrip, 5, Executive Suite, Rs 6500, Credit Card",
//                "Vikram Joshi, Booking.com, 10, Presidential Suite, Rs 25000, Credit Card",
//                "Arjun Sharma, Expedia, 21, Deluxe Room, Rs 6500, Credit Card",
//                "Arjun Sharma, MakeMyTrip, 22, Standard Room, Rs 7500, UPI",
//                "Anita Reddy, Agoda, 23, Superior Room, Rs 7000, Cash",
//                "Kavya Reddy, Booking.com, 24, Executive Suite, Rs 8000, UPI",
//                "Priya Nair, Expedia, 25, Superior Room, Rs 7500, UPI"
//        ));
//
//        List<String> result = Main.processData(input);
//        List<String> expected = Arrays.asList("Rajesh Kumar", "Arjun Sharma","Kavya Reddy");
//
//       assertEquals(expected, result);
//    }
//
//    @Test
//    public void testForNoDiscount()
//    {
//        ArrayList<String> input = new ArrayList<>(Arrays.asList(
//                "A, site 1, Delux Room, Rs 1000, Cash",
//                "B, site 2, Delux Room, Rs 1000, Cash",
//                "C, site 3, Delux Room, Rs 1000, Cash"
//        ));
//
//        List<String> result = Main.processData(input);
//        assertTrue(result.isEmpty());
//
//    }
//
//    @Test
//    public void testMultipleLowestPriceBookings()
//    {
//        ArrayList<String> input = new ArrayList<>(Arrays.asList(
//                "A, site 1, Delux Room, Rs 2000, Cash",
//                "B, site 2, Delux Room, Rs 1000, Cash",
//                "C, site 3, Delux Room, Rs 1000, Cash"
//        ));
//
//        List<String> result = Main.processData(input);
//        List<String> expected = Arrays.asList("B","C");
//        assertEquals(expected, result);
//
//    }
//
//    @Test
//    public void testingForEmptyInput()
//    {
//
//        ArrayList<String> input = new ArrayList<>();
//        List<String> result = Main.processData(input);
//        assertTrue(result.isEmpty());
//
//    }
//
//    @Test
//    public void testingForInvalidInputLines()
//    {
//
//        ArrayList<String> input = new ArrayList<>(Arrays.asList(
//                "Invalid Line",
//                "Another Bad Line",
//                "Next Another"
//        ));
//        List<String> result = Main.processData(input);
//        assertTrue(result.isEmpty());
//
//    }
//
//
//
//
//
//}
