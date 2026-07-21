package java8.streamApI;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class JavaInterviewCoding2 {
    public static void main(String[] args) {

        // How do you reverse a given string in java?
        System.out.println("How do you reverse a given string in java?");

        // Using StringBuilder
        System.out.println("Using StringBuilder");
        String input = "hello";

        String reversed = new StringBuilder(input)
                .reverse()
                .toString();
        System.out.println(reversed);

        System.out.println();
        // Using Loop (Manual Logic)
        System.out.println("Using Loop (Manual Logic)");
        String input1 = "hello";
        String reversed1 = "";
        for (int i = input1.length() - 1; i >= 0; i--) {
            reversed1 += input1.charAt(i);
        }
        System.out.println(reversed1); // olleh

        System.out.println();
        // How do you print duplicate characters from a string in java?
        System.out.println("How do you print duplicate characters from a string in java?");

        String input3 = "programming";
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : input3.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        // Print duplicates
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey());
            }
        }

        // using java stream APi
        System.out.println("using java stream APi");
        System.out.println();
        Map<Character, Long> map1 = input3.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));
        map1.entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .forEach(e -> System.out.println(e.getKey()));


        System.out.println();
          // Print only unique character from given string (or)
        // remove the duplicate character from String
        System.out.println("Print only unique character from given string (or)");
        System.out.println("remove the duplicate character from String");
        String input4 = "programming";

        Map<Character, Integer> map2 = new HashMap<>();

        for (char ch : input4.toCharArray()) {
            map2.put(ch, map2.getOrDefault(ch, 0) + 1);
        }
        for (char ch : input.toCharArray()) {
            if (map2.get(ch) == 1) {
                System.out.print(ch);
            }
        }

        System.out.println();
        System.out.println("-------------------------------");
        System.out.println("swap two strings in Java without using a third variable");

        String a = "Hello";
        String b = "World";

        System.out.println("Before Swap:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        a = a + b;
        b = a.substring(0, a.length() - b.length());
        a = a.substring(b.length());

        System.out.println("\nAfter Swap:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);


        System.out.println();
        System.out.println("-------------------------------");
        // How do you check if two strings are anagrams of each other in java?
        System.out.println("How do you check if two strings are anagrams of each other in java?");

        String s1 = "listen";
        String s2 = "silent";

        if (s1.length() != s2.length()) {
            System.out.println("Not Anagram");
            return;
        }

        Map<Character, Integer> map3 = new HashMap<>();

        for (char ch : s1.toCharArray()) {
            map3.put(ch, map3.getOrDefault(ch, 0) + 1);
        }
        for (char ch : s2.toCharArray()) {
            if (!map3.containsKey(ch)) {
                System.out.println("Not Anagram");
                return;
            }
            map3.put(ch, map.get(ch) - 1);
        }
        System.out.println("Anagram");


        System.out.println();
        System.out.println("--------------------------------");
        // How do you print the first non-repeated character from a string?
        System.out.println("How do you print the first non-repeated character from a string?");

        String input5 = "programming";

        Map<Character, Integer> map5 = new LinkedHashMap<>();

        // Count frequency
        for (char ch : input5.toCharArray()) {
            map5.put(ch, map5.getOrDefault(ch, 0) + 1);
        }

        // Find first non-repeated
        for (Map.Entry<Character, Integer> entry : map5.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println(entry.getKey());
                break;
            }
        }

        System.out.println();
        // using java stream API
        System.out.println("using java stream API");
        Map<Character, Long> map6 = input5.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new, // maintain insertion order
                        Collectors.counting()
                ));
        map6.entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .findFirst()
                .ifPresent(e -> System.out.println(e.getKey()));


        System.out.println();
        System.out.println("--------------------------------");
        // How do you reverse words in a given sentence without using any library method?
        System.out.println("How do you reverse words in a given sentence without using any library method?");

        String input6 = "I love java";
        String result6 = "";
        String word6 = "";

        for (int i = input6.length() - 1; i >= 0; i--) {
            char ch = input6.charAt(i);

            if (ch != ' ') {
                word6 = ch + word6;   // build word
            } else {
                result6 += word6 + " ";
                word6 = "";
            }
        }

        result6 += word6; // last word

        System.out.println(result6); // java love I

        System.out.println();
        System.out.println("--------------------------------");
        // How to find the maximum occurring character in given String?
        System.out.println("How to find the maximum occurring character in given String?");

        String input7 = "programming";

        Map<Character, Integer> map7 = new HashMap<>();

        // Count frequency
        for (char ch : input7.toCharArray()) {
            map7.put(ch, map7.getOrDefault(ch, 0) + 1);
        }

        char maxChar = ' ';
        int maxCount = 0;

        // Find max occurring character
        for (Map.Entry<Character, Integer> entry : map7.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxChar = entry.getKey();
            }
        }
        System.out.println(maxChar + " -> " + maxCount);



    }
}
