package java8.streamApI;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class InterviewPractice2 {
    public static void main(String[] args) {


        // Example 1 : Find duplicate elements in array
        System.out.println("Example 1 : Find duplicate elements in array");

        int[] arr = {1, 2, 3, 2, 4, 5, 1, 6, 3};

        Set<Integer> duplicates =
                Arrays.stream(arr)
                        .boxed()
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        ))
                        .entrySet()
                        .stream()
                        .filter(entry -> entry.getValue() > 1)
                        .map(Map.Entry::getKey)
                        .collect(Collectors.toSet());

        System.out.println("Duplicate elements: " + duplicates);
        // Output : Duplicate elements: [1, 2, 3]


        System.out.println();

        // Example 2 : Find unique elements

        //“Unique elements” can mean 2 things in interviews:
        //
        //Distinct elements → remove duplicates
        //Example: [1,2,2,3,1] → [1,2,3]
        //Non-repeated elements → elements appearing only once
        //Example: [1,2,2,3,1,4] → [3,4]

        System.out.println("Example 2 : Find unique elements in array using Java 8 Stream");

        // Distinct elements (remove duplicates)
        int[] arr1 = {1, 2, 3, 2, 4, 1, 5};

        List<Integer> unique =
                Arrays.stream(arr1)
                        .distinct()
                        .boxed()
                        .collect(Collectors.toList());

        System.out.println(unique);
        // Output : [1, 2, 3, 4, 5]

        // Non-repeated elements (appears only once)
        int[] arr2 = {1, 2, 3, 2, 4, 1, 5};

        List<Integer> unique2 =
                Arrays.stream(arr2)
                        .boxed()
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        ))
                        .entrySet()
                        .stream()
                        .filter(entry -> entry.getValue() == 1)
                        .map(Map.Entry::getKey)
                        .collect(Collectors.toList());

        System.out.println(unique);
        // Output : [3, 4, 5]

        System.out.println();

         // Example 3 : Find the first non-repeated character in a string using Java 8 Stream
        System.out.println("Example 3 : Find the first non-repeated character in a string using Java 8 Stream");

        int[] arr3 = {1, 2, 3, 2, 1, 4, 5};

        Integer firstNonRepeated =
                Arrays.stream(arr3)
                        .boxed()
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                LinkedHashMap::new,
                                Collectors.counting()
                        ))
                        .entrySet()
                        .stream()
                        .filter(entry -> entry.getValue() == 1)
                        .map(Map.Entry::getKey)
                        .findFirst()
                        .orElse(null);

        System.out.println("First non-repeated element: "
                + firstNonRepeated);

        // Output : First non-repeated element: 3

        System.out.println();

        // String Character Example
        String str = "aabbcdde";

        Character result =
                str.chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                LinkedHashMap::new,
                                Collectors.counting()
                        ))
                        .entrySet()
                        .stream()
                        .filter(entry -> entry.getValue() == 1)
                        .map(Map.Entry::getKey)
                        .findFirst()
                        .orElse(null);

        System.out.println(result);
        //  Output : c


        System.out.println();
        // Find Max / Min Number using Java 8 Streams
        //
        //I’ll show examples for:
        //
        //  1.Array
        //  2.List
        //  3.Map Entry
        //  4.List of Objects
        //
        //with both max and min.

         // Example 4 : Max / Min from Array

        int[] arr4 = {10, 40, 5, 90, 25};

        int max = Arrays.stream(arr4)
                .max()
                .getAsInt();

        int min = Arrays.stream(arr4)
                .min()
                .getAsInt();

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);

        // Output :
        //          Max: 90
        //          Min: 5

        // Max / Min from List
        List<Integer> list =
                Arrays.asList(20, 5, 70, 15, 100);

        int maxT2 = list.stream()
                .max(Integer::compare)
                .get();

        int minT2 = list.stream()
                .min(Integer::compare)
                .get();

        System.out.println("Max: " + maxT2);
        System.out.println("Min: " + minT2);

        // Output :
        //          Max: 100
        //          Min: 5

        System.out.println();

        // Max / Min from Map Entry

        Map<String, Integer> map = new HashMap<>();

        map.put("Java", 95);
        map.put("Python", 85);
        map.put("C", 75);

        // Max Entry
        Map.Entry<String, Integer> maxEntry =
                map.entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .get();

        // Min Entry
        Map.Entry<String, Integer> minEntry =
                map.entrySet()
                        .stream()
                        .min(Map.Entry.comparingByValue())
                        .get();

        System.out.println("Max: " + maxEntry);
        System.out.println("Min: " + minEntry);

        // Output :
        // Max: Java=95
        // Min: C=75

        // Max / Min from List of Objects

        List<EmployeeBasic> employees = Arrays.asList(

                new EmployeeBasic(1, "Vinoth", 30000),
                new EmployeeBasic(2, "Kumar", 50000),
                new EmployeeBasic(3, "Anu", 25000)
        );

        EmployeeBasic maxSalaryEmployee =
                employees.stream()
                        .max(Comparator.comparing(
                                EmployeeBasic::getSalary
                        ))
                        .get();

        EmployeeBasic minSalaryEmployee =
                employees.stream()
                        .min(Comparator.comparing(
                                EmployeeBasic::getSalary
                        ))
                        .get();

        System.out.println("Max Salary: "
                + maxSalaryEmployee);

        System.out.println("Min Salary: "
                + minSalaryEmployee);


        System.out.println();
        // Example 5 : Partition Even and Odd Numbers
        System.out.println("Example 5 : Partition Even and Odd Numbers");
        List<Integer> numbers =
                Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        Map<Boolean, List<Integer>> result5 =
                numbers.stream()
                        .collect(Collectors.partitioningBy(
                                n -> n % 2 == 0
                        ));

        System.out.println(result5);

    }
}
