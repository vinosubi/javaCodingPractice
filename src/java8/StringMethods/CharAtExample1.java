package java8.StringMethods;

public class CharAtExample1 {
    public static void main(String[] args) {

        //  In Java, charAt() is used to get a character from a string using its index position.

        // char charAt(int index)
        // Returns character at given index
        // Index starts from 0

        String str = "Java";
        System.out.println(str.charAt(0));
        // Output : J
        //  J a v a
        // 0 1 2 3

        // Get second character
        String str2 = "Hello";
        System.out.println(str2.charAt(1));
        // Output : e

        // Get last character
        String str3 = "Developer";
        System.out.println(str3.charAt(str.length() - 1));
        // Output : r

        // str.length() = 9
        // 9 - 1 = 8
        // charAt(8) = 'r'


        // Loop through all characters
        String str4 = "Java";
        for(int i = 0; i < str4.length(); i++) {
            System.out.println(str4.charAt(i));
        }

        // J
        //a
        //v
        //a


        // Compare Characters
        String str5 = "Java";
        if(str5.charAt(0) == 'J') {
            System.out.println("Starts with J");
        }

        // Output  : Starts with J

    }
}
