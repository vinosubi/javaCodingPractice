package java8.StringMethods;

public class ReplaceExample1 {
    public static void main(String[] args) {

        // In Java, replace() is used to replace characters or strings with new values.

        // 1. Replace character
        // String replace(char oldChar, char newChar)

        // 2. Replace string
        // String replace(CharSequence target, CharSequence replacement)

        // Important Point
        //replace() does NOT modify original string.
       //It returns a NEW string because String is immutable.


        // Example 1 — Replace Character
        String str = "Java";
        String result = str.replace('a', 'x');
        System.out.println(result);
        // Output :  Jxvx

        // Example 2 — Replace String
        String str2 = "I like Java";
        String result2= str2.replace("Java", "Python");
        System.out.println(result2);
        // Output :  I like Python

        // Example 3 — Replace All Spaces

        String str3 = "Hello World Java";
        String result3 = str3.replace(" ", "");
        System.out.println(result3);
        // Output : HelloWorldJava

        // Example 4 — Replace Multiple Occurrences

        String str4 = "banana";
        String result4 = str4.replace("a", "*");
        System.out.println(result4);
        // Output : b*n*n*

        // Example 5 — Replace Dots in File Name

        String file5 = "test.java";
        String result5 = file5.replace(".", "-");
        System.out.println(result5);
        // Output : test-java

        // Example 6 — Replace Special Characters

        String phone = "987-654-3210";
        String result6 = phone.replace("-", "");
        System.out.println(result6);
        // Output : 9876543210


        // Original String Not Changed

        String str7 = "Java";
        str7.replace('a', 'x');
        System.out.println(str7);
        // Output : Java

        // Because result was not stored.
        // Correct way:
        String str8 = null;
        str8 = str.replace('a', 'x');


        // replace() vs replaceAll()
        // replace()    ->    normal text replacement
        // replaceAll()  ->  regex replacement

        // replace() Example

        String str9 = "a.b.c";
        System.out.println(str9.replace(".", "-"));
        // Output : a-b-c

        // replaceAll() Example

        String str10 = "a.b.c";
        System.out.println(str10.replaceAll(".", "-"));
        // Output : -----

        // Why?
        // Because in regex:
        // . = any character
        // So every character replaced.

        // Correct regex version:
        str10.replaceAll("\\.", "-");
        // Output : a-b-c

        // Remove vowels
        String str12 = "education";
        String result12 = str12.replaceAll("[aeiou]", "");
        System.out.println(result12);
        // Output : dctn

    }
}
