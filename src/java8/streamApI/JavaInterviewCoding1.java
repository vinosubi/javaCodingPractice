package java8.streamApI;

import java.lang.reflect.Array;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class JavaInterviewCoding1 {
    public static void main(String[] args) {

        //Find largest array using java 8
        System.out.println("Find largest array using java 8");
        int[] arr = {10, 25, 5, 40, 15};
        OptionalInt maxValueArray= Arrays.stream(arr).max();
        if(maxValueArray.isPresent()) {
            System.out.println("Largest value in the array: " + maxValueArray.getAsInt());
        } else {
            System.out.println("Array is empty.");
        }

        System.out.println();
        List<Integer> numbers = Arrays.asList(10, 20, 5, 30);
        Optional<Integer> max = numbers.stream()
                .max(Integer::compareTo);
        System.out.println(max.get() + " is the maximum number in the list");


        System.out.println();
        System.out.println("------------------------------");
        // Find second largest array using java 8
        System.out.println("Find second largest array using java 8");

        int[] arr1 = {10, 25, 40, 40, 15, 25};

        OptionalInt secondLargest = Arrays.stream(arr1)
                .distinct()
                .boxed()
                .sorted((a, b) -> b - a) // descending
                .skip(1)
                .mapToInt(Integer::intValue)
                .findFirst();

        if (secondLargest.isPresent()) {
            System.out.println("Second Largest: " + secondLargest.getAsInt());
        } else {
            System.out.println("Not enough elements");
        }

        System.out.println();
        System.out.println("------------------------------");
        //Remove duplicate values from array using java 8

        System.out.println("Remove duplicate values from array using java 8");
        int[] arr2 = {10, 20, 10, 30, 20, 40};
        int[] result = Arrays.stream(arr2)
                .distinct()
                .toArray();
        System.out.println(Arrays.toString(result));

         // toArray() → converts back to array
        // Arrays.stream(arr) → converts to stream


        System.out.println();
        System.out.println("Using Set (Alternative");
        // Using Set (Alternative)

        Set<Integer> set = new LinkedHashSet<>();
        Arrays.stream(arr2).forEach(set::add);
        System.out.println(set);

        System.out.println();
        System.out.println("Using List (Alternative)");
        // Using List (Alternative)
        int[] arr3 = {10, 20, 10, 30, 20, 40};

        List<Integer> list = Arrays.stream(arr3)
                .boxed()
                .distinct()
                .collect(Collectors.toList());
        System.out.println(list);

        // boxed() converts a primitive stream into an object stream
//        Simple meaning:
//        int → Integer
//        double → Double
//        IntStream → Stream<Integer>


        System.out.println();
        System.out.println("------------------------------");
        // Print duplicate values from array using java 8
        System.out.println("Print duplicate values from array using java 8");

        // Using Set
        System.out.println("Using Set");
        int[] arr4 = {10, 20, 10, 30, 20, 40};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();
        Arrays.stream(arr4).forEach(num -> {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        });

        // Using groupingBy
        System.out.println();
        System.out.println("Using groupingBy");

        List<Integer> duplicates2 = Arrays.stream(arr4)
                .boxed()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println("Duplicates: " + duplicates2);

        // using List instead instead of array
        System.out.println();
        System.out.println("Using List instead of array");
        List<Integer> list2 = Arrays.asList(10, 20, 10, 30, 20, 40);

        Set<Integer> seen1 = new HashSet<>();
        Set<Integer> duplicates1 = new HashSet<>();

        list2.forEach(num -> {
            if (!seen1.add(num)) {
                duplicates1.add(num);
            }
        });
        System.out.println("Duplicates: " + duplicates1);

        //Using groupingBy with List
        System.out.println();
        System.out.println("Using groupingBy with List");

        List<Integer> duplicates4 = list2.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println("Duplicates: " + duplicates4);

        System.out.println();
        System.out.println("------------------------------");
        //Print repeat values from array using java 8
        System.out.println("Print repeat values from array using java 8");

        int[] arr5 = {10, 20, 10, 30, 20, 40};
        Set<Integer> seen5 = new HashSet<>();
        Set<Integer> duplicates5 = new HashSet<>();
        Arrays.stream(arr5).forEach(num -> {
            if (!seen5.add(num)) {
                duplicates5.add(num);
            }
        });
        System.out.println("Duplicates: " + duplicates5);

        System.out.println();
        System.out.println("Using groupingBy");
        int[] arr7 = {10, 20, 10, 30, 20, 40};

        List<Integer> duplicates7 = Arrays.stream(arr7)
                .boxed()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println("Duplicates: " + duplicates7);

        System.out.println();
        System.out.println("------------------------------");
        // Print non repeat values array using java 8
        System.out.println("Print non repeat values array using java 8");

        int[] arr9 = {10, 20, 10, 30, 20, 40};
        Map<Integer, Long> freq = Arrays.stream(arr9)
                .mapToObj(i -> i) // minimal conversion (no boxed())
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));
        Arrays.stream(arr9)
                .filter(num -> freq.get(num) == 1)
                .forEach(System.out::println);


        // Using List instead of array
        System.out.println();
        System.out.println("Using List instead of array");
        List<Integer> list4 = Arrays.asList(10, 20, 10, 30, 20, 40);

        List<Integer> nonRepeating = list4.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .toList();

        System.out.println("Non-Repeating: " + nonRepeating);

        System.out.println();
        System.out.println("-------------------------------");
        // Write a Java program to reverse an array using java 8
        System.out.println("Write a Java program to reverse an array using java 8");

        int[] arr10 = {10, 20, 30, 40, 50};
        int[] reversed = IntStream.rangeClosed(1, arr10.length)
                .map(i -> arr10[arr10.length - i])
                .toArray();
        System.out.println(Arrays.toString(reversed));

        // using core java
        int left = 0, right = arr10.length - 1;
        while (left < right) {
            int temp = arr10[left];
            arr10[left] = arr10[right];
            arr10[right] = temp;

            left++;
            right--;
        }
        System.out.println(Arrays.toString(arr10));

    }
}
