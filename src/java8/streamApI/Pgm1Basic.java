package java8.streamApI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Pgm1Basic {
    public static void main(String[] args) {

        // Example 1 : Print each character of a string using Stream API
        System.out.println("Example 1 : Print each character of a string using Stream API");
        String input = "Hello";
        input.chars()
                .mapToObj(ch -> (char) ch)
                .forEach(System.out::println);
        // Output : H, e, l, l, o

//        chars() → gives numbers (ASCII/Unicode)
//        mapToObj() → converts to characters

        System.out.println();
        System.out.println("------------------------------");


        // Example 2 : Count the number of vowels in a string using Stream API
        System.out.println("Example 2 : Count the number of vowels in a string using Stream API");
        String inputo = "Hello World";
        long count = inputo.chars()
                .mapToObj(ch -> (char) ch)
                .filter(c -> "aeiouAEIOU".indexOf(c) != -1)
                .count();
        System.out.println(count);
        // Output : 3 (e, o, o)

        System.out.println();
        System.out.println("------------------------------");

        //Example 3 : Convert a string to uppercase using Stream API
        System.out.println("Example 3 : Convert a string to uppercase using Stream API");

        String input1 = "hello";
        String result = input1.chars()
                .mapToObj(ch -> (char) ch)
                .map(Character::toUpperCase)
                .map(String::valueOf)
                .collect(Collectors.joining());
        System.out.println(result);
        // Output : HELLO

        //  create list of string and finf minimum length string
        List<String> strings = Arrays.asList("apple", "banana", "kiwi", "grape");
        String minLengthString = strings.stream()
                .min((s1, s2) -> Integer.compare(s1.length(), s2    .length()))
                .orElse("");
        System.out.println(minLengthString);
        // Output : kiwi

        // another way to find minimum length string
        String minLengthString1 = strings.stream()
                .min(Comparator.comparingInt(String::length))
                .orElse("");
        System.out.println(minLengthString1);
        // Output : kiwi

        //another way to find minimum length string
        String minLengthString2 = strings.stream()
                .sorted(Comparator.comparingInt(String::length))
                .findFirst()
                .orElse("");
        System.out.println(minLengthString2);


        System.out.println();
        System.out.println("------------------------------");


        // Example 4 : Sum of numbers in a list
        System.out.println("Example 4 : Sum of numbers in a list");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        int sum = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sum);
        // Output : 15

        System.out.println();
        System.out.println("------------------------------");

        //Example 5 : Filter even numbers from a list and print them
        System.out.println("Example 5 : Filter even numbers from a list and print them");
        List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5, 6);
        numbers1.stream()
                .filter(n -> n % 2 == 0)
                .forEach(System.out::println);
        // Output : 2, 4, 6

        System.out.println();
        System.out.println("------------------------------");

        // Example 6 : Remove duplicate characters from a string
        System.out.println("Example 6 : Remove duplicate characters from a string");

        String input2 = "programming";
        String result2 = input2.chars()
                .mapToObj(ch -> (char) ch)
                .distinct()
                .map(String::valueOf)
                .collect(Collectors.joining());

        System.out.println(result2);
        // Output : progamin

        System.out.println();
        System.out.println("------------------------------");

        // Example 7 : Count frequency of characters
        System.out.println("Example 7 : Count frequency of characters");

        String input3 = "hello";
        Map<Character, Long> freq = input3.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println(freq);
        // Output : {e=1, l=2, h=1, o=1}









    }
}
