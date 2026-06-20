package java8.StringMethods;

public class IndexOfExample1 {

    public static void main(String[] args) {

        // In Java, indexOf() is used to find the position (index) of a character or string.

        // 1. Find character
       // int indexOf(char ch)

        String str = "Java";
        System.out.println(str.indexOf('a'));

        // output : 1
        // Because first 'a' is at index 1.

        // 2. Find string
        // int indexOf(String str)
        String text = "Hello World";
        System.out.println(text.indexOf("World"));
        // Output : 6

        // “Find where the word "World" starts inside the string.”
        // World starts at position 6.

        // Simple definition
        //indexOf() → finds the starting position of text
        //If the text is not found, it returns -1


        // 3. Start searching from specific index
        // int indexOf(String str, int fromIndex)

        String str2 = "Java is Java";
        System.out.println(str2.indexOf("Java", 5));
        // Output : 8

        // Characters :   J  a  v  a     i  s     J  a  v  a
        //Index      :      0  1  2  3  4  5  6  7  8  9 10 11

        // starts searching from index 5 and finds "Java" at index 8.


        // 4. Character with starting index
        // int indexOf(char ch, int fromIndex)

        String str3 = "banana";
        System.out.println(str3.indexOf('a', 2));
        // Output : 3

        // Search starts from index 2.

        // Characters :  b  a  n  a  n  a
        //Index          :  0  1  2  3  4  5

    }
}
