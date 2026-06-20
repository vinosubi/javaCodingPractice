package java8.streamApI;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class InterviewPractice3 {
    public static void main(String[] args) {

        // Example 1 : Reverse string in java interview question
        System.out.println("Reverse string in java interview question");
        String str = "hello";
        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        System.out.println(reversed);
        // Output : olleh

        System.out.println();

        // Example 2 : Reverse words in sentence
        System.out.println("Reverse words in sentence");
        String sentence = "I love Java";

        String[] words = sentence.split(" ");

        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }

        System.out.println();

        // Output : Java love I

        // Example 3 : Find duplicate characters
        System.out.println("Find duplicate characters in a string");

        String str3 = "programming";
        HashMap<Character, Integer> map3 = new HashMap<>();

        for (char c : str3.toCharArray()) {
            map3.put(c, map3.getOrDefault(c, 0) + 1);
        }

        for (char c : map3.keySet()) {
            if (map3.get(c) > 1) {
                System.out.println(c);
            }
        }

        // output
        // r
        //g
        //m


        // another way
        String strTest1 = "programming";
        Map<Character, Integer> hashmap = new HashMap<>();
        for(char ch :  strTest1.toCharArray())
        {
            hashmap.put(ch, hashmap.getOrDefault(ch, 0) +1);
        }

        hashmap.entrySet()
                .stream()
                .filter(entry -> entry.getValue()>1)
                .forEach(entry -> {
                    System.out.println(entry.getKey() + " = " + entry.getValue());
                });

        // output
        // p = 2
        //a = 2
        //r = 3
        //g = 3
        //i = 2
        //m = 3
        //n = 2
        //o = 2



        // | Method                     | Functional Interface | Parameters |
        //| ------------------              | --------------------          | ----------        |
        //| `Stream.forEach()`    | `Consumer<T>`       |  1                |
        //| `Map.forEach()`        | `BiConsumer<K,V>` |  2                |

        System.out.println();
        // Using Stream API
        System.out.println("Using Stream API to find duplicate characters in a string");

        List<Character> duplicates =
                str3.chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        ))
                        .entrySet()
                        .stream()
                        .filter(entry -> entry.getValue() > 1)
                        .map(Map.Entry::getKey)
                        .toList();

        System.out.println(duplicates);

        // Output : [r, g, m]

        System.out.println();
        // Example 4 : First non-repeated character java
        System.out.println("First non-repeated character java");

        String str4 = "programming";

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char c : str4.toCharArray()) {

            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {

            if (entry.getValue() == 1) {
                System.out.println(entry.getKey());
                break;
            }
        }

        // Output : p
        System.out.println();

            // Using Stream API
        System.out.println("Using Stream API to find first non-repeated character in a string");

        Character result =
                str4.chars()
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

        // Output : p

        System.out.println();
        // Example 5 : Check anagram
        System.out.println("Example 5 : Check anagram");

        String str1 = "listen";
        String str2 = "silent";

        // Convert to lowercase
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        // Convert strings to char arrays
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        // Sort arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // Compare arrays
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }

        // Output : Anagram


        System.out.println();
        // Example 6 : Check palindrome
        System.out.println("Example 6 : Check palindrome");

        String str6 = "madam";
        String reversed6 = "";

        // Reverse string
        for (int i = str6.length() - 1; i >= 0; i--) {
            reversed6 += str6.charAt(i);
        }

        // Compare original and reversed
        if (str6.equals(reversed6)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        // Output : Palindrome


        // another Way
        String strPal = "madam";
        boolean isPalindrome = true;
        for (int i = 0; i < strPal.length() / 2; i++) {
            if (strPal.charAt(i) != strPal.charAt(strPal.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }
        System.out.println(isPalindrome);

        // Output : true

        System.out.println();
        // Remove whitespace
        System.out.println("Remove whitespace from a string");

        // 1. replace(" ", "")
        // Removes only normal spaces. It won't remove tabs, newlines, or multiple spaces.

        // 2. replaceAll("\\s+", "")
        // Removes all types of whitespace (spaces, tabs, newlines) and handles multiple consecutive whitespace characters.


        // Example 1 : Using replace() to remove spaces
        String str7 = "Java is fun";
        str7 = str7.replace(" ", "");
        System.out.println(str7);
        // output : Javaisfun

        // Example 2 : Using replaceAll() to remove all whitespace
        String str8 = "Java\tis fun\nWelcome";
        str8 = str8.replaceAll("\\s+", "");
        System.out.println(str8);
        // output : JavaisfunWelcome


        // Example 3 // Remove Special Characters
        String str9 = "Java@123!!";
        String result9 = str9.replaceAll("[^a-zA-Z0-9]", "");
        System.out.println(result9);
        // Output : Java123

        // ^ inside []
        // Inside square brackets, ^ means NOT.
        // means:
        // anything that is NOT a letter or number

        // you can also think of it like a filter:
        //✅ Keep:
        //ABC
        //abc
        //123

        //❌ Remove:
        //spaces
        //@ # ! %
        //symbols

        // If you want to allow spaces also, include a space inside the regex.
        String result11 = str.replaceAll("[^a-zA-Z0-9 ]", "");
        // Notice the space before ].


        // swap string without using third variable
        String a = "Hello";
        String b = "World";

        System.out.println("Before Swap:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // Swap without third variable
        a = a + b;
        b = a.substring(0, a.length() - b.length());
        a = a.substring(b.length());

        System.out.println("\nAfter Swap:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);



        // Find Common Characters Between Two Strings

        String s1 = "java";
        String s2 = "javascript";

        System.out.println("Common characters are:");

        for (int i = 0; i <= s1.length(); i++) {
            char ch = s1.charAt(i);

            // check character exists in s2
            if (s2.indexOf(ch) != -1) {
                System.out.println(ch);
            }
        }

        // Easy Logic
        // Take each letter from first string
        //↓
        //Check if it exists in second string
        //↓
        //If yes → print it







        /* End */

    }
}
