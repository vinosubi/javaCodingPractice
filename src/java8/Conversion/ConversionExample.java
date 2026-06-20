package java8.Conversion;

import java.util.List;
import java.util.stream.Collectors;

public class ConversionExample {
    public static void main(String[] args) {


        // String to char array using toCharArray()
        String str = "Java";
        char[] arr = str.toCharArray();
        for(char ch : arr) {
            System.out.println(ch);
        }

        // J
        //a
        //v
        //a


        // convert char[] to String

        // 1. Using String Constructor
        // String str = new String(charArray);

        char[] arr1 = {'J', 'a', 'v', 'a'};
        String str1 = new String(arr1);
        System.out.println(str1);
        //  Output : Java

          //  2. Using String.valueOf()
        // String str = String.valueOf(charArray);

        char[] arr2 = {'H', 'e', 'l', 'l', 'o'};
        String str2 = String.valueOf(arr2);
        System.out.println(str2);

        // In Java Streams, you can convert a String to characters in multiple ways.
        // str.chars()
        // Returns IntStream
        //Each character becomes ASCII/Unicode integer

        // Example 1 — Print Characters
        String str3 = "Java";
        str3.chars()
                .forEach(c -> System.out.println((char)c));

        // J
        //a
        //v
        //a

        // "Java"
        //   ↓
        //74 97 118 97
        //   ↓ cast to char
        //J a v a

        // Example 2 — Collect Characters into List
        String str4 = "Java";
        List<Character> list = str4.chars()
                .mapToObj(c -> (char)c)
                .collect(Collectors.toList());
        System.out.println(list);

        // Output : [J, a, v, a]

        // chars()
        // Converts string into stream of integers.
        // 74 97 118 97

        // mapToObj()
        //Converts int → Character
        // .mapToObj(c -> (char)c)

        // Count Vowels Using Streams
        String str5 = "education";
        long count = str5.chars()
                .mapToObj(c -> (char)c)
                .filter(ch -> "aeiou".indexOf(ch) != -1)
                .count();
        System.out.println(count);
        // Output : 5



    }
}
