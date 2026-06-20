package java8.StringMethods;

public class SubStringExample1 {

    public static void main(String[] args) {

        // In Java, substring() is used to extract part of a string.

        // 1. substring(beginIndex)
        // String substring(int beginIndex)
        // Extracts from beginIndex to end of string.

        String str = "HelloWorld";
        String result = str.substring(5);
        System.out.println(result);

        // Output :  World

        // H e l l o W o r l d
        // 0 1 2 3 4 5 6 7 8 9
        // Starts from index 5.

        // 2. substring(beginIndex, endIndex)
        // Starts at beginIndex
        // Ends before endIndex

        String str2 = "HelloWorld";
        String result2= str2.substring(0, 5);
        System.out.println(result2);

        // Outout : Hello

        // Because:
        //
        // start = 0
        // end = 5 (5 not included)

        // Important Rule
        // start index included
        // end index excluded

        String str3 = "JavaProgramming";
        System.out.println(str3.substring(4, 11));

        // Output : Program
        //  J a v a P r o g r a m m i n g
        // 0 1 2 3 4 5 6 7 8 9 10...

        // Get first 3 characters
        String str4 = "Vinoth";
        System.out.println(str4.substring(0, 3));
        // Output : Vin

        // Get last 4 characters
        String str5 = "Developer";
        System.out.println(str.substring(str5.length() - 4));
        // Output :  oper

        // Remove first character
        String str6 = "Java";
        System.out.println(str6.substring(1));
        // Output : ava

        // Extract file extension
        String file = "test.java";
        String ext = file.substring(file.indexOf(".") + 1);
        System.out.println(ext);
        // Output : java

        // t e s t . j a v a
        // 0 1 2 3 4 5 6 7 8

        // test.java
        //    ↑
        // indexOf(".") = 4
        //
        //4 + 1 = 5
        //
        //substring(5)
        //     ↓
        //    java
    }
}
