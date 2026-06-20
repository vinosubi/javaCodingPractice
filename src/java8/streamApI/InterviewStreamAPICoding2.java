package java8.streamApI;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class InterviewStreamAPICoding2 {
    public static void main(String[] args) {

        // Find the odd and even number from the give list using stream API
        System.out.println("Find the odd and even number from the give list using stream API");

        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35);

        // Even numbers
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        // Odd numbers
        List<Integer> oddNumbers = numbers.stream()
                .filter(n -> n % 2 != 0)
                .collect(Collectors.toList());

        System.out.println("Even Numbers: " + evenNumbers);
        System.out.println("Odd Numbers: " + oddNumbers);

        // OUTPUT :
        // Even Numbers: [10, 20, 30]
        // Odd Numbers: [15, 25, 35]

        System.out.println();
        System.out.println("------------------------------");
        // Another way to find odd and even numbers using partitioningBy
        System.out.println("Another way to find odd and even numbers using partitioningBy");
        Map<Boolean, List<Integer>> result = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println("Even Numbers: " + result.get(true));
        System.out.println("Odd Numbers: " + result.get(false));

            // OUTPUT :
            // Even Numbers: [10, 20, 30]
            // Odd Numbers: [15, 25, 35]


        System.out.println();
        System.out.println("------------------------------");
        // How do you get distinct characters and their count in a string in Java
        System.out.println("How do you get distinct characters and their count in a string in Java");

        String input = "hello world";
        Map<Character, Long> charCount = input.chars()
                .mapToObj(ch -> (char) ch)
                .filter(c -> c != ' ') // Exclude spaces
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));


        //without stream API
        String input1 = "programming";

        Map<Character, Integer> map = new HashMap<>();
        char[] chars = input1.toCharArray();

        // Count occurrences
        for (char c : chars) {
            if (map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }
        }

        // Print duplicates
        System.out.println("Duplicate characters:");
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey());
            }
        }

        // output :
        // Duplicate characters:
        // r
        // o
        // g
        // m


        System.out.println();
        System.out.println("------------------------------");
        System.out.println("Find largest array using java 8");
        // Find largest array using java 8



    }
}
