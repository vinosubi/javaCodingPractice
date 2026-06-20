package java8.Conversion;

import java.util.Arrays;
import java.util.List;

public class ConversionExample2 {
    public static void main(String[] args) {

        //  1. String ↔ int / Integer
        String s = "123";
        int num = Integer.parseInt(s);
        System.out.println(num);
        // Output :  123

        // String → Integer
        String s1 = "123";
        Integer num1 = Integer.valueOf(s1);

        // int → String
        int num2 = 123;
        String s2 = String.valueOf(num2);
        // OR
        String s2_1 = Integer.toString(num2);

        // 2. String ↔ long
        // String → long
        String s3 = "99999";
        long value = Long.parseLong(s3);

        // 2. long → String
        long value1 = 99999L;
        String s4 = String.valueOf(value1);

        // 3. String ↔ double
        // String → double

        String s5 = "12.5";
        double d = Double.parseDouble(s5);

        // double → String
        double d2 = 12.5;
        String s6 = String.valueOf(d2);

        // 4. String ↔ char[]
        // String → char[]
        String s7 = "java";
        char[] arr = s7.toCharArray();
        System.out.println(Arrays.toString(arr));

        String strTest = "programming";
        char[] arrTest = strTest.toCharArray();
        // Now arrTest contains:
        // ['p', 'r', 'o', 'g', 'r', 'a', 'm', 'm', 'i', 'n', 'g']
        // You can access each character using indexes:
        // System.out.println(arrTest[0]); // p
        // System.out.println(arrTest[3]); // g

        //char[] → String
        char[] arr2 = {'j', 'a', 'v', 'a'};
        String s8 = new String(arr2);
        System.out.println(s8);

        // Conversion	                Code
        //  String → char[]	        str.toCharArray()
        //  char[] → String	        new String(arr)

        // Array ↔ List
        String[] arr3 = {"Java", "Python", "Go"};
        List<String> list = Arrays.asList(arr3);
        System.out.println(list);

        // List → Array
        List<String> list2 = Arrays.asList("Java", "Python");
        String[] arr4 = list2.toArray(new String[0]);
        System.out.println(Arrays.toString(arr4));
    }
}
